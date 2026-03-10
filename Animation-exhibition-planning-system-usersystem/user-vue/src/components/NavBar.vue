<template>
  <div class="navbar">
    <el-menu :default-active="$route.path" mode="horizontal" class="custom-menu">
      <!-- 首页（非参展商显示） -->
      <el-menu-item v-if="!isExhibitor" index="/mall">
        <router-link to="/mall" class="nav-link">首页</router-link>
      </el-menu-item>
      <!-- 票务预定（非参展商显示） -->
      <el-menu-item v-if="!isExhibitor" index="/tickets">
        <router-link to="/tickets" class="nav-link">票务预定</router-link>
      </el-menu-item>
      <!-- 展位申请（仅参展商或非普通用户显示） -->
      <el-menu-item v-if="isExhibitor || !isRegularUser" index="/booths">
        <router-link to="/booths" class="nav-link">展位申请</router-link>
      </el-menu-item>
      <!-- 现场浏览（非参展商显示） -->
      <el-submenu v-if="!isExhibitor" index="/live-browse">
        <template #title>
          <span class="nav-link">现场浏览</span>
        </template>
        <el-menu-item index="/costumes">
          <router-link to="/costumes" class="dropdown-link">服饰浏览</router-link>
        </el-menu-item>
        <el-menu-item index="/merchandise">
          <router-link to="/merchandise" class="dropdown-link">周边浏览</router-link>
        </el-menu-item>
        <el-menu-item index="/food-stalls">
          <router-link to="/food-stalls" class="dropdown-link">餐饮浏览</router-link>
        </el-menu-item>
      </el-submenu>
      <!-- 活动浏览（非参展商显示） -->
      <el-submenu v-if="!isExhibitor" index="/event-browse">
        <template #title>
          <span class="nav-link">活动浏览</span>
        </template>
        <el-menu-item index="/performances">
          <router-link to="/performances" class="dropdown-link">表演浏览</router-link>
        </el-menu-item>
        <el-menu-item index="/lotteries">
          <router-link to="/lotteries" class="dropdown-link">抽奖浏览</router-link>
        </el-menu-item>
        <el-menu-item index="/competitions">
          <router-link to="/competitions" class="dropdown-link">比赛浏览</router-link>
        </el-menu-item>
      </el-submenu>
      <!-- 反馈（所有角色显示，参展商仅显示此和展位申请） -->
      <el-submenu index="/feedback">
        <template #title>
          <span class="nav-link">反馈</span>
        </template>
        <el-menu-item index="/surveys">
          <router-link to="/surveys" class="dropdown-link">调查问卷</router-link>
        </el-menu-item>
        <el-menu-item index="/feedbacks">
          <router-link to="/feedbacks" class="dropdown-link">投诉建议</router-link>
        </el-menu-item>
      </el-submenu>

      <!-- 右上角头像 -->
      <div class="user-avatar">
        <el-dropdown @command="handleDropdown">
          <span class="el-dropdown-link">
            <el-avatar :size="40" :src="require('@/assets/avatars/my-avatar.png')" />
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <!-- 非参展商显示完整选项 -->
              <el-dropdown-item v-if="!isExhibitor" command="my-tickets">
                <router-link to="/my-tickets" class="dropdown-link">我的购票</router-link>
              </el-dropdown-item>
              <el-dropdown-item v-if="!isExhibitor" command="my-applications">
                <router-link to="/my-applications" class="dropdown-link">我的比赛</router-link>
              </el-dropdown-item>
              <el-dropdown-item v-if="!isExhibitor" command="profile">
                <router-link to="/profile" class="dropdown-link">个人资料</router-link>
              </el-dropdown-item>
              <el-dropdown-item v-if="!isExhibitor" command="change-password">
                <router-link to="/change-password" class="dropdown-link">修改密码</router-link>
              </el-dropdown-item>
              <!-- 所有角色显示退出 -->
              <el-dropdown-item divided command="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </el-menu>
  </div>
</template>

<script>
export default {
  computed: {
    // 判断是否为参展商（角色 ID 包含 2）
    isExhibitor() {
      const roleIds = JSON.parse(localStorage.getItem('roleIds') || '[]');
      return roleIds.includes(2);
    },
    // 判断是否为普通用户（角色 ID 包含 1）
    isRegularUser() {
      const roleIds = JSON.parse(localStorage.getItem('roleIds') || '[]');
      return roleIds.includes(1);
    },
  },
  methods: {
    handleDropdown(command) {
      if (command === "logout") {
        localStorage.removeItem("token");
        this.$router.push("/login");
      }
    },
  },
};
</script>

<style scoped>
/* ===== 基础设置 ===== */
.navbar {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  z-index: 1000;
  font-family: 'Poppins', sans-serif;
}

