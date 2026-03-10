<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="ID" prop="exhibitorId">
        <el-input
          v-model="queryParams.exhibitorId"
          placeholder="请输入ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="参展商ID" prop="uId">
        <el-input
          v-model="queryParams.uId"
          placeholder="请输入参展商ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="公司名称" prop="companyName">
        <el-input
          v-model="queryParams.companyName"
          placeholder="请输入公司名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.shzt"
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
          icon="el-icon-check"
          size="mini"
          :disabled="multiple || !hasPendingSelected"
          @click="handleBatchApprove"
          v-hasPermi="['Anime:exhibitors:edit']"
        >批量审批</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['Anime:exhibitors:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['Anime:exhibitors:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExportEasyExcel"
          v-hasPermi="['Anime:exhibitors:export']"
        >高性能导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="exhibitorsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="exhibitorId" />
      <el-table-column label="参展商ID" align="center" prop="uId" />
      <el-table-column label="公司名称" align="center" prop="companyName" />
      <el-table-column label="联系人" align="center" prop="contactPerson" />
      <el-table-column label="联系电话" align="center" prop="contactPhone" />
      <el-table-column label="参展商简介" align="center" prop="description" />
      <el-table-column label="图片" align="center" prop="image" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.image" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.shzt" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            :disabled="scope.row.status !== 0"
            @click="handleApprove(scope.row)"
            v-hasPermi="['Anime:exhibitors:edit']"
          >审批</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['Anime:exhibitors:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-comment"
            @click="handleAddRemark(scope.row)"
            v-hasPermi="['Anime:exhibitors:edit']"
          >添加备注</el-button>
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

    <!-- 添加或修改参展商信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="参展商ID" prop="uId">
          <el-input v-model="form.uId" placeholder="请输入参展商ID" />
        </el-form-item>
        <el-form-item label="公司名称" prop="companyName">
          <el-input v-model="form.companyName" placeholder="请输入公司名称" />
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="contactPhone">
          <el-input v-model="form.contactPhone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="参展商简介" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="图片" prop="image">
          <image-upload v-model="form.image"/>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.shzt"
              :key="dict.value"
              :label="parseInt(dict.value)"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 添加备注对话框 -->
    <el-dialog title="添加备注" :visible.sync="remarkDialogVisible" width="500px" append-to-body>
      <el-form ref="remarkForm" :model="remarkForm" :rules="remarkRules" label-width="80px">
        <el-form-item label="备注" prop="remark">
          <el-input v-model="remarkForm.remark" type="textarea" placeholder="请输入备注内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitRemarkForm">确 定</el-button>
        <el-button @click="cancelRemark">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listExhibitors, getExhibitors, delExhibitors, addExhibitors, updateExhibitors, exportExhibitorsEasyExcel } from "@/api/Anime/exhibitors";

export default {
  name: "Exhibitors",
  dicts: ['shzt'],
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
      // 参展商信息表格数据
      exhibitorsList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 是否显示备注对话框
      remarkDialogVisible: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        exhibitorId: null,
        uId: null,
        companyName: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 备注表单参数
      remarkForm: {
        exhibitorId: null,
        remark: null
      },
      // 表单校验
      rules: {},
      // 备注表单校验
      remarkRules: {
        remark: [
          { required: true, message: "备注不能为空", trigger: "blur" }
        ]
      },
      // 选中的记录是否全为申请中
      hasPendingSelected: false,
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询参展商信息列表 */
    getList() {
      this.loading = true;
      listExhibitors(this.queryParams).then(response => {
        this.exhibitorsList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 取消备注对话框
    cancelRemark() {
      this.remarkDialogVisible = false;
      this.resetRemarkForm();
    },
    // 表单重置
    reset() {
      this.form = {
        exhibitorId: null,
        uId: null,
        companyName: null,
        contactPerson: null,
        contactPhone: null,
        description: null,
        image: null,
        status: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      };
      this.resetForm("form");
    },
    // 备注表单重置
    resetRemarkForm() {
      this.remarkForm = {
        exhibitorId: null,
        remark: null
      };
      this.resetForm("remarkForm");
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
      this.ids = selection.map(item => item.exhibitorId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
      // 检查选中的记录是否全为申请中（status === 0）
      this.hasPendingSelected = selection.length > 0 && selection.every(item => item.status === 0);
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加参展商信息";
    },
    /** 单个审批操作 */
    handleApprove(row) {
      if (row.status !== 0) {
        this.$modal.msgError("只能审批状态为申请中的记录");
        return;
      }
      this.$modal.confirm('是否确认审批参展商信息编号为"' + row.exhibitorId + '"的数据项？').then(() => {
        return updateExhibitors({
          exhibitorId: row.exhibitorId,
          status: 1 // 设置状态为已通过
        });
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("审批成功");
      }).catch(() => {});
    },
    /** 批量审批操作 */
    handleBatchApprove() {
      if (!this.hasPendingSelected) {
        this.$modal.msgError("只能批量审批状态为申请中的记录");
        return;
      }
      this.$modal.confirm('是否确认批量审批选中的参展商信息？').then(() => {
        const promises = this.ids
          .filter(id => {
            const exhibitor = this.exhibitorsList.find(ex => ex.exhibitorId === id);
            return exhibitor && exhibitor.status === 0;
          })
          .map(exhibitorId => 
            updateExhibitors({
              exhibitorId: exhibitorId,
              status: 1 // 设置状态为已通过
            })
          );
        return Promise.all(promises);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("批量审批成功");
      }).catch(() => {});
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const exhibitorId = row.exhibitorId || this.ids;
      getExhibitors(exhibitorId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改参展商信息";
      });
    },
    /** 添加备注按钮操作 */
    handleAddRemark(row) {
      this.resetRemarkForm();
      this.remarkForm.exhibitorId = row.exhibitorId;
      this.remarkForm.remark = row.remark || '';
      this.remarkDialogVisible = true;
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.exhibitorId != null) {
            updateExhibitors(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addExhibitors(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 提交备注按钮 */
    submitRemarkForm() {
      this.$refs["remarkForm"].validate(valid => {
        if (valid) {
          updateExhibitors({
            exhibitorId: this.remarkForm.exhibitorId,
            remark: this.remarkForm.remark
          }).then(response => {
            this.$modal.msgSuccess("备注添加成功");
            this.remarkDialogVisible = false;
            this.getList();
          });
        }
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('Anime/exhibitors/export', {
        ...this.queryParams
      }, `exhibitors_${new Date().getTime()}.xlsx`);
    },
    /** EasyExcel高性能导出 */
    handleExportEasyExcel() {
      this.$modal.confirm('是否确认导出参展商信息数据？').then(() => {
        this.exportLoading = true;
        return exportExhibitorsEasyExcel(this.queryParams);
      }).then(response => {
        const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
        const link = document.createElement('a');
        link.href = window.URL.createObjectURL(blob);
        link.download = `参展商信息数据_${new Date().getTime()}.xlsx`;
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