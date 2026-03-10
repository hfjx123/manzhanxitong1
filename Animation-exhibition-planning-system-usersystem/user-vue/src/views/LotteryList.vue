<template>
  <div class="lottery-home">
    <div class="header">
      <h1 class="welcome-title">欢迎参与抽奖活动</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入抽奖名称"
          class="search-input"
        ></el-input>
        <el-button type="warning" icon="el-icon-search" @click="filterLotteries">搜索</el-button>
      </div>
    </div>
    <div class="lottery-grid">
      <!-- 抽奖卡片 -->
      <div
        v-for="lottery in filteredLotteries"
        :key="lottery.lotteryId"
        class="lottery-card"
        @click="openDetail(lottery)"
      >
        <div class="lottery-image-wrapper">
          <img
            :src="getImageUrl(lottery.image)"
            alt="抽奖图片"
            class="lottery-image"
          />
          <i class="el-icon-present lottery-icon"></i>
        </div>
        <h3 class="lottery-name">{{ lottery.name }}</h3>
        <p class="lottery-location">地点：{{ lottery.location }}</p>
        <p class="lottery-description">
          {{ getShortDescription(lottery.description) }}
        </p>
      </div>
      <div v-if="!filteredLotteries.length" class="no-results">
        暂无抽奖活动！
      </div>
    </div>

    <!-- 抽奖详情弹窗 -->
    <el-dialog
      title="抽奖详情"
      :visible.sync="detailDialogVisible"
      width="500px"
      append-to-body
    >
      <div v-if="currentLottery" class="detail-content">
        <div class="detail-image-wrapper" v-if="getImageUrl(currentLottery.image)">
          <img
            :src="getImageUrl(currentLottery.image)"
            alt="抽奖大图"
            class="detail-image"
          />
        </div>
        <h2 class="detail-title">{{ currentLottery.name }}</h2>
        <p class="detail-meta">地点：{{ currentLottery.location }}</p>
        <p class="detail-description">
          {{ currentLottery.description || '暂无描述' }}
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
  name: 'LotteryList',
  data() {
    return {
      lotteries: [], // 存储所有状态为 0 的抽奖数据
      filteredLotteries: [], // 存储过滤后的抽奖数据
      searchQuery: '', // 搜索关键词
      loading: false, // 加载状态
      detailDialogVisible: false,
      currentLottery: null,
    };
  },
  created() {
    this.fetchLotteries(); // 页面创建时获取数据
  },
  methods: {
    // 获取所有状态为 0 的抽奖活动
    async fetchLotteries() {
      this.loading = true;
      try {
        const response = await api.get('/api/lotteries/available');
        this.lotteries = response.data;
        this.filteredLotteries = [...this.lotteries];
        console.log('Fetched lotteries:', this.lotteries);
      } catch (error) {
        console.error('Error fetching lotteries:', error);
        this.$message.error('获取抽奖活动失败，请重试');
      } finally {
        this.loading = false;
      }
    },

    // 过滤抽奖活动（按名称搜索）
    filterLotteries() {
      if (!this.searchQuery.trim()) {
        this.filteredLotteries = [...this.lotteries];
      } else {
        const query = this.searchQuery.trim().toLowerCase();
        this.filteredLotteries = this.lotteries.filter((lottery) =>
          lottery.name.toLowerCase().includes(query)
        );
      }
      console.log('Filtered lotteries:', this.filteredLotteries);
    },

    // 获取描述简略内容（前 100 个字符）
    getShortDescription(description) {
      if (!description) return '暂无描述';
      return description.length > 100 ? description.slice(0, 100) + '...' : description;
    },

    getImageUrl(imagePath) {
      const baseUrl = 'http://localhost:8080';
      if (!imagePath) {
        return 'https://via.placeholder.com/400x240?text=%E6%8A%BD%E5%A5%96';
      }
      const first = imagePath.split(',')[0].trim();
      return `${baseUrl}${first}`;
    },

    openDetail(lottery) {
      this.currentLottery = lottery;
      this.detailDialogVisible = true;
    },
  },
};
</script>

