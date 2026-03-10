<template>
  <div class="food-stall-home">
    <div class="header">
      <h1 class="welcome-message">欢迎体验餐饮摊位</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入摊位名称"
          class="search-input"
        ></el-input>
        <el-button type="success" icon="el-icon-search" @click="filterFoodStalls">搜索</el-button>
      </div>
    </div>
    <div class="food-stall-grid">
      <!-- 摊位卡片 -->
      <div
        v-for="stall in filteredFoodStalls"
        :key="stall.stallId"
        class="food-stall-card"
        @click="openDetail(stall)"
      >
        <div class="food-stall-image-wrapper">
          <img
            :src="getImageUrl(stall.image)"
            alt="摊位图片"
            class="food-stall-image"
          />
        </div>
        <h3 class="food-stall-name">{{ stall.name }}</h3>
        <p class="food-stall-location">位置：{{ stall.location }}</p>
        <p class="food-stall-menu">
          {{ getShortMenu(stall.menu) }}
        </p>
      </div>
      <div v-if="!filteredFoodStalls.length" class="no-results">
        暂无摊位！
      </div>
    </div>

    <!-- 摊位详情弹窗 -->
    <el-dialog
      title="摊位详情"
      :visible.sync="detailDialogVisible"
      width="500px"
      append-to-body
    >
      <div v-if="currentStall" class="detail-content">
        <div class="detail-image-wrapper" v-if="getImageUrl(currentStall.image)">
          <img
            :src="getImageUrl(currentStall.image)"
            alt="摊位大图"
            class="detail-image"
          />
        </div>
        <h2 class="detail-title">{{ currentStall.name }}</h2>
        <p class="detail-meta">位置：{{ currentStall.location }}</p>
        <p class="detail-description">
          菜单：{{ currentStall.menu || '暂无菜单' }}
        </p>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="detailDialogVisible = false">关 闭</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import api from "../api/api";

export default {
  name: 'FoodStallList',
  data() {
    return {
      foodStalls: [],
      filteredFoodStalls: [],
      searchQuery: '',
      loading: false,
      detailDialogVisible: false,
      currentStall: null,
    };
  },
  created() {
    this.fetchFoodStalls();
  },
  methods: {
    async fetchFoodStalls() {
      this.loading = true;
      try {
        const response = await api.get("/api/food-stalls/available");
        this.foodStalls = response.data;
        this.filteredFoodStalls = [...this.foodStalls];
        console.log("Fetched food stalls:", this.foodStalls);
      } catch (error) {
        console.error("Error fetching food stalls:", error);
        this.$message.error("获取摊位失败，请重试");
      } finally {
        this.loading = false;
      }
    },

    filterFoodStalls() {
      if (!this.searchQuery.trim()) {
        this.filteredFoodStalls = [...this.foodStalls];
      } else {
        const query = this.searchQuery.trim().toLowerCase();
        this.filteredFoodStalls = this.foodStalls.filter(stall =>
          stall.name.toLowerCase().includes(query)
        );
      }
      console.log("Filtered food stalls:", this.filteredFoodStalls);
    },

    getShortMenu(menu) {
      if (!menu) return '暂无菜单';
      return menu.length > 50 ? menu.slice(0, 50) + "..." : menu;
    },

    getImageUrl(imagePath) {
      const baseUrl = 'http://localhost:8080';
      if (!imagePath) {
        return 'https://via.placeholder.com/400x240?text=%E9%A4%90%E9%A5%AE%E6%91%8A%E4%BD%8D';
      }
      const first = imagePath.split(',')[0].trim();
      return `${baseUrl}${first}`;
    },

    openDetail(stall) {
      this.currentStall = stall;
      this.detailDialogVisible = true;
    },
  },
};
</script>

<style scoped>
.food-stall-home {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #fffde7 0%, #f0f4c3 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 40px;
  padding: 20px;
  background: linear-gradient(90deg, #4caf50, #81c784);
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
  box-shadow: 0 0 8px rgba(76, 175, 80, 0.5);
}

.el-button--success {
  border-radius: 20px;
  padding: 10px 20px;
  background: #4caf50;
  border: none;
  transition: background 0.3s, transform 0.3s;
}

.el-button--success:hover {
  background: #66bb6a;
  transform: translateY(-2px);
}

.food-stall-grid {
  display: grid !important;
  grid-template-columns: repeat(4, 1fr) !important;
  gap: 30px !important;
  width: 100% !important;
  box-sizing: border-box !important;
  padding: 0 20px; /* 与 MerchandiseList.vue 一致 */
}

.food-stall-card {
  position: relative;
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 20px;
  transition: transform 0.3s, box-shadow 0.3s;
  border: 2px solid transparent;
  background-clip: padding-box;
  cursor: pointer;
  width: 100% !important;
  z-index: 1;
}

.food-stall-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
  border-image: linear-gradient(90deg, #4caf50, #81c784) 1;
  z-index: 20; /* 高于 header 的 z-index: 10 */
}

.food-stall-name {
  font-size: 1.5rem;
  font-weight: 600;
  background: linear-gradient(90deg, #4caf50, #81c784);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin: 0 0 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.food-stall-location {
  font-size: 1rem;
  color: #666;
  margin: 0 0 10px;
  line-height: 1.6;
}

.food-stall-menu {
  font-size: 1rem;
  color: #666;
  margin: 0;
  line-height: 1.6;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.food-stall-image-wrapper {
  width: 100%;
  height: 160px;
  border-radius: 12px;
  overflow: hidden;
  margin-bottom: 12px;
  background: #f5f7fa;
}

.food-stall-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.food-stall-card:hover .food-stall-image {
  transform: scale(1.05);
}

.no-results {
  grid-column: span 4;
  text-align: center;
  font-size: 1.2rem;
  color: #777;
  padding: 40px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  position: relative;
  z-index: 1;
  margin: 30px 20px; /* 与 MerchandiseList.vue 一致 */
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
  background: #f5f7fa;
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

/* 响应式设计 */
@media (max-width: 1200px) {
  .food-stall-grid {
    grid-template-columns: repeat(3, 1fr) !important;
  }
  .no-results {
    grid-column: span 3;
    margin: 20px 20px;
  }
}

@media (max-width: 900px) {
  .food-stall-grid {
    grid-template-columns: repeat(2, 1fr) !important;
  }
  .no-results {
    grid-column: span 2;
    margin: 20px 20px;
  }
  .food-stall-name {
    font-size: 1.3rem;
  }
  .food-stall-location,
  .food-stall-menu {
    font-size: 0.9rem;
  }
  .full-description {
    font-size: 0.8rem;
  }
}

@media (max-width: 600px) {
  .food-stall-grid {
    grid-template-columns: 1fr !important;
  }
  .no-results {
    grid-column: span 1;
    margin: 15px 15px;
  }
  .welcome-message {
    font-size: 1.8rem;
  }
  .header {
    flex-direction: column;
    gap: 15px;
    padding: 15px;
  }
  .search-container {
    flex-direction: column;
    gap: 10px;
    align-items: stretch;
  }
  .search-input {
    width: 100%;
  }
  .description-overlay {
    padding: 8px;
  }
}
</style>