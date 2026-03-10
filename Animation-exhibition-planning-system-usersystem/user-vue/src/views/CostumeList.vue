<template>
  <div class="costume-home">
    <div class="category-header">
      <h1 class="welcome-message">欢迎浏览动漫服饰</h1>
      <div class="search-and-category">
        <el-input
          v-model="searchQuery"
          placeholder="请输入服饰名称"
          class="search-input"
        ></el-input>
        <el-button type="primary" icon="el-icon-search" @click="filterCostumes">搜索</el-button>
        <el-select v-model="selectedCategory" placeholder="请选择分类" @change="filterCostumes" class="category-select">
          <el-option
            key="all"
            label="全部"
            value="all"
          />
          <el-option
            v-for="category in categories"
            :key="category"
            :label="category"
            :value="category"
          />
        </el-select>
      </div>
    </div>
    <div class="costume-grid">
      <!-- 服饰卡片 -->
      <div
        v-for="costume in filteredCostumes"
        :key="costume.costumeId"
        class="costume-card"
        @click="openDetail(costume)"
      >
        <div class="costume-image-wrapper">
          <el-carousel
            :interval="5000"
            type="card"
            height="200px"
            indicator-position="none"
            arrow="always"
          >
            <el-carousel-item
              v-for="(image, index) in getCostumeImages(costume.image)"
              :key="index"
            >
              <img
                :src="getImageUrl(image)"
                alt="服饰图片"
                class="costume-image"
                @click.stop="openImage(getImageUrl(image))"
              />
            </el-carousel-item>
          </el-carousel>
        </div>
        <h3 class="costume-name">{{ costume.name }}</h3>
        <p class="costume-category">分类：{{ costume.category }}</p>
        <p class="costume-description">
          {{ getShortDescription(costume.description) }}
        </p>
        <p class="costume-rental-fee">
          租赁费用：¥{{ costume.rentalFee.toFixed(2) }}
        </p>
      </div>
      <div v-if="!filteredCostumes.length" class="no-results">
        暂无服饰！
      </div>
    </div>

    <!-- 服饰详情弹窗 -->
    <el-dialog
      title="服饰详情"
      :visible.sync="detailDialogVisible"
      width="600px"
      append-to-body
    >
      <div v-if="currentCostume" class="detail-content">
        <div class="detail-carousel" v-if="getCostumeImages(currentCostume.image).length">
          <el-carousel
            :interval="5000"
            type="card"
            height="260px"
            indicator-position="outside"
          >
            <el-carousel-item
              v-for="(image, index) in getCostumeImages(currentCostume.image)"
              :key="index"
            >
              <img
                :src="getImageUrl(image)"
                alt="服饰图片"
                class="detail-image"
                @click.stop="openImage(getImageUrl(image))"
              />
            </el-carousel-item>
          </el-carousel>
        </div>
        <h2 class="detail-title">{{ currentCostume.name }}</h2>
        <p class="detail-meta">分类：{{ currentCostume.category }}</p>
        <p class="detail-meta">
          租赁费用：¥{{ currentCostume.rentalFee && currentCostume.rentalFee.toFixed(2) }}
        </p>
        <p class="detail-description">
          {{ currentCostume.description || '暂无描述' }}
        </p>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="detailDialogVisible = false">关 闭</el-button>
      </span>
    </el-dialog>

    <!-- 放大的图片模态框 -->
    <div v-if="isImageOpen" class="image-modal" @click.self="closeImage">
      <img
        :src="largeImageUrl"
        alt="服饰大图"
        class="large-image"
      />
      <button class="close-btn" @click.stop="closeImage">×</button>
    </div>
  </div>
</template>

<script>
import api from "../api/api";

export default {
  name: 'CostumeList',
  data() {
    return {
      costumes: [],
      filteredCostumes: [],
      categories: [],
      selectedCategory: 'all',
      searchQuery: '',
      loading: false,
      isImageOpen: false,
      largeImageUrl: "",
      detailDialogVisible: false,
      currentCostume: null,
    };
  },
  created() {
    this.fetchCostumes();
  },
  methods: {
    async fetchCostumes() {
      this.loading = true;
      try {
        const response = await api.get("/api/costumes/available");
        this.costumes = response.data;
        this.filteredCostumes = [...this.costumes];
        this.updateCategories();
        console.log("Fetched costumes:", this.costumes);
      } catch (error) {
        console.error("Error fetching costumes:", error);
        this.$message.error("获取服饰失败，请重试");
      } finally {
        this.loading = false;
      }
    },

    updateCategories() {
      this.categories = [...new Set(this.costumes.map(costume => costume.category))];
      console.log("Updated categories:", this.categories);
    },

    filterCostumes() {
      let filtered = [...this.costumes];

      if (this.selectedCategory !== 'all') {
        filtered = filtered.filter(costume => costume.category === this.selectedCategory);
      }

      if (this.searchQuery.trim()) {
        const query = this.searchQuery.trim().toLowerCase();
        filtered = filtered.filter(costume =>
          costume.name.toLowerCase().includes(query)
        );
      }

      this.filteredCostumes = filtered;
      console.log("Filtered costumes:", this.filteredCostumes);
    },

    getCostumeImages(image) {
      if (!image) return [];
      return image.split(',').map(img => img.trim()).filter(img => img);
    },

    getImageUrl(imagePath) {
      const baseUrl = 'http://localhost:8080';
      if (imagePath) {
        return `${baseUrl}${imagePath}`;
      }
      return '';
    },

    getShortDescription(description) {
      if (!description) return '暂无描述';
      return description.length > 50 ? description.slice(0, 50) + "..." : description;
    },

    openDetail(costume) {
      this.currentCostume = costume;
      this.detailDialogVisible = true;
    },

    openImage(imageUrl) {
      this.largeImageUrl = imageUrl;
      this.isImageOpen = true;
      console.log("Opening image:", imageUrl);
    },

    closeImage() {
      this.isImageOpen = false;
      this.largeImageUrl = "";
      console.log("Closing image");
    },
  },
};
</script>

