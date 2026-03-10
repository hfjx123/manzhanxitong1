<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="支出类别" prop="category">
        <el-select v-model="queryParams.category" placeholder="请选择支出类别" clearable>
          <el-option
            v-for="dict in dict.type.yslb"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="记录时间" prop="recordTime">
        <el-date-picker clearable
          v-model="queryParams.recordTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择记录时间">
        </el-date-picker>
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
          v-hasPermi="['Anime:expenses:add']"
        >登记</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['Anime:expenses:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExportEasyExcel"
          v-hasPermi="['Anime:expenses:export']"
        >高性能导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="expensesList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="expenseId" />
      <el-table-column label="支出类别" align="center" prop="category">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.yslb" :value="scope.row.category"/>
        </template>
      </el-table-column>
      <el-table-column label="支出金额" align="center" prop="amount" />
      <el-table-column label="记录时间" align="center" prop="recordTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.recordTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="描述" align="center" prop="description" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-comment"
            @click="handleAddRemark(scope.row)"
            v-hasPermi="['Anime:expenses:edit']"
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

    <!-- 添加或修改支出管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="支出类别" prop="category">
          <el-select v-model="form.category" placeholder="请选择支出类别">
            <el-option
              v-for="dict in dict.type.yslb"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="支出金额" prop="amount">
          <el-input v-model="form.amount" placeholder="请输入收入金额" />
        </el-form-item>
        <el-form-item label="记录时间" prop="recordTime">
          <el-date-picker clearable
            v-model="form.recordTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择记录时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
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
import { listExpenses, getExpenses, delExpenses, addExpenses, updateExpenses, exportExpensesEasyExcel } from "@/api/Anime/expenses";

export default {
  name: "Expenses",
  dicts: ['yslb'],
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
      // 支出管理表格数据
      expensesList: [],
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
        category: null,
        recordTime: null,
      },
      // 表单参数
      form: {},
      // 备注表单参数
      remarkForm: {
        expenseId: null,
        remark: null
      },
      // 表单校验
      rules: {},
      // 备注表单校验
      remarkRules: {
        remark: [
          { required: true, message: "备注不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询支出管理列表 */
    getList() {
      this.loading = true;
      listExpenses(this.queryParams).then(response => {
        this.expensesList = response.rows;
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
        expenseId: null,
        category: null,
        amount: null,
        recordTime: null,
        description: null,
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
        expenseId: null,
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
      this.ids = selection.map(item => item.expenseId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加支出管理";
    },
    /** 添加备注按钮操作 */
    handleAddRemark(row) {
      this.resetRemarkForm();
      this.remarkForm.expenseId = row.expenseId;
      this.remarkForm.remark = row.remark || '';
      this.remarkDialogVisible = true;
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const expenseId = row.expenseId || this.ids
      getExpenses(expenseId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改支出管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.expenseId != null) {
            updateExpenses(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addExpenses(this.form).then(response => {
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
          updateExpenses({
            expenseId: this.remarkForm.expenseId,
            remark: this.remarkForm.remark
          }).then(response => {
            this.$modal.msgSuccess("备注添加成功");
            this.remarkDialogVisible = false;
            this.getList();
          });
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const expenseIds = row.expenseId || this.ids;
      this.$modal.confirm('是否确认删除支出管理编号为"' + expenseIds + '"的数据项？').then(function() {
        return delExpenses(expenseIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('Anime/expenses/export', {
        ...this.queryParams
      }, `expenses_${new Date().getTime()}.xlsx`)
    },
    /** EasyExcel高性能导出 */
    handleExportEasyExcel() {
      this.$modal.confirm('是否确认导出支出管理数据？').then(() => {
        this.exportLoading = true;
        return exportExpensesEasyExcel(this.queryParams);
      }).then(response => {
        const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
        const link = document.createElement('a');
        link.href = window.URL.createObjectURL(blob);
        link.download = `支出管理数据_${new Date().getTime()}.xlsx`;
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