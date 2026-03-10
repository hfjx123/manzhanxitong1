<template>
  <div class="announcement-detail">
    <h1 class="announcement-title">{{ announcement.title }}</h1>
    <div class="content-container">
      <div class="image-gallery">
        <img
          v-for="(img, index) in splitImages(announcement.image)"
          :key="index"
          :src="getImageUrl(img)"
          alt="宣传图片"
          class="detail-image"
          @click="showImage(getImageUrl(img))"
        />
      </div>
      <div class="content" v-html="announcement.content"></div>
    </div>

    <!-- 图片放大弹窗 -->
    <div v-if="showImageModal" class="image-modal" @click="closeImage">
      <img :src="enlargedImage" alt="放大图片" class="enlarged-image" />
    </div>
  </div>
</template>

<script>
import axios from '../api/api';

export default {
  name: 'AnnouncementDetail',
  data() {
    return {
      announcement: {},
      showImageModal: false,
      enlargedImage: '',
    };
  },
  mounted() {
    this.fetchAnnouncementDetail();
  },
  methods: {
    fetchAnnouncementDetail() {
      const id = this.$route.params.id;
      axios
        .get(`/api/announcements/${id}`)
        .then((response) => {
          this.announcement = response.data;
        })
        .catch((error) => {
          console.error('获取宣传信息详情失败:', error);
        });
    },
    splitImages(image) {
      if (!image) return [];
      return image.split(',');
    },
    getImageUrl(img) {
      return `http://localhost:8080${img}`;
    },
    showImage(image) {
      this.enlargedImage = image;
      this.showImageModal = true;
    },
    closeImage() {
      this.showImageModal = false;
    },
  },
};
</script>

<style scoped>
.announcement-detail {
  max-width: 1200px;
  margin: 50px auto;
  padding: 20px;
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  font-family: 'Poppins', sans-serif;
}

.announcement-title {
  font-size: 2.5rem;
  font-weight: 700;
  text-align: center;
  background: linear-gradient(90deg, #409eff, #1890ff);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin-bottom: 30px;
}

.content-container {
  margin-top: 20px;
}

.image-gallery {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  margin-bottom: 30px;
  justify-content: center;
}

.detail-image {
  width: 220px;
  height: 220px;
  object-fit: cover;
  cursor: pointer;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
}

.detail-image:hover {
  transform: scale(1.05);
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.2);
}

.content {
  font-size: 1.1rem;
  color: #333;
  line-height: 1.8;
  padding: 20px;
  background: #f9f9f9;
  border-radius: 10px;
}

.content >>> p, .content >>> div {
  margin-bottom: 15px;
}

.content >>> img {
  max-width: 100%;
  border-radius: 10px;
}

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
  z-index: 1000;
}

.enlarged-image {
  max-width: 90%;
  max-height: 90%;
  border-radius: 10px;
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
}

/* Responsive Design */
@media (max-width: 900px) {
  .announcement-title {
    font-size: 2rem;
  }

  .detail-image {
    width: 180px;
    height: 180px;
  }

  .content {
    font-size: 1rem;
    padding: 15px;
  }
}

@media (max-width: 600px) {
  .announcement-title {
    font-size: 1.8rem;
  }

  .detail-image {
    width: 150px;
    height: 150px;
  }

  .content {
    font-size: 0.9rem;
    padding: 10px;
  }
}
</style>