<style scoped>
.costume-home {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #f3e8ff 0%, #e6f0ff 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
  overflow: visible !important;
}

.category-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 40px;
  padding: 20px;
  background: linear-gradient(90deg, #805ad5, #409eff);
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  position: relative;
  z-index: 10; /* 确保高于普通卡片 */
}

.welcome-message {
  font-size: 2.5rem;
  font-weight: 700;
  color: #fff;
  margin: 0;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.2);
}

.search-and-category {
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
  box-shadow: 0 0 8px rgba(128, 90, 213, 0.5);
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

.category-select {
  width: 150px;
}

.category-select >>> .el-input__inner {
  border-radius: 20px;
  border: none;
  padding: 10px 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.category-select >>> .el-input__inner:focus {
  box-shadow: 0 0 8px rgba(128, 90, 213, 0.5);
}

.costume-grid {
  display: grid !important;
  grid-template-columns: repeat(4, 1fr) !important;
  gap: 30px !important;
  width: 100% !important;
  box-sizing: border-box !important;
  max-width: 100% !important;
  padding: 0 20px; /* 与 MerchandiseList.vue 一致 */
}

.costume-card {
  position: relative;
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
  border: 2px solid transparent;
  background-clip: padding-box;
  width: 100% !important;
  max-width: 100% !important;
  margin: 0 !important;
  z-index: 1;
}

.costume-card:hover {
  transform: scale(1.03);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
  border-image: linear-gradient(90deg, #805ad5, #409eff) 1;
  z-index: 20; /* 高于 header 的 z-index: 10 */
}

.costume-image-wrapper {
  position: relative;
  height: 200px;
  width: 100% !important;
  margin: 0 !important;
}

.el-carousel {
  width: 100%;
  height: 200px;
}

.el-carousel__item {
  background-color: #fff;
}

.costume-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.costume-image:hover {
  transform: scale(1.05);
}

.costume-name {
  font-size: 1.5rem;
  font-weight: 600;
  background: linear-gradient(90deg, #805ad5, #409eff);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin: 15px 0 10px;
  padding: 0 15px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.costume-category {
  font-size: 1rem;
  color: #666;
  margin: 0 15px 10px;
  padding: 0;
}

.costume-description {
  font-size: 0.95rem;
  color: #777;
  margin: 0 15px 10px;
  padding: 0;
  line-height: 1.5;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.costume-rental-fee {
  font-size: 1.2rem;
  color: #fadb14;
  margin: 0 15px 15px;
  padding: 0;
  font-weight: bold;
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

.detail-carousel {
  width: 100%;
  margin-bottom: 16px;
}

.detail-image {
  width: 100%;
  height: 260px;
  object-fit: cover;
  border-radius: 12px;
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
  margin: 2px 0;
}

.detail-description {
  font-size: 0.95rem;
  color: #606266;
  line-height: 1.6;
  margin-top: 10px;
  white-space: pre-wrap;
}

.image-modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.8);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000; /* 高于悬浮展示 */
}

.large-image {
  max-width: 90%;
  max-height: 90vh;
  object-fit: contain;
  border-radius: 10px;
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
}

.close-btn {
  position: absolute;
  top: 20px;
  right: 20px;
  background: #fff;
  border: none;
  border-radius: 50%;
  width: 40px;
  height: 40px;
  font-size: 1.5rem;
  cursor: pointer;
  color: #333;
  transition: background 0.3s, transform 0.3s;
}

.close-btn:hover {
  background: #ddd;
  transform: scale(1.1);
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .costume-grid {
    grid-template-columns: repeat(3, 1fr) !important;
  }
  .no-results {
    grid-column: span 3;
    margin: 20px 20px;
  }
}

@media (max-width: 900px) {
  .costume-grid {
    grid-template-columns: repeat(2, 1fr) !important;
  }
  .no-results {
    grid-column: span 2;
    margin: 20px 20px;
  }
  .costume-name {
    font-size: 1.3rem;
  }
  .costume-rental-fee {
    font-size: 1.1rem;
  }
  .costume-description,
  .costume-category {
    font-size: 0.9rem;
  }
  .full-name {
    font-size: 1.1rem;
  }
  .full-description {
    font-size: 0.8rem;
  }
}

@media (max-width: 600px) {
  .costume-grid {
    grid-template-columns: 1fr !important;
  }
  .no-results {
    grid-column: span 1;
    margin: 15px 15px;
  }
  .welcome-message {
    font-size: 1.8rem;
  }
  .category-header {
    flex-direction: column;
    gap: 15px;
    padding: 15px;
  }
  .search-and-category {
    flex-direction: column;
    gap: 10px;
    align-items: stretch;
  }
  .search-input {
    width: 100%;
  }
  .category-select {
    width: 100%;
  }
  .description-overlay {
    padding: 6px; /* 进一步减小内边距 */
  }
  .full-name {
    font-size: 1rem;
  }
  .full-description {
    font-size: 0.75rem;
  }
}
</style>