<template>
  <div class="mall-home">
    <div class="header">
      <h1 class="welcome-title">宣传信息</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入标题"
          class="search-input"
        ></el-input>
        <el-button type="primary" icon="el-icon-search" @click="filterAnnouncements">搜索</el-button>
      </div>
    </div>
    <el-row :gutter="20" class="announcement-list">
      <el-col :span="24" v-for="announcement in filteredAnnouncements" :key="announcement.announcementId" class="announcement-card">
        <div class="card-container">
          <div class="image-container" @click="showImage(getFirstImage(announcement.image))">
            <img :src="getFirstImage(announcement.image)" alt="宣传图片" class="announcement-image" />
          </div>
          <div class="info-container">
            <h2 @click="goToDetail(announcement.announcementId)" class="announcement-title">{{ announcement.title }}</h2>
            <p class="intro">{{ stripHtml(announcement.content) }}</p>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 图片放大弹窗 -->
    <div v-if="showImageModal" class="image-modal" @click="closeImage">
      <img :src="enlargedImage" alt="放大图片" class="enlarged-image" />
    </div>
  </div>
</template>

<script>
import axios from '../api/api';

export default {
  name: 'MallHome',
  data() {
    return {
      announcements: [],
      filteredAnnouncements: [],
      searchQuery: '',
      showImageModal: false,
      enlargedImage: '',
    };
  },
  mounted() {
    const roleIds = JSON.parse(localStorage.getItem('roleIds') || '[]');
    if (roleIds.includes(2)) {
      this.$router.push('/booths');
    } else {
      this.fetchAnnouncements();
    }
  },
  methods: {
    fetchAnnouncements() {
      axios
        .get('/api/announcements/active')
        .then((response) => {
          this.announcements = response.data;
          this.filteredAnnouncements = [...this.announcements];
        })
        .catch((error) => {
          console.error('获取宣传信息失败:', error);
        });
    },

    filterAnnouncements() {
      if (!this.searchQuery.trim()) {
        this.filteredAnnouncements = [...this.announcements];
      } else {
        const query = this.searchQuery.trim().toLowerCase();
        this.filteredAnnouncements = this.announcements.filter((announcement) =>
          announcement.title.toLowerCase().includes(query)
        );
      }
    },

    getFirstImage(image) {
      if (!image) return '';
      const images = image.split(',');
      return `http://localhost:8080${images[0]}`;
    },

    stripHtml(content) {
      if (!content) return '';
      const stripped = content.replace(/<[^>]+>/g, '');
      return stripped.length > 100 ? stripped.substring(0, 100) + '...' : stripped;
    },

    showImage(image) {
      this.enlargedImage = image;
      this.showImageModal = true;
    },

    closeImage() {
      this.showImageModal = false;
    },

    goToDetail(id) {
      this.$router.push({ path: `/announcement/detail/${id}` });
    },
  },
};
</script>

<style scoped>
.mall-home {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #f0f7ff 0%, #fff5f5 100%);
  min-height: 100vh;
  font-family: 'Poppins', sans-serif;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 40px;
  padding: 20px;
  background: linear-gradient(90deg, #409eff, #1890ff);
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
  background: #1890ff;
  border: none;
  transition: background 0.3s;
}

.el-button--primary:hover {
  background: #40c4ff;
}

.announcement-list {
  padding: 0 20px;
}

.announcement-card {
  margin-bottom: 30px;
}

.card-container {
  display: flex;
  background: #fff;
  border-radius: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  border: 2px solid transparent;
  background-clip: padding-box;
  height: 300px;
}

.card-container:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
  border-image: linear-gradient(90deg, #409eff, #1890ff) 1;
}

.image-container {
  width: 300px;
  height: 300px;
  cursor: pointer;
  overflow: hidden;
}

.announcement-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.image-container:hover .announcement-image {
  transform: scale(1.05);
}

.info-container {
  flex: 1;
  padding: 20px;
  text-align: left;
}

.announcement-title {
  font-size: 1.8rem;
  font-weight: 600;
  background: linear-gradient(90deg, #409eff, #1890ff);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin: 0 0 15px 0;
  cursor: pointer;
}

.announcement-title:hover {
  text-decoration: underline;
}

.intro {
  font-size: 1rem;
  color: #666;
  line-height: 1.6;
  margin: 0;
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
  .card-container {
    flex-direction: column;
    height: auto;
  }

  .image-container {
    width: 100%;
    height: 250px;
  }

  .info-container {
    padding: 15px;
  }

  .announcement-title {
    font-size: 1.5rem;
  }

  .intro {
    font-size: 0.9rem;
  }
}

@media (max-width: 600px) {
  .header {
    flex-direction: column;
    gap: 15px;
    padding: 15px;
  }

  .welcome-title {
    font-size: 2rem;
  }

  .search-input {
    width: 200px;
  }
}
</style>