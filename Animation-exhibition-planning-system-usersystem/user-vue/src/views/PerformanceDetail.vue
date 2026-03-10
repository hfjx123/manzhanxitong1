<template>
  <div class="performance-detail">
    <h1 class="detail-title">{{ performance.name }}</h1>
    <p class="location"><i class="el-icon-location"></i> 地点：{{ performance.location }}</p>
    <div class="content-container">
      <div class="image-gallery">
        <img
          v-for="(img, index) in splitImages(performance.image)"
          :key="index"
          :src="getImageUrl(img)"
          alt="表演图片"
          class="detail-image"
          @click="showImage(getImageUrl(img))"
        />
      </div>
      <div class="content-card">
        <div class="content" v-html="performance.description"></div>
      </div>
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
  name: 'PerformanceDetail',
  data() {
    return {
      performance: {}, // 存储单个表演数据
      showImageModal: false, // 控制图片放大弹窗
      enlargedImage: '', // 当前放大的图片
    };
  },
  mounted() {
    this.fetchPerformanceDetail(); // 页面加载时获取详情数据
  },
  methods: {
    // 获取单个表演详情
    fetchPerformanceDetail() {
      const id = this.$route.params.id;
      api
        .get(`/api/performances/${id}`)
        .then((response) => {
          this.performance = response.data;
          console.log('Fetched performance detail:', this.performance);
        })
        .catch((error) => {
          console.error('获取表演详情失败:', error);
          this.$message.error('获取表演详情失败，请重试');
        });
    },

    // 分割图片字段
    splitImages(image) {
      if (!image) return [];
      return image.split(',').map(img => img.trim());
    },

    // 拼接图片 URL
    getImageUrl(img) {
      return img ? `http://localhost:8080${img}` : 'https://via.placeholder.com/200';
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
  },
};
</script>

<style scoped>
.performance-detail {
  max-width: 1200px;
  margin: 60px auto;
  padding: 0 20px;
  background: linear-gradient(135deg, #f5f7fa 0%, #fef6f6 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
}

.detail-title {
  font-size: 2.8rem;
  font-weight: 700;
  background: linear-gradient(90deg, #e91e63, #8e24aa);
  background-clip: text; /* Standard property for broader support */
  -webkit-background-clip: text;
  color: transparent; /* Standard property for fallback */
  -webkit-text-fill-color: transparent;
  text-align: center;
  margin-bottom: 20px;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.1);
}

.location {
  font-size: 1.2rem;
  color: #555;
  text-align: center;
  margin-bottom: 30px;
  font-weight: 500;
}

.location .el-icon-location {
  color: #e91e63;
  margin-right: 5px;
}

.content-container {
  display: flex;
  gap: 30px;
  margin-top: 30px;
}

.image-gallery {
  flex: 1;
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
  gap: 15px;
}

.detail-image {
  width: 100%;
  height: 220px;
  object-fit: cover;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s;
}

.detail-image:hover {
  transform: scale(1.05);
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.2);
}

.content-card {
  flex: 2;
  background: #fff;
  border-radius: 15px;
  padding: 30px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.3s;
}

.content-card:hover {
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.content {
  font-size: 1.1rem;
  color: #333;
  line-height: 1.8;
}

.content >>> p, .content >>> div {
  margin-bottom: 15px;
}

.content >>> img {
  max-width: 100%;
  border-radius: 10px;
}

/* Image Modal */
.image-modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.8);
  backdrop-filter: blur(5px);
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
  animation: zoomIn 0.3s ease;
}

/* Animations */
@keyframes fadeIn {
  from { opacity: 0; }
  to { opacity: 1; }
}

@keyframes zoomIn {
  from { transform: scale(0.8); opacity: 0; }
  to { transform: scale(1); opacity: 1; }
}

/* Responsive Design */
@media (max-width: 900px) {
  .content-container {
    flex-direction: column;
  }

  .image-gallery {
    grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
  }

  .detail-image {
    height: 180px;
  }

  .content-card {
    padding: 20px;
  }
}

@media (max-width: 600px) {
  .detail-title {
    font-size: 2rem;
  }

  .location {
    font-size: 1rem;
  }

  .content {
    font-size: 1rem;
  }

  .image-gallery {
    grid-template-columns: 1fr;
  }

  .detail-image {
    height: 200px;
  }
}
</style>