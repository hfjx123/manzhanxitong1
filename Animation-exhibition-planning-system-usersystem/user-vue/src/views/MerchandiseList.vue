<template>
  <div class="merchandise-home">
    <div class="header">
      <h1 class="welcome-message">欢迎浏览动漫周边</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入周边名称"
          class="search-input"
        ></el-input>
        <el-button type="primary" icon="el-icon-search" @click="filterMerchandise">搜索</el-button>
      </div>
    </div>
    <div class="merchandise-grid">
      <!-- 周边卡片 -->
      <div
        v-for="merch in filteredMerchandise"
        :key="merch.merchId"
        class="merchandise-card"
        @click="openDetail(merch)"
      >
        <div class="merchandise-image-wrapper">
          <img
            :src="getImageUrl(merch.image)"
            alt="周边图片"
            class="merchandise-image"
            @click.stop="openDetail(merch)"
          />
        </div>
        <h3 class="merchandise-name">{{ merch.name }}</h3>
        <p class="merchandise-description">
          {{ getShortDescription(merch.description) }}
        </p>
      </div>
      <div v-if="!filteredMerchandise.length" class="no-results">
        暂无周边！
      </div>
    </div>

    <!-- 周边详情弹窗 -->
    <el-dialog
      title="周边详情"
      :visible.sync="detailDialogVisible"
      width="500px"
      append-to-body
    >
      <div class="detail-content" v-if="currentMerch">
        <div class="detail-image-wrapper" v-if="getImageUrl(currentMerch.image)">
          <img
            :src="getImageUrl(currentMerch.image)"
            alt="周边大图"
            class="detail-image"
          />
        </div>
        <h2 class="detail-title">{{ currentMerch.name }}</h2>
        <p class="detail-description">
          {{ currentMerch.description || '暂无描述' }}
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
  name: 'MerchandiseList',
  data() {
    return {
      merchandise: [],
      filteredMerchandise: [],
      searchQuery: '',
      loading: false,
      detailDialogVisible: false,
      currentMerch: null,
    };
  },
  created() {
    this.fetchMerchandise();
  },
  methods: {
    async fetchMerchandise() {
      this.loading = true;
      try {
        const response = await api.get("/api/merchandise/available");
        this.merchandise = response.data;
        this.filteredMerchandise = [...this.merchandise];
        console.log("Fetched merchandise:", this.merchandise);
      } catch (error) {
        console.error("Error fetching merchandise:", error);
        this.$message.error("获取周边失败，请重试");
      } finally {
        this.loading = false;
      }
    },

    filterMerchandise() {
      if (!this.searchQuery.trim()) {
        this.filteredMerchandise = [...this.merchandise];
      } else {
        const query = this.searchQuery.trim().toLowerCase();
        this.filteredMerchandise = this.merchandise.filter(merch =>
          merch.name.toLowerCase().includes(query)
        );
      }
      console.log("Filtered merchandise:", this.filteredMerchandise);
    },

    getShortDescription(description) {
      if (!description) return '暂无描述';
      return description.length > 50 ? description.slice(0, 50) + "..." : description;
    },

    getImageUrl(imagePath) {
      const baseUrl = 'http://localhost:8080';
      if (!imagePath) {
        // 无图时使用在线占位图
        return 'https://via.placeholder.com/400x260?text=%E5%91%A8%E8%BE%B9';
      }
      // 支持逗号分隔的多图，优先取第一张
      const first = imagePath.split(',')[0].trim();
      return `${baseUrl}${first}`;
    },

    openDetail(merch) {
      this.currentMerch = merch;
      this.detailDialogVisible = true;
    },
  },
};
</script>

<style scoped>
.merchandise-home {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #e6f0ff 0%, #f3e8ff 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 40px;
  padding: 20px;
  background: linear-gradient(90deg, #409eff, #805ad5);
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
  box-shadow: 0 0 8px rgba(64, 158, 255, 0.5);
}

.el-button--primary {
  border-radius: 20px;
  padding: 10px 20px;
  background: #805ad5;
  border: none;
  transition: background 0.3s, transform 0.3s;
}

.el-button--primary:hover {
  background: #9f7aea;
  transform: translateY(-2px);
}

.merchandise-grid {
  display: grid !important;
  grid-template-columns: repeat(4, 1fr) !important;
  gap: 30px !important;
  width: 100% !important;
  box-sizing: border-box !important;
}

.merchandise-card {
  position: relative;
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 15px 15px 18px;
  transition: transform 0.3s, box-shadow 0.3s;
  border: 2px solid transparent;
  background-clip: padding-box;
  cursor: pointer;
  width: 100% !important;
  z-index: 1;
}

.merchandise-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
  border-image: linear-gradient(90deg, #409eff, #805ad5) 1;
  z-index: 20; /* 高于 header 的 z-index: 10 */
}

.merchandise-name {
  font-size: 1.5rem;
  font-weight: 600;
  background: linear-gradient(90deg, #409eff, #805ad5);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin: 0 0 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.merchandise-description {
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

.merchandise-image-wrapper {
  width: 100%;
  height: 180px;
  border-radius: 12px;
  overflow: hidden;
  margin-bottom: 12px;
  background: #f5f7fa;
}

.merchandise-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.merchandise-card:hover .merchandise-image {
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
}

.detail-content {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.detail-image-wrapper {
  width: 100%;
  max-height: 260px;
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
  margin: 8px 0 12px;
  text-align: center;
  color: #303133;
}

.detail-description {
  font-size: 0.95rem;
  color: #606266;
  line-height: 1.6;
  white-space: pre-wrap;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .merchandise-grid {
    grid-template-columns: repeat(3, 1fr) !important;
  }
  .no-results {
    grid-column: span 3;
  }
}

@media (max-width: 900px) {
  .merchandise-grid {
    grid-template-columns: repeat(2, 1fr) !important;
  }
  .no-results {
    grid-column: span 2;
  }
}

@media (max-width: 600px) {
  .merchandise-grid {
    grid-template-columns: 1fr !important;
  }

  .welcome-message {
    font-size: 1.8rem;
  }

  .merchandise-name {
    font-size: 1.3rem;
  }

  .merchandise-description {
    font-size: 0.9rem;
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
</style>