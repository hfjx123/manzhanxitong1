```vue
<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="账号名称" prop="accountName">
        <el-input
          v-model="queryParams.accountName"
          placeholder="请输入账号名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="账号状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择账号状态" clearable>
          <el-option
            v-for="dict in dict.type.sys_job_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-key"
          size="mini"
          :disabled="single"
          @click="handleResetPassword"
          v-hasPermi="['Anime:account:edit']"
        >重置密码</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['Anime:account:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['Anime:account:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExportEasyExcel"
          v-hasPermi="['Anime:account:export']"
        >高性能导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="accountList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="账号ID" align="center" prop="accountId" />
      <el-table-column label="账号名称" align="center" prop="accountName" />
      <el-table-column label="账号状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_job_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-key"
            @click="handleResetPassword(scope.row)"
            v-hasPermi="['Anime:account:edit']"
          >重置密码</el-button>
          <el-button
            v-if="scope.row.status === '0'"
            size="mini"
            type="text"
            icon="el-icon-circle-close"
            @click="handleDisable(scope.row)"
            v-hasPermi="['Anime:account:edit']"
          >停用</el-button>
          <el-button
            v-if="scope.row.status === '1'"
            size="mini"
            type="text"
            icon="el-icon-circle-check"
            @click="handleEnable(scope.row)"
            v-hasPermi="['Anime:account:edit']"
          >启动</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['Anime:account:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 重置密码对话框 -->
    <el-dialog title="重置密码" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="账号名称" prop="accountName">
          <el-input v-model="form.accountName" placeholder="请输入账号名称" disabled />
        </el-form-item>
        <el-form-item label="新密码" prop="accountPassword">
          <el-input v-model="form.accountPassword" type="password" placeholder="请输入新密码" />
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
import { listAccount, getAccount, delAccount, updateAccount, exportAccountEasyExcel } from "@/api/Anime/account";

export default {
  name: "Account",
  dicts: ['sys_job_status'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 用户账号表格数据
      accountList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        accountName: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        accountPassword: [
          { required: true, message: "新密码不能为空", trigger: "blur" },
          { min: 6, message: "密码长度不能少于6位", trigger: "blur" },
        ],
      },
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询用户账号列表 */
    getList() {
      this.loading = true;
      listAccount(this.queryParams).then(response => {
        this.accountList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        accountId: null,
        accountName: null,
        accountPassword: null,
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.accountId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 重置密码按钮操作 */
    handleResetPassword(row) {
      this.reset();
      const accountId = row.accountId || this.ids[0];
      getAccount(accountId).then(response => {
        this.form = {
          accountId: response.data.accountId,
          accountName: response.data.accountName,
          accountPassword: null,
        };
        this.open = true;
        this.title = "重置密码";
      });
    },
    /** 停用按钮操作 */
    handleDisable(row) {
      this.$modal.confirm('是否确认停用账号 "' + row.accountName + '"？').then(() => {
        const account = {
          accountId: row.accountId,
          status: '1', // 停用
        };
        return updateAccount(account);
      }).then(() => {
        this.$modal.msgSuccess("停用成功");
        this.getList();
      }).catch(() => {});
    },
    /** 启动按钮操作 */
    handleEnable(row) {
      this.$modal.confirm('是否确认启用账号 "' + row.accountName + '"？').then(() => {
        const account = {
          accountId: row.accountId,
          status: '0', // 正常
        };
        return updateAccount(account);
      }).then(() => {
        this.$modal.msgSuccess("启用成功");
        this.getList();
      }).catch(() => {});
    },
    /** 提交表单（重置密码） */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          updateAccount(this.form).then(response => {
            this.$modal.msgSuccess("密码重置成功");
            this.open = false;
            this.getList();
          });
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const accountIds = row.accountId || this.ids;
      this.$modal.confirm('是否确认删除用户账号编号为"' + accountIds + '"的数据项？').then(function() {
        return delAccount(accountIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('Anime/account/export', {
        ...this.queryParams
      }, `account_${new Date().getTime()}.xlsx`);
    },
    /** EasyExcel高性能导出 */
    handleExportEasyExcel() {
      this.$modal.confirm('是否确认导出用户账号数据？').then(() => {
        this.exportLoading = true;
        return exportAccountEasyExcel(this.queryParams);
      }).then(response => {
        const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
        const link = document.createElement('a');
        link.href = window.URL.createObjectURL(blob);
        link.download = `用户账号数据_${new Date().getTime()}.xlsx`;
        link.click();
        window.URL.revokeObjectURL(link.href);
        this.exportLoading = false;
        this.$modal.msgSuccess("导出成功");
      }).catch(() => {
        this.exportLoading = false;
      });
    },
  },
};
</script>
```