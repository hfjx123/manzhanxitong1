const { defineConfig } = require('@vue/cli-service');
module.exports = defineConfig({
  devServer: {
    port: 3000, // 前端开发服务器的端口
    proxy: {
      '/api': {
        target: 'http://localhost:9090', // 后端接口地址
        changeOrigin: true,             // 允许跨域
        // 不需要 pathRewrite，因为前后端路径一致
      },
    },
  },
  transpileDependencies: true,
});
