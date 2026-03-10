<template>
  <div class="competition-home">
    <div class="header">
      <h1 class="welcome-title">欢迎参与比赛活动</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入比赛名称"
          class="search-input"
        ></el-input>
        <el-button type="primary" icon="el-icon-search" @click="filterCompetitions">搜索</el-button>
      </div>
    </div>
    <div class="competition-grid">
      <!-- 比赛卡片 -->
      <div
        v-for="competition in filteredCompetitions"
        :key="competition.competitionId"
        class="competition-card"
        @click="openDetail(competition)"
      >
        <div class="competition-image-wrapper">
          <img
            :src="getImageUrl(competition.image)"
            alt="比赛图片"
            class="competition-image"
          />
          <i class="el-icon-medal competition-icon"></i>
        </div>
        <h3 class="competition-name">{{ competition.name }}</h3>
        <p class="competition-location">地点：{{ competition.location }}</p>
        <p class="competition-rules">
          {{ getShortRules(competition.rules) }}
        </p>
        <!-- 动态切换申请按钮 -->
        <el-button
          v-if="appliedCompetitionIds.has(competition.competitionId)"
          type="info"
          size="small"
          disabled
          class="apply-button"
          @click.stop
        >已申请</el-button>
        <el-button
          v-else
          type="success"
          size="small"
          @click.stop="applyCompetition(competition.competitionId)"
          class="apply-button"
        >申请</el-button>
      </div>
      <div v-if="!filteredCompetitions.length" class="no-results">
        暂无比赛活动！
      </div>
    </div>
    <!-- 比赛详情弹窗 -->
    <el-dialog
      title="比赛详情"
      :visible.sync="detailDialogVisible"
      width="500px"
      append-to-body
    >
      <div v-if="currentCompetition" class="detail-content">
        <div
          class="detail-image-wrapper"
          v-if="getImageUrl(currentCompetition.image)"
        >
          <img
            :src="getImageUrl(currentCompetition.image)"
            alt="比赛大图"
            class="detail-image"
          />
        </div>
        <h2 class="detail-title">{{ currentCompetition.name }}</h2>
        <p class="detail-meta">地点：{{ currentCompetition.location }}</p>
        <p class="detail-description">
          规则：{{ currentCompetition.rules || '暂无规则' }}
        </p>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="detailDialogVisible = false">关 闭</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import api from '../api/api';

export default {
  name: 'CompetitionList',
  data() {
    return {
      competitions: [], // 存储所有比赛数据
      filteredCompetitions: [], // 存储过滤后的比赛数据
      searchQuery: '', // 搜索关键词
      loading: false, // 加载状态
      appliedCompetitionIds: new Set(), // 存储已申请的比赛 ID
      detailDialogVisible: false,
      currentCompetition: null,
    };
  },
  created() {
    this.fetchCompetitions(); // 获取比赛数据
    this.fetchUserApplications(); // 获取用户申请记录
  },
  methods: {
    // 获取所有比赛
    async fetchCompetitions() {
      this.loading = true;
      try {
        const response = await api.get('/api/competitions');
        this.competitions = response.data;
        this.filteredCompetitions = [...this.competitions];
        console.log('Fetched competitions:', this.competitions);
      } catch (error) {
        console.error('Error fetching competitions:', error);
        this.$message.error('获取比赛活动失败，请重试');
      } finally {
        this.loading = false;
      }
    },

    // 获取用户已申请的比赛
    async fetchUserApplications() {
      const uId = localStorage.getItem('accountId');
      if (!uId) {
        console.log('No user logged in, skipping fetch applications');
        return;
      }
      try {
        const response = await api.get(`/api/competition-applications/user/${uId}`);
        this.appliedCompetitionIds = new Set(response.data.map(app => app.competitionId));
        console.log('Fetched user applications, applied IDs:', this.appliedCompetitionIds);
      } catch (error) {
        console.error('Error fetching user applications:', error);
        this.$message.error('获取申请记录失败，请重试');
      }
    },

    // 过滤比赛（按名称搜索）
    filterCompetitions() {
      if (!this.searchQuery.trim()) {
        this.filteredCompetitions = [...this.competitions];
      } else {
        const query = this.searchQuery.trim().toLowerCase();
        this.filteredCompetitions = this.competitions.filter((competition) =>
          competition.name.toLowerCase().includes(query)
        );
      }
      console.log('Filtered competitions:', this.filteredCompetitions);
    },

    // 获取规则简略内容（前 100 个字符）
    getShortRules(rules) {
      if (!rules) return '暂无规则';
      return rules.length > 100 ? rules.slice(0, 100) + '...' : rules;
    },

    getImageUrl(imagePath) {
      const baseUrl = 'http://localhost:8080';
      if (!imagePath) {
        return 'https://via.placeholder.com/400x240?text=%E6%AF%94%E8%B5%9B';
      }
      const first = imagePath.split(',')[0].trim();
      return `${baseUrl}${first}`;
    },

    openDetail(competition) {
      this.currentCompetition = competition;
      this.detailDialogVisible = true;
    },

    // 申请比赛
    async applyCompetition(competitionId) {
      const uId = localStorage.getItem('accountId');
      if (!uId) {
        this.$message.error('请先登录');
        this.$router.push({ path: '/login', query: { redirect: this.$route.fullPath } });
        return;
      }

      try {
        const application = {
          competitionId,
          uId: parseInt(uId),
          createBy: `user_${uId}`,
          updateBy: `user_${uId}`,
          remark: '报名比赛'
        };
        const response = await api.post('/api/competition-applications', application);
        console.log('Application submitted:', response.data);
        this.$message.success('申请提交成功');
        // 更新已申请的比赛 ID 集合
        this.appliedCompetitionIds.add(competitionId);
      } catch (error) {
        console.error('Error submitting application:', error);
        this.$message.error('申请提交失败，请重试');
      }
    }
  }
};
</script>

