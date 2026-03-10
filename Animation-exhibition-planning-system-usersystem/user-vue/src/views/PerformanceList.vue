<template>
  <div class="performance-home">
    <div class="header">
      <h1 class="welcome-title">表演信息</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入表演名称"
          class="search-input"
        ></el-input>
        <el-button type="primary" icon="el-icon-search" @click="filterPerformances">
          搜索
        </el-button>
      </div>
    </div>
    <div class="performance-grid">
      <div v-for="performance in filteredPerformances" :key="performance.performanceId" class="performance-card">
        <div class="card-container">
          <div class="image-container" @click="showImage(getFirstImage(performance.image))">
            <img :src="getFirstImage(performance.image)" alt="表演图片" class="performance-image" />
          </div>
          <div class="info-container">
            <h2 @click="goToDetail(performance.performanceId)" class="performance-title">{{ performance.name }}</h2>
            <p class="location">地点：{{ performance.location }}</p>
            <p class="intro">{{ stripHtml(performance.description) }}</p>
          </div>
        </div>
      </div>
      <div v-if="!filteredPerformances.length" class="no-results">暂无表演信息！</div>
    </div>

    <!-- 图片放大弹窗 -->
    <div v-if="showImageModal" class="image-modal" @click="closeImage">
      <span class="close-button" @click="closeImage">&times;</span>
      <img :src="enlargedImage" alt="放大图片" class="enlarged-image" />
    </div>
  </div>
</template>

<script>
import api from '../api/api';

export default {
  name: 'PerformanceList',
  data() {
    return {
      performances: [], // 存储所有状态为 0 的表演数据
      filteredPerformances: [], // 存储过滤后的表演数据
      searchQuery: '', // 搜索关键词
      showImageModal: false, // 控制图片放大弹窗
      enlargedImage: '', // 当前放大的图片
    };
  },
  mounted() {
    this.fetchPerformances(); // 页面加载时获取数据
  },
  methods: {
    // 获取所有状态为 0 的表演
    fetchPerformances() {
      api
        .get('/api/performances/available')
        .then((response) => {
          this.performances = response.data;
          this.filteredPerformances = [...this.performances];
          console.log('Fetched performances:', this.performances);
        })
        .catch((error) => {
          console.error('获取表演信息失败:', error);
          this.$message.error('获取表演信息失败，请重试');
        });
    },

    // 根据名称过滤表演
    filterPerformances() {
      if (!this.searchQuery.trim()) {
        this.filteredPerformances = [...this.performances];
      } else {
        const query = this.searchQuery.trim().toLowerCase();
        this.filteredPerformances = this.performances.filter((performance) =>
          performance.name.toLowerCase().includes(query)
        );
      }
      console.log('Filtered performances:', this.filteredPerformances);
    },

    // 获取第一张图片并拼接端口
    getFirstImage(image) {
      if (!image) return 'https://via.placeholder.com/250';
      const images = image.split(',');
      return `http://localhost:8080${images[0].trim()}`;
    },

    // 去除 HTML 标签并截取前 100 个字符
    stripHtml(content) {
      if (!content) return '暂无描述';
      const stripped = content.replace(/<[^>]+>/g, '');
      return stripped.length > 100 ? stripped.substring(0, 100) + '...' : stripped;
    },

    // 点击图片放大
    showImage(image) {
      this.enlargedImage = image;
      this.showImageModal = true;
    },

    // 关闭图片放大
    closeImage() {
      this.showImageModal = false;
    },

    // 跳转到详情页
    goToDetail(id) {
      this.$router.push({ path: `/performances/${id}` });
    },
  },
};
</script>

<style scoped>
.performance-home {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #f5f7fa 0%, #fef6f6 100%);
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
  background: linear-gradient(90deg, #e91e63, #8e24aa);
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
  box-shadow: 0 0 8px rgba(233, 30, 99, 0.5);
}

.el-button--primary {
  border-radius: 20px;
  padding: 10px 20px;
  background: #8e24aa;
  border: none;
  transition: background 0.3s;
}

.el-button--primary:hover {
  background: #ad1457;
}

/* Performance Grid */
.performance-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
}

.performance-card {
  transition: transform 0.3s, box-shadow 0.3s;
}

.performance-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.card-container {
  display: flex;
  background: #fff;
  border-radius: 15px;
  overflow: hidden;
  height: 280px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  transition: all 0.3s;
}

.image-container {
  width: 280px;
  height: 280px;
  overflow: hidden;
  cursor: pointer;
}

.performance-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.performance-image:hover {
  transform: scale(1.1);
}

.info-container {
  flex: 1;
  padding: 20px;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.performance-title {
  font-size: 1.8rem;
  font-weight: 600;
  background: linear-gradient(90deg, #e91e63, #8e24aa);
  background-clip: text; /* Standard property for broader support */
  -webkit-background-clip: text;
  color: transparent; /* Standard property for fallback */
  -webkit-text-fill-color: transparent;
  margin-bottom: 15px;
  cursor: pointer;
  transition: opacity 0.3s;
}

.performance-title:hover {
  opacity: 0.8;
}

.location {
  font-size: 1rem;
  color: #555;
  margin-bottom: 10px;
  font-weight: 500;
}

.intro {
  font-size: 0.95rem;
  color: #777;
  line-height: 1.6;
}

/* Image Modal */
.image-modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.8);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 2000;
  animation: fadeIn 0.3s ease;
}

.close-button {
  position: absolute;
  top: 20px;
  right: 20px;
  font-size: 2rem;
  color: #fff;
  cursor: pointer;
  transition: color 0.3s;
}

.close-button:hover {
  color: #e91e63;
}

.enlarged-image {
  max-width: 90%;
  max-height: 90%;
  border-radius: 10px;
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
}

/* No Results */
.no-results {
  grid-column: span 2;
  text-align: center;
  font-size: 1.2rem;
  color: #777;
  padding: 40px;
}

/* Animations */
@keyframes fadeIn {
  from { opacity: 0; }
  to { opacity: 1; }
}

/* Responsive Design */
@media (max-width: 900px) {
  .performance-grid {
    grid-template-columns: 1fr;
  }

  .welcome-title {
    font-size: 2rem;
  }

  .card-container {
    flex-direction: column;
    height: auto;
  }

  .image-container {
    width: 100%;
    height: 200px;
  }

  .info-container {
    padding: 15px;
  }

  .search-input {
    width: 200px;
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

  .performance-title {
    font-size: 1.5rem;
  }

  .location, .intro {
    font-size: 0.9rem;
  }
}
</style>