/* ===== 导航栏菜单 ===== */
.custom-menu.el-menu--horizontal {
  background: linear-gradient(to right, rgba(64, 158, 255, 0.8), rgba(24, 144, 255, 0.8)); /* #409eff to #1890ff */
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  border-bottom: none;
  box-shadow: 0 4px 12px rgba(0, 50, 150, 0.2);
  padding: 0 80px 0 20px; /* 右侧留出头像空间 */
  height: 60px;
  border-radius: 0 0 12px 12px;
}

/* ===== 菜单项和子菜单标题 ===== */
.custom-menu.el-menu--horizontal > .el-menu-item,
.custom-menu.el-menu--horizontal > .el-submenu > .el-submenu__title {
  height: 60px;
  line-height: 60px;
  color: #ffffff;
  font-size: 16px;
  font-weight: 600;
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.2);
  padding: 0 20px;
  background: transparent;
  border-bottom: none;
  transition: transform 0.3s ease, background 0.3s ease, color 0.3s ease;
}

/* 悬浮效果 */
.custom-menu.el-menu--horizontal > .el-menu-item:hover,
.custom-menu.el-menu--horizontal > .el-submenu > .el-submenu__title:hover {
  background: rgba(255, 255, 255, 0.2);
  color: #40c4ff; /* 参考 MallHome.vue 按钮悬浮 */
  transform: translateY(-3px);
}

/* 激活状态 */
.custom-menu.el-menu--horizontal > .el-menu-item.is-active,
.custom-menu.el-menu--horizontal > .el-submenu.is-active > .el-submenu__title {
  background: rgba(255, 255, 255, 0.3);
  color: #40c4ff;
  position: relative;
}

