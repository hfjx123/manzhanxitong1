<template>
  <div class="my-applications">
    <div class="header">
      <h1 class="welcome-message">我的比赛申请</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入比赛名称"
          style="width: 200px; margin-right: 10px;"
        ></el-input>
        <el-button type="primary" icon="el-icon-search" @click="filterApplications">搜索</el-button>
      </div>
    </div>
    <el-table
      :data="filteredApplications"
      style="width: 100%"
      border
      stripe
      :fit="true"
    >
      <el-table-column prop="competitionName" label="比赛名称" min-width="250"></el-table-column>
      <el-table-column prop="createTime" label="报名时间" min-width="200">
        <template slot-scope="scope">
          {{ formatDate(scope.row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" min-width="150">
        <template slot-scope="scope">
          {{ getStatusText(scope.row.status) }}
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注" min-width="250"></el-table-column>
      <el-table-column label="操作" min-width="150">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.status !== 2"
            type="danger"
            size="small"
            @click="exitApplication(scope.row.applicationId)"
          >退出活动</el-button>
          <el-button
            v-else
            type="info"
            size="small"
            disabled
          >已退出</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div v-if="!filteredApplications.length" class="no-results">
      暂无比赛申请记录！
    </div>
  </div>
</template>

<script>
import api from '../api/api';

export default {
name: 'MyApplications',
data() {
  return {
    applications: [], // 存储用户申请数据
    filteredApplications: [], // 存储过滤后的申请数据
    competitions: [], // 存储所有比赛数据（用于获取比赛名称）
    searchQuery: '', // 搜索关键词
    loading: false, // 加载状态
  };
},
created() {
  this.fetchCompetitions(); // 获取所有比赛
  this.fetchApplications(); // 获取用户申请
},
methods: {
  // 获取所有比赛（用于匹配比赛名称）
  async fetchCompetitions() {
    try {
      const response = await api.get('/api/competitions');
      this.competitions = response.data;
      console.log('Fetched competitions:', this.competitions);
    } catch (error) {
      console.error('Error fetching competitions:', error);
      this.$message.error('获取比赛信息失败，请重试');
    }
  },

  // 获取用户申请
  async fetchApplications() {
    const uId = localStorage.getItem('accountId');
    if (!uId) {
      this.$message.error('请先登录');
      this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
      return;
    }
    this.loading = true;
    try {
      const response = await api.get(`/api/competition-applications/user/${uId}`);
      this.applications = response.data.map(app => ({
        ...app,
        competitionName: this.getCompetitionName(app.competitionId),
      }));
      this.filteredApplications = [...this.applications];
      console.log('Fetched applications:', this.applications);
    } catch (error) {
      console.error('Error fetching applications:', error);
      this.$message.error('获取申请记录失败，请重试');
    } finally {
      this.loading = false;
    }
  },

  // 获取比赛名称
  getCompetitionName(competitionId) {
    const competition = this.competitions.find(c => c.competitionId === competitionId);
    return competition ? competition.name : '未知比赛';
  },

  // 过滤申请（按比赛名称搜索）
  filterApplications() {
    if (!this.searchQuery.trim()) {
      this.filteredApplications = [...this.applications];
    } else {
      const query = this.searchQuery.trim().toLowerCase();
      this.filteredApplications = this.applications.filter(app =>
        app.competitionName.toLowerCase().includes(query)
      );
    }
    console.log('Filtered applications:', this.filteredApplications);
  },

  // 格式化日期（使用原生 JavaScript）
  formatDate(date) {
    if (!date) return '未知';
    const d = new Date(date);
    const pad = num => String(num).padStart(2, '0');
    return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())} ${pad(d.getHours())}:${pad(d.getMinutes())}:${pad(d.getSeconds())}`;
  },

  // 获取状态文本
  getStatusText(status) {
    return { 0: '未通过', 1: '已通过', 2: '已退出' }[status] || '未知';
  },

  // 退出活动
  async exitApplication(applicationId) {
    const uId = localStorage.getItem('accountId');
    if (!uId) {
      this.$message.error('请先登录');
      this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
      return;
    }
    this.$confirm('确定要退出此比赛活动吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    })
      .then(async () => {
        try {
          const updateData = {
            status: 2,
            updateBy: `user_${uId}`,
          };
          const response = await api.put(`/api/competition-applications/${applicationId}`, updateData);
          console.log('Application exited:', response.data);
          this.$message.success('退出活动成功');
          // 更新本地数据
          const app = this.applications.find(a => a.applicationId === applicationId);
          if (app) {
            app.status = 2;
            this.filteredApplications = [...this.applications];
          }
        } catch (error) {
          console.error('Error exiting application:', error);
          this.$message.error('退出活动失败，请重试');
        }
      })
      .catch(() => {
        this.$message.info('已取消退出');
      });
  },
},
};
</script>

<style scoped>
.my-applications {
max-width: 1600px;
margin: 0 auto;
padding: 40px 20px;
background: linear-gradient(135deg, #e6fffa 0%, #b2f5ea 100%);
min-height: 100vh;
font-family: 'Poppins', sans-serif;
box-sizing: border-box;
}

.header {
display: flex;
justify-content: space-between;
align-items: center;
margin-bottom: 40px;
padding: 20px;
background: linear-gradient(90deg, #48bb78, #38a169);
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

.search-container {
display: flex;
align-items: center;
gap: 10px;
}

.search-container .el-input {
width: 250px;
}

.search-container >>> .el-input__inner {
border-radius: 20px;
border: none;
padding: 10px 20px;
box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
transition: box-shadow 0.3s;
}

.search-container >>> .el-input__inner:focus {
box-shadow: 0 0 8px rgba(72, 187, 120, 0.5);
}

.el-button--primary {
border-radius: 20px;
padding: 10px 20px;
background: #48bb78;
border: none;
transition: background 0.3s, transform 0.3s;
}

.el-button--primary:hover {
background: #68d391;
transform: translateY(-2px);
}

.el-table {
background: #fff;
border-radius: 12px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
border: 1px solid #e6e6e6;
}

.el-table th {
background: linear-gradient(90deg, #48bb78, #38a169);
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
background: rgba(72, 187, 120, 0.1);
}

.el-table .el-button--danger {
border-radius: 8px;
padding: 8px 16px;
background: #e53e3e;
border: none;
}

.el-table .el-button--danger:hover {
background: #f56565;
}

.el-table .el-button--info {
border-radius: 8px;
padding: 8px 16px;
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

/* 响应式设计 */
@media (max-width: 1200px) {
.my-applications {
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
  align-items: flex-start;
}
.search-container {
  width: 100%;
  flex-direction: column;
  align-items: stretch;
}
.search-container .el-input {
  width: 100%;
}
.el-table {
  font-size: 0.9rem;
}
.no-results {
  margin: 20px 15px;
}
}

@media (max-width: 600px) {
.my-applications {
  padding: 20px 10px;
}
.welcome-message {
  font-size: 1.8rem;
}
.el-table {
  font-size: 0.85rem;
}
.el-table .el-button--danger,
.el-table .el-button--info {
  padding: 6px 12px;
  font-size: 0.8rem;
}
.no-results {
  padding: 20px;
  font-size: 1rem;
}
}
</style>