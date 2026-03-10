<template>
  <div id="app">
    <!-- 判断当前页面是否需要导航栏 -->
    <NavBar v-if="showNavBar" />
    <div :class="{ 'content-with-navbar': showNavBar }">
      <router-view /> <!-- 渲染当前路由对应的组件 -->
    </div>
  </div>
</template>

<script>
import NavBar from "./components/NavBar.vue"; // 引入导航栏组件

export default {
  name: "App",
  components: {
    NavBar,
  },
  computed: {
    showNavBar() {
      // 判断当前路径是否需要显示导航栏
      const noNavBarRoutes = ["/login", "/register"]; // 不需要显示导航栏的路径
      return !noNavBarRoutes.includes(this.$route.path); // 不在此列表中的路径显示导航栏
    },
  },
};
</script>

<style>
#app {
  font-family: 'Poppins', Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  color: #2c3e50;
}

/* 当导航栏存在时，内容区域向下偏移 */
.content-with-navbar {
  margin-top: 60px; /* 60px 导航栏高度 + 20px 额外空间 */
  transition: margin-top 0.3s ease; /* 平滑过渡效果 */
}

/* 确保 router-view 内容适应 */
router-view {
  width: 100%;
  box-sizing: border-box;
}

/* 响应式调整 */
@media (max-width: 1200px) {
  .content-with-navbar {
    margin-top: 70px; /* 略微减小偏移 */
  }
}

@media (max-width: 900px) {
  .content-with-navbar {
    margin-top: 60px; /* 进一步减小 */
  }
}

@media (max-width: 600px) {
  .content-with-navbar {
    margin-top: 50px; /* 小屏幕更紧凑 */
  }
}
</style>