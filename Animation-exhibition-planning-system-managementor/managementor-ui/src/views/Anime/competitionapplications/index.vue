```vue
<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="比赛名称" prop="competitionName">
        <el-input
          v-model="queryParams.competitionName"
          placeholder="请输入比赛名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户ID" prop="uId">
        <el-input
          v-model="queryParams.uId"
          placeholder="请输入用户ID"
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
          v-hasPermi="['Anime:competitionapplications:edit']"
        >批量审批</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['Anime:competitionapplications:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExportEasyExcel"
          v-hasPermi="['Anime:competitionapplications:export']"
        >高性能导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <el-table v-loading="loading" :data="filteredApplications" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="applicationId" />
      <el-table-column label="比赛名称" align="center">
        <template slot-scope="scope">
          {{ competitionMap[scope.row.competitionId] ? competitionMap[scope.row.competitionId].name : '未知比赛' }}
        </template>
      </el-table-column>
      <el-table-column label="用户ID" align="center" prop="uId" />
      <el-table-column label="申请时间" align="center" prop="applyTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.applyTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.shzt" :value="scope.row.status" />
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
            v-hasPermi="['Anime:competitionapplications:edit']"
          >审批</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-comment"
            @click="handleAddRemark(scope.row)"
            v-hasPermi="['Anime:competitionapplications:edit']"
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
    <!-- 添加或修改比赛申请对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="比赛" prop="competitionId">
          <el-select v-model="form.competitionId" placeholder="请选择比赛" clearable>
            <el-option
              v-for="competition in competitionsList"
              :key="competition.competitionId"
              :label="competition.name"
              :value="competition.competitionId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="用户ID" prop="uId">
          <el-input v-model="form.uId" placeholder="请输入用户ID" />
        </el-form-item>
        <el-form-item label="申请时间" prop="applyTime">
          <el-date-picker
            clearable
            v-model="form.applyTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择申请时间"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.shzt"
              :key="dict.value"
              :label="parseInt(dict.value)"
            >{{ dict.label }}</el-radio>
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
import { listCompetitionapplications, getCompetitionapplications, delCompetitionapplications, addCompetitionapplications, updateCompetitionapplications, exportCompetitionapplicationsEasyExcel } from "@/api/Anime/competitionapplications";
import { listCompetitions } from "@/api/Anime/competitions";

export default {
  name: "Competitionapplications",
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
        competitionName: null,
        uId: null,
        status: null
      },
      form: {},
      remarkForm: {
        applicationId: null,
        remark: null
      },
      rules: {
        competitionId: [{ required: true, message: "比赛不能为空", trigger: "change" }],
        uId: [{ required: true, message: "用户ID不能为空", trigger: "blur" }],
        applyTime: [{ required: true, message: "申请时间不能为空", trigger: "change" }],
        status: [{ required: true, message: "状态不能为空", trigger: "change" }]
      },
      remarkRules: {
        remark: [{ required: true, message: "备注不能为空", trigger: "blur" }]
      },
      hasPendingSelected: false,
      competitionMap: {},
      competitionsList: [],
      competitionNameToIdMap: {}
    };
  },
  created() {
    this.fetchAllCompetitions();
    this.getList();
  },
  methods: {
    async fetchAllCompetitions() {
      try {
        const competitionParams = { pageNum: 1, pageSize: 1000 };
        const competitionResponse = await listCompetitions(competitionParams);
        let allCompetitions = competitionResponse.rows;
        if (competitionResponse.total > competitionParams.pageSize) {
          const totalPages = Math.ceil(competitionResponse.total / competitionParams.pageSize);
          for (let pageNum = 2; pageNum <= totalPages; pageNum++) {
            const additionalParams = { pageNum: pageNum, pageSize: competitionParams.pageSize };
            const additionalResponse = await listCompetitions(additionalParams);
            allCompetitions.push(...additionalResponse.rows);
          }
        }
        this.competitionsList = allCompetitions;
        this.competitionMap = allCompetitions.reduce((map, competition) => {
          const competitionId = String(competition.competitionId).trim();
          map[competitionId] = { name: competition.name || '未知比赛' };
          return map;
        }, {});
        this.competitionNameToIdMap = allCompetitions.reduce((map, competition) => {
          const competitionId = String(competition.competitionId).trim();
          const name = competition.name || '未知比赛';
          map[name] = competitionId;
          return map;
        }, {});
      } catch (error) {
        console.error('获取所有比赛数据失败:', error);
        this.$modal.msgError('获取比赛数据失败，请刷新重试');
      }
    },
    async getList() {
      this.loading = true;
      try {
        const response = await listCompetitionapplications({ pageNum: 1, pageSize: 1000 });
        this.allApplications = response.rows;
        this.filteredApplications = this.applyPagination(this.allApplications);
        this.total = this.allApplications.length;
      } catch (error) {
        console.error('获取比赛申请数据失败:', error);
        this.$modal.msgError('获取比赛申请数据失败，请刷新重试');
      } finally {
        this.loading = false;
      }
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      let filtered = [...this.allApplications];
      if (this.queryParams.competitionName) {
        const searchTerm = this.queryParams.competitionName.toLowerCase();
        filtered = filtered.filter(application => {
          const competitionId = String(application.competitionId).trim();
          const competitionName = this.competitionMap[competitionId]?.name?.toLowerCase() || '';
          return competitionName.includes(searchTerm);
        });
      }
      if (this.queryParams.uId) {
        filtered = filtered.filter(application =>
          String(application.uId).includes(this.queryParams.uId)
        );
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
        competitionId: null,
        uId: null,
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
      this.title = "添加比赛申请";
    },
    handleApprove(row) {
      if (row.status !== 0) {
        this.$modal.msgError("只能审批状态为申请中的记录");
        return;
      }
      this.$modal.confirm('是否确认审批比赛申请编号为"' + row.applicationId + '"的数据项？').then(() => {
        return updateCompetitionapplications({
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
      this.$modal.confirm('是否确认批量审批选中的比赛申请？').then(() => {
        const promises = this.ids
          .filter(id => {
            const application = this.allApplications.find(app => app.applicationId === id);
            return application && application.status === 0;
          })
          .map(applicationId =>
            updateCompetitionapplications({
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
            updateCompetitionapplications(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCompetitionapplications(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    submitRemarkForm() {
      this.$refs["remarkForm"].validate(valid => {
        if (valid) {
          updateCompetitionapplications({
            applicationId: this.remarkForm.applicationId,
            remark: this.remarkForm.remark
          }).then(response => {
            this.$modal.msgSuccess("备注添加成功");
            this.remarkDialogVisible = false;
            this.getList();
          });
        }
      });
    },
    handleExport() {
      this.download('Anime/competitionapplications/export', {
        ...this.queryParams
      }, `competitionapplications_${new Date().getTime()}.xlsx`);
    },
    /** EasyExcel高性能导出 */
    handleExportEasyExcel() {
      this.$modal.confirm('是否确认导出比赛申请数据？').then(() => {
        this.exportLoading = true;
        return exportCompetitionapplicationsEasyExcel(this.queryParams);
      }).then(response => {
        const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
        const link = document.createElement('a');
        link.href = window.URL.createObjectURL(blob);
        link.download = `比赛申请数据_${new Date().getTime()}.xlsx`;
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