```vue
<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="账号ID" prop="accountId">
        <el-input
          v-model="queryParams.accountId"
          placeholder="请输入账号ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="角色名称" prop="roleName">
        <el-input
          v-model="queryParams.roleName"
          placeholder="请输入角色名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['Anime:roless:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['Anime:roless:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['Anime:roless:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['Anime:roless:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExportEasyExcel"
          v-hasPermi="['Anime:roless:export']"
        >高性能导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <el-table v-loading="loading" :data="filteredRoless" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键ID" align="center" prop="id" />
      <el-table-column label="账号ID" align="center" prop="accountId" />
      <el-table-column label="角色名称" align="center">
        <template slot-scope="scope">
          {{ roleMap[scope.row.roleId] ? roleMap[scope.row.roleId].roleName : '未知角色' }}
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['Anime:roless:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['Anime:roless:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination
      v-show="filteredRoless.length > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="handlePagination"
    />
    <!-- 添加或修改用户角色关联对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="账号ID" prop="accountId">
          <el-input v-model="form.accountId" placeholder="请输入账号ID" />
        </el-form-item>
        <el-form-item label="角色" prop="roleId">
          <el-select v-model="form.roleId" placeholder="请选择角色" clearable>
            <el-option
              v-for="role in rolesList"
              :key="role.roleId"
              :label="role.roleName"
              :value="role.roleId"
            />
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listRoless, getRoless, delRoless, addRoless, updateRoless, exportRolessEasyExcel } from "@/api/Anime/roless";
import { listRoles } from "@/api/Anime/roles";

export default {
  name: "Roless",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      allRoless: [],
      filteredRoless: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        accountId: null,
        roleName: null
      },
      form: {},
      rules: {
        accountId: [{ required: true, message: "账号ID不能为空", trigger: "blur" }],
        roleId: [{ required: true, message: "角色不能为空", trigger: "change" }]
      },
      roleMap: {},
      rolesList: [],
      roleNameToIdMap: {}
    };
  },
  created() {
    this.fetchAllRoles();
    this.getList();
  },
  methods: {
    async fetchAllRoles() {
      try {
        const roleParams = { pageNum: 1, pageSize: 1000 };
        const roleResponse = await listRoles(roleParams);
        let allRoles = roleResponse.rows;
        if (roleResponse.total > roleParams.pageSize) {
          const totalPages = Math.ceil(roleResponse.total / roleParams.pageSize);
          for (let pageNum = 2; pageNum <= totalPages; pageNum++) {
            const additionalParams = { pageNum: pageNum, pageSize: roleParams.pageSize };
            const additionalResponse = await listRoles(additionalParams);
            allRoles.push(...additionalResponse.rows);
          }
        }
        this.rolesList = allRoles;
        this.roleMap = allRoles.reduce((map, role) => {
          const roleId = String(role.roleId).trim();
          map[roleId] = { roleName: role.roleName || '未知角色' };
          return map;
        }, {});
        this.roleNameToIdMap = allRoles.reduce((map, role) => {
          const roleId = String(role.roleId).trim();
          const roleName = role.roleName || '未知角色';
          map[roleName] = roleId;
          return map;
        }, {});
      } catch (error) {
        console.error('获取所有角色数据失败:', error);
        this.$modal.msgError('获取角色数据失败，请刷新重试');
      }
    },
    async getList() {
      this.loading = true;
      try {
        const response = await listRoless({ pageNum: 1, pageSize: 1000 });
        this.allRoless = response.rows;
        this.filteredRoless = this.applyPagination(this.allRoless);
        this.total = this.allRoless.length;
      } catch (error) {
        console.error('获取用户角色关联数据失败:', error);
        this.$modal.msgError('获取用户角色关联数据失败，请刷新重试');
      } finally {
        this.loading = false;
      }
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      let filtered = [...this.allRoless];
      if (this.queryParams.accountId) {
        filtered = filtered.filter(roless =>
          String(roless.accountId).includes(this.queryParams.accountId)
        );
      }
      if (this.queryParams.roleName) {
        const searchTerm = this.queryParams.roleName.toLowerCase();
        filtered = filtered.filter(roless => {
          const roleId = String(roless.roleId).trim();
          const roleName = this.roleMap[roleId]?.roleName?.toLowerCase() || '';
          return roleName.includes(searchTerm);
        });
      }
      this.total = filtered.length;
      this.filteredRoless = this.applyPagination(filtered);
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.queryParams.pageNum = 1;
      this.filteredRoless = this.applyPagination(this.allRoless);
      this.total = this.allRoless.length;
    },
    applyPagination(data) {
      const start = (this.queryParams.pageNum - 1) * this.queryParams.pageSize;
      const end = start + this.queryParams.pageSize;
      return data.slice(start, end);
    },
    handlePagination() {
      this.handleQuery();
    },
    cancel() {
      this.open = false;
      this.reset();
    },
    reset() {
      this.form = {
        id: null,
        accountId: null,
        roleId: null
      };
      this.resetForm("form");
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加用户角色关联";
    },
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;
      getRoless(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改用户角色关联";
      });
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateRoless(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addRoless(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除用户角色关联编号为"' + ids + '"的数据项？').then(() => {
        return delRoless(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    handleExport() {
      this.download('Anime/roless/export', {
        ...this.queryParams
      }, `roless_${new Date().getTime()}.xlsx`);
    },
    /** EasyExcel高性能导出 */
    handleExportEasyExcel() {
      this.$modal.confirm('是否确认导出用户角色关联数据？').then(() => {
        this.exportLoading = true;
        return exportRolessEasyExcel(this.queryParams);
      }).then(response => {
        const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
        const link = document.createElement('a');
        link.href = window.URL.createObjectURL(blob);
        link.download = `用户角色关联数据_${new Date().getTime()}.xlsx`;
        link.click();
        window.URL.revokeObjectURL(link.href);
        this.exportLoading = false;
        this.$modal.msgSuccess("导出成功");
      }).catch(() => {
        this.exportLoading = false;
      });
    }
  }
};
</script>
```