<style scoped>
.lottery-home {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #fff8e1 0%, #fff3e0 100%); /* 浅黄到浅橙渐变 */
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
  background: linear-gradient(90deg, #ffd700, #ff9800); /* 金色到橙色渐变 */
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  position: relative;
  z-index: 10;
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
  box-shadow: 0 0 8px rgba(255, 215, 0, 0.5);
}

.el-button--warning {
  border-radius: 20px;
  padding: 10px 20px;
  background: #ff9800;
  border: none;
  transition: background 0.3s, transform 0.3s;
}

.el-button--warning:hover {
  background: #f57c00;
  transform: translateY(-2px);
}

/* Lottery Grid */
.lottery-grid {
  display: grid !important;
  grid-template-columns: repeat(2, 1fr) !important; /* 每行 2 个卡片 */
  gap: 30px !important;
  width: 100% !important;
  box-sizing: border-box !important;
}

/* Lottery Card */
.lottery-card {
  position: relative;
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 20px;
  transition: all 0.3s ease; /* 平滑过渡 */
  border: 2px solid transparent;
  background-clip: padding-box;
  cursor: pointer;
  width: 100% !important;
  z-index: 1;
}

.lottery-card:hover {
  transform: translateY(-5px); /* 上移 5px */
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2); /* 增强阴影 */
  border-image: linear-gradient(90deg, #409eff, #1890ff) 1; /* 蓝色渐变边框 */
  z-index: 20; /* 高于 header 的 z-index: 10 */
}

.lottery-image-wrapper {
  position: relative;
  width: 100%;
  height: 180px;
  border-radius: 12px;
  overflow: hidden;
  margin-bottom: 12px;
  background: #fff7e0;
}

.lottery-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.lottery-card:hover .lottery-image {
  transform: scale(1.05);
}

.lottery-icon {
  position: absolute;
  top: 10px;
  right: 10px;
  font-size: 1.8rem;
  color: #ffd700;
  animation: sparkle 1.5s infinite;
}

.lottery-name {
  font-size: 1.8rem;
  font-weight: 600;
  background: linear-gradient(90deg, #ffd700, #ff9800);
  background-clip: text; /* Standard property for broader support */
  -webkit-background-clip: text;
  color: transparent; /* Standard property for fallback */
  -webkit-text-fill-color: transparent;
  margin: 0 0 15px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.lottery-location {
  font-size: 1rem;
  color: #555;
  margin: 0 0 10px;
  font-weight: 500;
}

.lottery-description {
  font-size: 0.95rem;
  color: #777;
  line-height: 1.6;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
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
  position: relative;
  z-index: 1;
}

.detail-content {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.detail-image-wrapper {
  width: 100%;
  max-height: 240px;
  border-radius: 12px;
  overflow: hidden;
  margin-bottom: 16px;
  background: #fff7e0;
}

.detail-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.detail-title {
  font-size: 1.6rem;
  margin: 8px 0 8px;
  text-align: center;
  color: #303133;
}

.detail-meta {
  font-size: 0.95rem;
  color: #606266;
  margin-bottom: 8px;
}

.detail-description {
  font-size: 0.95rem;
  color: #606266;
  line-height: 1.6;
  white-space: pre-wrap;
}

/* Animations */
@keyframes sparkle {
  0%, 100% { opacity: 1; }
  50% { opacity: 0.5; }
}

/* Responsive Design */
@media (max-width: 900px) {
  .lottery-grid {
    grid-template-columns: 1fr !important;
  }

  .welcome-title {
    font-size: 2rem;
  }

  .lottery-name {
    font-size: 1.5rem;
  }

  .lottery-location, .lottery-description {
    font-size: 0.9rem;
  }

  .search-input {
    width: 200px;
  }

  .no-results {
    grid-column: span 1;
  }

  .description-overlay {
    padding: 8px;
  }

  .full-description {
    font-size: 0.8rem;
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

  .lottery-card {
    padding: 15px;
  }

  .lottery-icon {
    font-size: 1.5rem;
  }

  .search-container {
    flex-direction: column;
    gap: 10px;
    align-items: stretch;
  }

  .search-input {
    width: 100%;
  }
}
</style>