/* 激活下划线（动漫风格） */
.custom-menu.el-menu--horizontal > .el-menu-item.is-active::after,
.custom-menu.el-menu--horizontal > .el-submenu.is-active > .el-submenu__title::after {
  content: '';
  position: absolute;
  bottom: 8px;
  left: 50%;
  transform: translateX(-50%);
  width: 70%;
  height: 3px;
  background: linear-gradient(to right, #409eff, #1890ff);
  border-radius: 2px;
}

/* ===== 链接样式 ===== */
.nav-link, .dropdown-link {
  text-decoration: none;
  color: inherit;
  display: block;
  transition: color 0.3s ease;
}

/* ===== 下拉菜单（现场浏览、活动浏览、反馈） ===== */
::v-deep .el-menu--popup {
  border-radius: 10px;
  box-shadow: 0 6px 15px rgba(0, 50, 150, 0.3);
  padding: 0; /* 移除上下内边距，取消蓝边 */
  min-width: 80px; /* 宽度 80px */
  background: #1890ff; /* 纯色背景，移除渐变 */
  transform: translateX(-50%); /* 居中 */
  left: 50% !important; /* 配合 transform 居中 */
}

/* 下拉菜单项 */
::v-deep .el-menu--popup .el-menu-item {
  color: #ffffff;
  height: 36px; /* 减小高度 */
  line-height: 36px;
  font-size: 12px; /* 减小字体 */
  font-weight: 500;
  padding: 0 8px; /* 减小内边距 */
  background: transparent;
  transition: background 0.3s ease, color 0.3s ease;
  white-space: nowrap; /* 防止换行 */
  overflow: hidden; /* 隐藏溢出 */
  text-overflow: ellipsis; /* 显示省略号 */
}

/* 下拉菜单悬浮 */
::v-deep .el-menu--popup .el-menu-item:hover {
  background: rgba(255, 255, 255, 0.2);
  color: #40c4ff;
}

/* 下拉菜单链接 */
::v-deep .el-menu--popup .el-menu-item a.dropdown-link {
  color: inherit;
  display: block;
  height: 100%;
  width: 100%;
  text-decoration: none;
}

/* ===== 头像下拉菜单项 ===== */
::v-deep .el-dropdown-menu__item {
  color: #606266; /* Element UI 默认文字颜色 */
  height: 40px;
  line-height: 40px;
  font-size: 13px; /* 适配动漫风格 */
  font-weight: 500;
  padding: 0 10px; /* 紧凑内边距 */
  background: transparent;
  transition: background 0.3s ease, color 0.3s ease;
}

/* 头像下拉菜单悬浮 */
::v-deep .el-dropdown-menu__item:hover {
  background: rgba(64, 158, 255, 0.1); /* 浅蓝色悬浮 */
  color: #40c4ff; /* 与 MallHome.vue 协调 */
}

/* 头像下拉菜单链接 */
::v-deep .el-dropdown-menu__item a.dropdown-link {
  color: inherit;
  display: block;
  height: 100%;
  width: 100%;
  text-decoration: none;
}

/* ===== Dropdown 分割线 ===== */
::v-deep .el-dropdown-menu__item--divided {
  margin: 6px 0;
  border-top: 1px solid rgba(0, 0, 0, 0.1); /* Element UI 默认分割线 */
}

::v-deep .el-dropdown-menu__item--divided::before {
  display: none;
}

::v-deep .el-dropdown-menu__item--divided {
  color: #ff6b6b; /* 保留动漫风格红色 */
}

::v-deep .el-dropdown-menu__item--divided:hover {
  background: rgba(255, 107, 107, 0.1);
  color: #ff8787;
}

/* ===== 右上角头像 ===== */
.user-avatar {
  position: absolute;
  top: 50%;
  right: 25px;
  transform: translateY(-50%);
  display: flex;
  align-items: center;
}

.el-dropdown-link .el-avatar {
  border: 2px solid transparent;
  border-image: linear-gradient(to right, #409eff, #1890ff) 1;
  border-radius: 50%;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.el-dropdown-link:hover .el-avatar {
  transform: scale(1.15);
  box-shadow: 0 0 12px rgba(64, 158, 255, 0.7); /* #409eff */
}

/* ===== 子菜单箭头 ===== */
.custom-menu.el-menu--horizontal > .el-submenu .el-submenu__title .el-submenu__icon-arrow {
  color: #ffffff;
}

::v-deep .el-menu--popup .el-submenu__title .el-submenu__icon-arrow {
  color: #ffffff;
}

/* ===== 响应式设计 ===== */
@media (max-width: 1200px) {
  .custom-menu.el-menu--horizontal {
    padding: 0 60px 0 15px;
  }
  .custom-menu.el-menu--horizontal > .el-menu-item,
  .custom-menu.el-menu--horizontal > .el-submenu > .el-submenu__title {
    font-size: 15px;
    padding: 0 15px;
  }
  .user-avatar {
    right: 20px;
  }
}

@media (max-width: 900px) {
  .custom-menu.el-menu--horizontal {
    padding: 0 40px 0 10px;
  }
  .custom-menu.el-menu--horizontal > .el-menu-item,
  .custom-menu.el-menu--horizontal > .el-submenu > .el-submenu__title {
    font-size: 14px;
    padding: 0 12px;
  }
  .user-avatar {
    right: 15px;
  }
  .el-dropdown-link .el-avatar {
    width: 36px !important;
    height: 36px !important;
  }
  ::v-deep .el-menu--popup {
    min-width: 75px; /* 调窄到 75px */
  }
  ::v-deep .el-menu--popup .el-menu-item {
    font-size: 11px; /* 减小字体 */
    padding: 0 6px; /* 减小内边距 */
  }
  ::v-deep .el-dropdown-menu__item {
    font-size: 12px; /* 减小字体 */
    padding: 0 8px; /* 减小内边距 */
  }
}

@media (max-width: 600px) {
  .custom-menu.el-menu--horizontal {
    padding: 0 20px 0 5px;
    flex-wrap: wrap;
  }
  .custom-menu.el-menu--horizontal > .el-menu-item,
  .custom-menu.el-menu--horizontal > .el-submenu > .el-submenu__title {
    font-size: 13px;
    padding: 0 10px;
  }
  .user-avatar {
    right: 10px;
  }
  .el-dropdown-link .el-avatar {
    width: 32px !important;
    height: 32px !important;
  }
  ::v-deep .el-menu--popup {
    min-width: 70px; /* 调窄到 70px */
  }
  ::v-deep .el-menu--popup .el-menu-item {
    font-size: 11px; /* 减小字体 */
    padding: 0 6px; /* 减小内边距 */
  }
  ::v-deep .el-dropdown-menu__item {
    font-size: 12px; /* 减小字体 */
    padding: 0 8px; /* 减小内边距 */
  }
}
</style>

<style>
/* 全局样式覆盖 Element UI 默认宽度，仅针对 el-menu--popup */
.el-menu--popup,
.el-menu--popup.el-menu {
  min-width: 80px !important;
  width: 80px !important;
  max-width: 80px !important;
  background: #1890ff !important; /* 纯色背景，移除渐变 */
  border: none !important;
  border-radius: 10px !important;
  box-shadow: 0 6px 15px rgba(0, 50, 150, 0.3) !important;
  padding: 0 !important; /* 移除上下内边距，取消蓝边 */
  transform: translateX(-50%) !important; /* 居中 */
  left: 50% !important; /* 配合 transform 居中 */
}

/* 响应式设计 */
@media (max-width: 900px) {
  .el-menu--popup,
  .el-menu--popup.el-menu {
    min-width: 75px !important;
    width: 75px !important;
    max-width: 75px !important;
  }
}

@media (max-width: 600px) {
  .el-menu--popup,
  .el-menu--popup.el-menu {
    min-width: 70px !important;
    width: 70px !important;
    max-width: 70px !important;
  }
}
</style>