<style scoped>
.competition-home {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #e6f0ff 0%, #f3e8ff 100%); /* 蓝紫渐变背景 */
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
}

/* Header */
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 40px;
  padding: 20px;
  background: linear-gradient(90deg, #409eff, #805ad5); /* 蓝紫渐变 */
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.welcome-title {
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

.search-input {
  width: 250px;
}

.search-input >>> .el-input__inner {
  border-radius: 20px;
  border: none;
  padding: 10px 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.3s;
}

.search-input >>> .el-input__inner:focus {
  box-shadow: 0 0 8px rgba(64, 158, 255, 0.5);
}

.el-button--primary {
  border-radius: 20px;
  padding: 10px 20px;
  background: #805ad5;
  border: none;
  transition: background 0.3s;
}

.el-button--primary:hover {
  background: #9f7aea;
}

/* Competition Grid */
.competition-grid {
  display: grid !important;
  grid-template-columns: repeat(2, 1fr) !important;
  gap: 30px !important;
  width: 100% !important;
  box-sizing: border-box !important;
}

/* Competition Card */
.competition-card {
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  padding: 20px;
  transition: transform 0.3s, box-shadow 0.3s;
  position: relative;
  border: 2px solid transparent;
  background-clip: padding-box;
}

.competition-card:hover {
  transform: scale(1.03);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
  border-image: linear-gradient(90deg, #409eff, #805ad5) 1;
}

.competition-icon {
  position: absolute;
  top: 15px;
  right: 15px;
  font-size: 1.8rem;
  color: #fadb14; /* 金色奖牌 */
  animation: pulse 1.5s infinite;
}

.competition-name {
  font-size: 1.8rem;
  font-weight: 600;
  background: linear-gradient(90deg, #409eff, #805ad5);
  background-clip: text; /* Standard property for broader support */
  -webkit-background-clip: text;
  color: transparent; /* Standard property for fallback */
  -webkit-text-fill-color: transparent;
  margin: 0 0 15px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.competition-location {
  font-size: 1rem;
  color: #555;
  margin: 0 0 10px;
  font-weight: 500;
}

.competition-rules {
  font-size: 0.95rem;
  color: #777;
  line-height: 1.6;
  margin: 0 0 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  cursor: pointer;
}

/* Buttons */
.apply-button {
  margin-top: 10px;
  border-radius: 8px;
  padding: 8px 20px;
  transition: transform 0.3s, background 0.3s;
}

.el-button--success {
  background: #67c23a;
  border: none;
}

.el-button--success:hover {
  background: #85ce61;
  transform: translateY(-2px);
}

.el-button--info {
  background: #909399;
  border: none;
  opacity: 0.7;
}

.el-button--info:hover {
  background: #a6a9ad;
}

/* Tooltip */
.el-tooltip__popper.is-dark {
  max-width: 400px;
  white-space: normal;
  word-break: break-word;
  line-height: 1.5;
  padding: 12px;
  font-size: 14px;
  background: #2c3e50;
  border-radius: 8px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
}

/* No Results */
.no-results {
  grid-column: span 2;
  text-align: center;
  font-size: 1.2rem;
  color: #777;
  padding: 40px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

/* Animations */
@keyframes pulse {
  0%, 100% { transform: scale(1); }
  50% { transform: scale(1.2); }
}

/* Responsive Design */
@media (max-width: 900px) {
  .competition-grid {
    grid-template-columns: 1fr !important;
  }

  .welcome-title {
    font-size: 2rem;
  }

  .competition-name {
    font-size: 1.5rem;
  }

  .competition-location, .competition-rules {
    font-size: 0.9rem;
  }

  .search-input {
    width: 200px;
  }

  .no-results {
    grid-column: span 1;
  }
}

@media (max-width: 600px) {
  .header {
    flex-direction: column;
    gap: 15px;
    padding: 15px;
  }

  .welcome-title {
    font-size: 1.8rem;
  }

  .competition-card {
    padding: 15px;
  }

  .competition-icon {
    font-size: 1.5rem;
  }

  .apply-button {
    padding: 6px 15px;
  }
}
</style>