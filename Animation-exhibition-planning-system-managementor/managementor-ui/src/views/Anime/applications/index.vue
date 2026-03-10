<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="公司名称" prop="companyName">
        <el-input
          v-model="queryParams.companyName"
          placeholder="请输入公司名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="展位编号" prop="boothNumber">
        <el-input
          v-model="queryParams.boothNumber"
          placeholder="请输入展位编号"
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
          v-hasPermi="['Anime:applications:edit']"
        >批量审批</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['Anime:applications:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExportEasyExcel"
          v-hasPermi="['Anime:applications:export']"
        >高性能导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="filteredApplications" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="applicationId" />
      <el-table-column label="公司名称" align="center">
        <template slot-scope="scope">
          {{ exhibitorMap[scope.row.exhibitorId] ? exhibitorMap[scope.row.exhibitorId].companyName : '未知参展商' }}
        </template>
      </el-table-column>
      <el-table-column label="展位编号" align="center">
        <template slot-scope="scope">
          {{ boothMap[scope.row.boothId] ? boothMap[scope.row.boothId].boothNumber : '未知展位' }}
        </template>
      </el-table-column>
      <el-table-column label="申请时间" align="center" prop="applyTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.applyTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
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
            v-hasPermi="['Anime:applications:edit']"
          >审批</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-comment"
            @click="handleAddRemark(scope.row)"
            v-hasPermi="['Anime:applications:edit']"
          >添加备注</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="filteredApplications.length > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="handlePagination"
    />

    <!-- 添加或修改展位申请对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="参展商" prop="exhibitorId">
          <el-select v-model="form.exhibitorId" placeholder="请选择参展商" clearable>
            <el-option
              v-for="exhibitor in exhibitorsList"
              :key="exhibitor.uId"
              :label="exhibitor.companyName"
              :value="exhibitor.uId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="展位" prop="boothId">
          <el-select v-model="form.boothId" placeholder="请选择展位" clearable>
            <el-option
              v-for="booth in boothsList"
              :key="booth.boothId"
              :label="booth.boothNumber"
              :value="booth.boothId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="申请时间" prop="applyTime">
          <el-date-picker
            v-model="form.applyTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择申请时间"
            clearable
          />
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
import { listApplications, getApplications, addApplications, updateApplications, exportApplicationsEasyExcel } from "@/api/Anime/applications";
import { listExhibitors } from "@/api/Anime/exhibitors";
import { listBooths } from "@/api/Anime/booths";

export default {
  name: "Applications",
  dicts: ['shzt'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      allApplications: [],
      filteredApplications: [],
      title: "",
      open: false,
      remarkDialogVisible: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyName: null,
        boothNumber: null,
        status: null,
      },
      form: {},
      remarkForm: {
        applicationId: null,
        remark: null
      },
      rules: {
        exhibitorId: [{ required: true, message: "参展商不能为空", trigger: "change" }],
        boothId: [{ required: true, message: "展位不能为空", trigger: "change" }],
        applyTime: [{ required: true, message: "申请时间不能为空", trigger: "change" }],
      },
      remarkRules: {
        remark: [{ required: true, message: "备注不能为空", trigger: "blur" }]
      },
      hasPendingSelected: false,
      exhibitorMap: {},
      boothMap: {},
      exhibitorsList: [],
      boothsList: [],
    };
  },
  created() {
    this.fetchAllExhibitors();
    this.fetchAllBooths();
    this.getList();
  },
  methods: {
    async fetchAllExhibitors() {
      try {
        this.loading = true;
        let pageNum = 1;
        const pageSize = 1000;
        let allExhibitors = [];

        while (true) {
          const response = await listExhibitors({ pageNum, pageSize });
          allExhibitors.push(...response.rows);
          if (response.rows.length < pageSize) break;
          pageNum++;
        }

        this.exhibitorsList = allExhibitors;
        this.exhibitorMap = allExhibitors.reduce((map, exhibitor) => {
          const uId = String(exhibitor.uId).trim();
          map[uId] = { companyName: exhibitor.companyName || '未知参展商' };
          return map;
        }, {});
      } catch (error) {
        console.error('获取参展商数据失败:', error);
        this.$modal.msgError('获取参展商数据失败，请稍后重试');
      } finally {
        this.loading = false;
      }
    },
    async fetchAllBooths() {
      try {
        this.loading = true;
        let pageNum = 1;
        const pageSize = 1000;
        let allBooths = [];

        while (true) {
          const response = await listBooths({ pageNum, pageSize });
          allBooths.push(...response.rows);
          if (response.rows.length < pageSize) break;
          pageNum++;
        }

        this.boothsList = allBooths;
        this.boothMap = allBooths.reduce((map, booth) => {
          const boothId = String(booth.boothId).trim();
          map[boothId] = { boothNumber: booth.boothNumber || '未知展位' };
          return map;
        }, {});
      } catch (error) {
        console.error('获取展位数据失败:', error);
        this.$modal.msgError('获取展位数据失败，请稍后重试');
      } finally {
        this.loading = false;
      }
    },
    async getList() {
      try {
        this.loading = true;
        let pageNum = 1;
        const pageSize = 1000;
        let allApplications = [];

        while (true) {
          const response = await listApplications({ pageNum, pageSize });
          allApplications.push(...response.rows);
          if (response.rows.length < pageSize) break;
          pageNum++;
        }

        this.allApplications = allApplications;
        this.total = allApplications.length;
        this.filteredApplications = this.applyPagination(allApplications);
      } catch (error) {
        console.error('获取展位申请数据失败:', error);
        this.$modal.msgError('获取展位申请数据失败，请稍后重试');
      } finally {
        this.loading = false;
      }
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      let filtered = [...this.allApplications];

      if (this.queryParams.companyName) {
        const searchTerm = this.queryParams.companyName.toLowerCase().trim();
        filtered = filtered.filter(application => {
          const exhibitorId = String(application.exhibitorId).trim();
          const companyName = this.exhibitorMap[exhibitorId]?.companyName?.toLowerCase() || '';
          return companyName.includes(searchTerm);
        });
      }

      if (this.queryParams.boothNumber) {
        const searchTerm = this.queryParams.boothNumber.toLowerCase().trim();
        filtered = filtered.filter(application => {
          const boothId = String(application.boothId).trim();
          const boothNumber = this.boothMap[boothId]?.boothNumber?.toLowerCase() || '';
          return boothNumber.includes(searchTerm);
        });
      }

      if (this.queryParams.status !== null && this.queryParams.status !== '') {
        filtered = filtered.filter(application => 
          String(application.status) === String(this.queryParams.status)
        );
      }

      this.total = filtered.length;
      this.filteredApplications = this.applyPagination(filtered);
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.queryParams.pageNum = 1;
      this.filteredApplications = this.applyPagination(this.allApplications);
      this.total = this.allApplications.length;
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
    cancelRemark() {
      this.remarkDialogVisible = false;
      this.resetRemarkForm();
    },
    reset() {
      this.form = {
        applicationId: null,
        exhibitorId: null,
        boothId: null,
        applyTime: null,
        status: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      };
      this.resetForm("form");
    },
    resetRemarkForm() {
      this.remarkForm = {
        applicationId: null,
        remark: null
      };
      this.resetForm("remarkForm");
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.applicationId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
      this.hasPendingSelected = selection.length > 0 && selection.every(item => item.status === 0);
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加展位申请";
    },
    handleApprove(row) {
      if (row.status !== 0) {
        this.$modal.msgError("只能审批状态为申请中的记录");
        return;
      }
      this.$modal.confirm(`是否确认审批展位申请编号为"${row.applicationId}"的数据项？`).then(() => {
        return updateApplications({
          applicationId: row.applicationId,
          status: 1
        });
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("审批成功");
      }).catch(() => {});
    },
    handleBatchApprove() {
      if (!this.hasPendingSelected) {
        this.$modal.msgError("只能批量审批状态为申请中的记录");
        return;
      }
      this.$modal.confirm('是否确认批量审批选中的展位申请？').then(() => {
        const promises = this.ids
          .filter(id => {
            const application = this.allApplications.find(app => app.applicationId === id);
            return application && application.status === 0;
          })
          .map(applicationId => 
            updateApplications({
              applicationId: applicationId,
              status: 1
            })
          );
        return Promise.all(promises);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("批量审批成功");
      }).catch(() => {});
    },
    handleAddRemark(row) {
      this.resetRemarkForm();
      this.remarkForm.applicationId = row.applicationId;
      this.remarkForm.remark = row.remark || '';
      this.remarkDialogVisible = true;
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.applicationId != null) {
            updateApplications(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            }).catch(() => {
              this.$modal.msgError("修改失败，请稍后重试");
            });
          } else {
            addApplications(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            }).catch(() => {
              this.$modal.msgError("新增失败，请稍后重试");
            });
          }
        }
      });
    },
    submitRemarkForm() {
      this.$refs["remarkForm"].validate(valid => {
        if (valid) {
          updateApplications({
            applicationId: this.remarkForm.applicationId,
            remark: this.remarkForm.remark
          }).then(response => {
            this.$modal.msgSuccess("备注添加成功");
            this.remarkDialogVisible = false;
            this.getList();
          }).catch(() => {
            this.$modal.msgError("备注添加失败，请稍后重试");
          });
        }
      });
    },
    handleExport() {
      this.download('Anime/applications/export', {
        ...this.queryParams
      }, `applications_${new Date().getTime()}.xlsx`);
    },
    /** EasyExcel高性能导出 */
    handleExportEasyExcel() {
      this.$modal.confirm('是否确认导出展位申请数据？').then(() => {
        this.exportLoading = true;
        return exportApplicationsEasyExcel(this.queryParams);
      }).then(response => {
        const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
        const link = document.createElement('a');
        link.href = window.URL.createObjectURL(blob);
        link.download = `展位申请数据_${new Date().getTime()}.xlsx`;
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