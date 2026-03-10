<template>
  <div class="booth-list-home">
    <div class="header">
      <h1 class="welcome-message">展位列表</h1>
    </div>
    <el-table
      :data="booths"
      style="width: 100%"
      border
      stripe
      :fit="true"
      v-loading="loading"
    >
      <el-table-column prop="boothNumber" label="展位编号" min-width="150"></el-table-column>
      <el-table-column prop="location" label="展位位置" min-width="150"></el-table-column>
      <el-table-column prop="size" label="展位大小" min-width="150"></el-table-column>
      <el-table-column prop="status" label="状态" min-width="120">
        <template slot-scope="scope">
          <span>{{ scope.row.status === 0 ? '未占用' : '已占用' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注" min-width="200"></el-table-column>
      <el-table-column label="操作" min-width="150">
        <template slot-scope="scope">
          <el-button
            v-if="isOwnApprovedApplication(scope.row)"
            class="btn-own-approved"
            type="info"
            size="small"
            disabled
          >
            您已占用
          </el-button>
          <el-button
            v-else-if="hasApprovedApplication || scope.row.status === 1"
            type="info"
            size="small"
            disabled
          >
            申请
          </el-button>
          <el-button
            v-else
            :type="isPendingApplication(scope.row) ? 'warning' : 'primary'"
            size="small"
            @click="handleBoothAction(scope.row)"
          >
            {{ isPendingApplication(scope.row) ? '取消申请' : '申请' }}
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <div v-if="!booths.length && !loading" class="no-results">
      暂无展位！
    </div>

    <!-- 填写参展商信息对话框 -->
    <el-dialog title="填写参展商信息" :visible.sync="exhibitorDialogVisible" width="40%" append-to-body>
      <el-form :model="exhibitorForm" :rules="exhibitorRules" ref="exhibitorForm" label-width="120px">
        <el-form-item label="公司名称" prop="companyName">
          <el-input v-model="exhibitorForm.companyName" placeholder="请输入公司名称"></el-input>
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="exhibitorForm.contactPerson" placeholder="请输入联系人姓名"></el-input>
        </el-form-item>
        <el-form-item label="联系电话" prop="contactPhone">
          <el-input v-model="exhibitorForm.contactPhone" placeholder="请输入联系电话"></el-input>
        </el-form-item>
        <el-form-item label="参展商简介" prop="description">
          <el-input
            type="textarea"
            v-model="exhibitorForm.description"
            placeholder="请输入参展商简介（最多500字）"
            maxlength="500"
            show-word-limit
          ></el-input>
        </el-form-item>
        <el-form-item label="图片" prop="image">
          <el-upload
            action="http://localhost:8080/common/upload"
            :on-success="handleUploadSuccess"
            :before-upload="beforeUpload"
            :on-remove="handleRemove"
            :file-list="fileList"
            accept="image/*"
          >
            <el-button type="primary">上传图片</el-button>
          </el-upload>
          <span v-if="exhibitorForm.image" class="upload-preview">当前图片路径：{{ exhibitorForm.image }}</span>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="exhibitorForm.remark" placeholder="请输入备注（可选）"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="exhibitorDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitExhibitorInfo">提交</el-button>
      </span>
    </el-dialog>

    <!-- 申请展位对话框 -->
    <el-dialog title="申请展位" :visible.sync="applyDialogVisible" width="40%" append-to-body>
      <el-form :model="applyForm" :rules="applyRules" ref="applyForm" label-width="120px">
        <el-form-item label="展位编号">
          <el-input v-model="applyForm.boothNumber" :disabled="true"></el-input>
        </el-form-item>
        <el-form-item label="展位位置">
          <el-input v-model="applyForm.location" :disabled="true"></el-input>
        </el-form-item>
        <el-form-item label="展位大小">
          <el-input v-model="applyForm.size" :disabled="true"></el-input>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="applyForm.remark" placeholder="请输入备注（可选）"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="applyDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitApplication">提交</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import api from '../api/api';

export default {
name: 'BoothList',
data() {
  return {
    booths: [], // 所有展位信息
    loading: false, // 加载状态
    exhibitorDialogVisible: false, // 控制参展商信息对话框
    applyDialogVisible: false, // 控制申请对话框
    exhibitorForm: {
      companyName: '',
      contactPerson: '',
      contactPhone: '',
      description: '',
      image: '',
      remark: '',
    },
    applyForm: {
      boothId: '',
      boothNumber: '',
      location: '',
      size: '',
      remark: '',
    },
    fileList: [], // 上传文件列表
    exhibitorRules: {
      companyName: [{ required: true, message: '请输入公司名称', trigger: 'blur' }],
      contactPerson: [{ required: true, message: '请输入联系人姓名', trigger: 'blur' }],
      contactPhone: [
        { required: true, message: '请输入联系电话', trigger: 'blur' },
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' },
      ],
      description: [{ required: true, message: '请输入参展商简介', trigger: 'blur' }],
      image: [{ required: true, message: '请上传图片', trigger: 'change' }],
    },
    applyRules: {
      // 申请表单无需额外校验
    },
    currentBooth: null, // 当前申请的展位
    exhibitorInfo: null, // 参展商信息
    applications: [], // 参展商的所有申请记录
    hasApprovedApplication: false, // 是否有已通过的申请
  };
},
created() {
  this.checkRoleAndExhibitorInfo(); // 页面加载时校验角色和参展商信息
  this.fetchBooths(); // 获取所有展位
},
methods: {
  // 校验角色和参展商信息
  async checkRoleAndExhibitorInfo() {
    const roleIds = JSON.parse(localStorage.getItem('roleIds') || '[]');
    if (!roleIds.includes(2)) {
      this.$message.error('您不是参展商，无法申请展位');
      this.$router.push('/'); // 非参展商跳转到首页
      return;
    }

    const accountId = localStorage.getItem('accountId');
    if (!accountId) {
      this.$message.error('请先登录');
      this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
      return;
    }

    // 检查参展商信息
    try {
      const exhibitorResponse = await api.get(`/api/exhibitors/user/${accountId}`);
      if (exhibitorResponse.data.length === 0) {
        // 未填写参展商信息，弹出对话框
        this.exhibitorDialogVisible = true;
      } else {
        this.exhibitorInfo = exhibitorResponse.data[0];
        if (this.exhibitorInfo.status !== 1) {
          this.$message.error('您的参展商信息未通过审核，无法申请展位');
          this.$router.push('/'); // 未通过审核跳转到首页
          return;
        }
        // 获取参展商的所有申请记录
        await this.fetchApplications();
      }
    } catch (error) {
      console.error('获取参展商信息失败:', error);
      this.$message.error('获取参展商信息失败，请重试');
    }
  },

  // 获取所有展位
  async fetchBooths() {
    this.loading = true;
    try {
      const response = await api.get('/api/booths');
      this.booths = response.data;
    } catch (error) {
      console.error('获取展位失败:', error);
      this.$message.error('获取展位失败，请重试');
    } finally {
      this.loading = false;
    }
  },

  // 获取参展商的所有申请记录
  async fetchApplications() {
    const exhibitorId = localStorage.getItem('accountId');
    if (!exhibitorId) {
      this.$message.error('请先登录');
      this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
      return;
    }
    try {
      const response = await api.get(`/api/booth-applications/exhibitor/${exhibitorId}`);
      this.applications = response.data;
      this.hasApprovedApplication = this.applications.some(app => app.status === 1);
    } catch (error) {
      console.error('获取展位申请失败:', error);
      this.$message.error('获取展位申请失败，请重试');
    }
  },

  // 判断当前展位是否已有待审核的申请
  isPendingApplication(booth) {
    return this.applications.some(
      app => app.boothId === booth.boothId.toString() && app.status === 0
    );
  },

  // 判断当前展位是否为当前参展商的已通过申请
  isOwnApprovedApplication(booth) {
    return this.applications.some(
      app => app.boothId === booth.boothId.toString() && app.status === 1
    );
  },

  // 处理展位操作（申请或取消）
  async handleBoothAction(booth) {
    if (!this.exhibitorInfo || this.exhibitorInfo.status !== 1) {
      this.$message.error('您的参展商信息未通过审核，无法申请展位');
      return;
    }

    if (this.hasApprovedApplication) {
      this.$message.error('您已有一个展位申请通过，无法申请或取消其他展位');
      return;
    }

    const pendingApplication = this.applications.find(app => app.status === 0);
    const currentApplication = this.applications.find(
      app => app.boothId === booth.boothId.toString()
    );

    if (pendingApplication && pendingApplication.boothId !== booth.boothId.toString()) {
      this.$message.error('您有一个待审核的展位申请，请先取消后再申请其他展位');
      return;
    }

    if (currentApplication && currentApplication.status === 0) {
      // 取消申请
      this.cancelApplication(currentApplication);
    } else {
      // 申请展位
      this.applyBooth(booth);
    }
  },

  // 取消展位申请
  async cancelApplication(application) {
    try {
      await api.put(`/api/booth-applications/exhibitor/${application.exhibitorId}`, {
        boothId: application.boothId,
        remark: application.remark,
        status: 2, // 将状态改为 2（已取消）
      });
      this.$message.success('展位申请已取消');
      await this.fetchApplications(); // 刷新申请记录
      await this.fetchBooths(); // 刷新展位列表
    } catch (error) {
      console.error('取消展位申请失败:', error);
      this.$message.error('取消展位申请失败，请检查后端接口或重试');
    }
  },

  // 上传图片前的校验
  beforeUpload(file) {
    const isImage = file.type.includes('image');
    if (!isImage) {
      this.$message.error('上传文件必须是图片！');
    }
    return isImage;
  },

  // 上传图片成功后的回调
  handleUploadSuccess(response) {
    if (response.code === 200 && response.fileName) {
      this.exhibitorForm.image = response.fileName;
      this.$message.success('图片上传成功');
    } else {
      this.$message.error('图片上传失败：' + (response.msg || '未知错误'));
    }
  },

  // 移除图片
  handleRemove() {
    this.exhibitorForm.image = '';
  },

  // 提交参展商信息
  async submitExhibitorInfo() {
    this.$refs.exhibitorForm.validate(async (valid) => {
      if (valid) {
        const accountId = localStorage.getItem('accountId');
        if (!accountId) {
          this.$message.error('请先登录');
          this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
          return;
        }
        try {
          const exhibitorData = {
            uId: accountId,
            companyName: this.exhibitorForm.companyName,
            contactPerson: this.exhibitorForm.contactPerson,
            contactPhone: this.exhibitorForm.contactPhone,
            description: this.exhibitorForm.description,
            image: this.exhibitorForm.image,
            remark: this.exhibitorForm.remark,
          };
          await api.post('/api/exhibitors', exhibitorData);
          this.exhibitorDialogVisible = false;
          this.$message.success('参展商信息提交成功');
          this.$message.info('参展商信息已提交，请等待审核通过后申请展位');
          this.$router.push('/'); // 提交后跳转到首页
        } catch (error) {
          console.error('提交参展商信息失败:', error);
          this.$message.error('提交参展商信息失败，请重试');
        }
      }
    });
  },

  // 申请展位
  async applyBooth(booth) {
    this.currentBooth = booth;
    this.applyForm = {
      boothId: booth.boothId.toString(),
      boothNumber: booth.boothNumber,
      location: booth.location,
      size: booth.size,
      remark: '',
    };
    this.applyDialogVisible = true;
  },

  // 提交展位申请
  async submitApplication() {
    this.$refs.applyForm.validate(async (valid) => {
      if (valid) {
        const exhibitorId = localStorage.getItem('accountId');
        if (!exhibitorId) {
          this.$message.error('请先登录');
          this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
          return;
        }

        const existingApplication = this.applications.find(
          app => app.boothId === this.applyForm.boothId
        );

        try {
          if (existingApplication && existingApplication.status === 2) {
            // 更新现有记录的状态为 0
            await api.put(`/api/booth-applications/exhibitor/${exhibitorId}`, {
              boothId: this.applyForm.boothId,
              remark: this.applyForm.remark || existingApplication.remark,
              status: 0, // 将状态改为 0（审核中）
            });
            this.$message.success('展位申请已重新提交');
          } else {
            // 新建申请
            const applicationData = {
              exhibitorId: parseInt(exhibitorId),
              boothId: this.applyForm.boothId,
              remark: this.applyForm.remark,
            };
            await api.post('/api/booth-applications', applicationData);
            this.$message.success('展位申请提交成功');
          }
          this.applyDialogVisible = false;
          await this.fetchApplications(); // 刷新申请记录
          await this.fetchBooths(); // 刷新展位列表
        } catch (error) {
          console.error('提交展位申请失败:', error);
          this.$message.error('提交展位申请失败，请重试');
        }
      }
    });
  },
},
};
</script>

<style scoped>
.booth-list-home {
max-width: 1600px;
margin: 0 auto;
padding: 40px 20px;
background: linear-gradient(135deg, #fefcbf 0%, #f6e05e 100%);
min-height: 100vh;
font-family: 'Poppins', sans-serif;
box-sizing: border-box;
}

.header {
display: flex;
justify-content: center;
align-items: center;
margin-bottom: 40px;
padding: 20px;
background: linear-gradient(90deg, #d4a017, #b7791f);
border-radius: 12px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
position: relative;
z-index: 10;
}

.welcome-message {
font-size: 2.5rem;
font-weight: 700;
color: #fff;
margin: 0;
text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.2);
}

.el-table {
background: #fff;
border-radius: 12px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
border: 1px solid #e6e6e6;
}

.el-table th {
background: linear-gradient(90deg, #d4a017, #b7791f);
color: #fff;
font-weight: 600;
border-bottom: 1px solid #e6e6e6;
}

.el-table td {
color: #666;
font-size: 0.95rem;
}

.el-table tr {
transition: background 0.3s;
}

.el-table tr:hover {
background: rgba(212, 160, 23, 0.1);
}

.el-table .el-button--primary {
border-radius: 8px;
padding: 8px 16px;
background: #d4a017;
border: none;
}

.el-table .el-button--primary:hover {
background: #ecc94b;
}

.el-table .el-button--warning {
border-radius: 8px;
padding: 8px 16px;
background: #ed8936;
border: none;
}

.el-table .el-button--warning:hover {
background: #f6ad55;
}

.el-table .el-button--info {
border-radius: 8px;
padding: 8px 16px;
}

.el-table .btn-own-approved {
border-radius: 8px;
padding: 8px 16px;
background: #e53e3e !important;
border: none !important;
color: #fff !important;
}

.no-results {
text-align: center;
font-size: 1.2rem;
color: #666;
padding: 40px;
background: #fff;
border-radius: 12px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
margin: 30px 20px;
}

/* 对话框样式 */
.el-dialog {
border-radius: 12px;
box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.el-dialog__header {
background: linear-gradient(90deg, #d4a017, #b7791f);
border-radius: 12px 12px 0 0;
padding: 20px;
}

.el-dialog__title {
color: #fff;
font-weight: 600;
}

.el-dialog__body {
padding: 20px;
background: #fff;
}

.el-form-item {
margin-bottom: 20px;
}

.el-form-item__label {
font-size: 1rem;
font-weight: 500;
color: #333;
}

.el-input >>> .el-input__inner,
.el-textarea >>> .el-textarea__inner {
border-radius: 8px;
box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
transition: box-shadow 0.3s;
}

.el-input >>> .el-input__inner:focus,
.el-textarea >>> .el-textarea__inner:focus {
box-shadow: 0 0 8px rgba(212, 160, 23, 0.5);
}

.dialog-footer {
display: flex;
justify-content: flex-end;
gap: 12px;
}

.dialog-footer .el-button {
border-radius: 20px;
padding: 10px 20px;
}

.dialog-footer .el-button--primary {
background: #d4a017;
border: none;
}

.dialog-footer .el-button--primary:hover {
background: #ecc94b;
}

/* 上传组件样式 */
.el-upload .el-button--primary {
background: #d4a017;
border: none;
}

.el-upload .el-button--primary:hover {
background: #ecc94b;
}

.upload-preview {
margin-left: 10px;
color: #666;
font-size: 0.9rem;
font-style: italic;
}

/* 响应式设计 */
@media (max-width: 1200px) {
.booth-list-home {
  padding: 30px 15px;
}
.header {
  padding: 15px;
}
.welcome-message {
  font-size: 2rem;
}
}

@media (max-width: 900px) {
.header {
  flex-direction: column;
  gap: 15px;
  align-items: center;
}
.el-table {
  font-size: 0.9rem;
}
.no-results {
  margin: 20px 15px;
}
.el-dialog {
  width: 80%;
}
}

@media (max-width: 600px) {
.booth-list-home {
  padding: 20px 10px;
}
.welcome-message {
  font-size: 1.8rem;
}
.el-table {
  font-size: 0.85rem;
}
.el-table .el-button--primary,
.el-table .el-button--warning,
.el-table .el-button--info,
.el-table .btn-own-approved {
  padding: 6px 12px;
  font-size: 0.8rem;
}
.no-results {
  padding: 20px;
  font-size: 1rem;
}
.el-dialog {
  width: 90%;
}
.el-form-item__label {
  font-size: 0.9rem;
}
}
</style>