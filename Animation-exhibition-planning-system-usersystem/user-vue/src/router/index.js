import Vue from 'vue';
import Router from 'vue-router';
import axios from 'axios';

// 页面组件
import Login from '../views/Login.vue';
import Register from '../views/Register.vue';
import MallHome from '../views/MallHome.vue';
import UserProfile from '../views/UserProfile.vue';
import ChangePassword from '../views/ChangePassword.vue';
import AnnouncementDetail from '../views/AnnouncementDetail.vue';
import TicketList from '../views/TicketList.vue';
import MyTickets from '../views/MyTickets.vue';
import CostumeList from '../views/CostumeList.vue';
import MerchandiseList from '../views/MerchandiseList.vue';
import FoodStallList from '../views/FoodStallList.vue';
import PerformanceList from '../views/PerformanceList.vue';
import PerformanceDetail from '../views/PerformanceDetail.vue';
import LotteryList from '../views/LotteryList.vue';
import CompetitionList from '../views/CompetitionList.vue';
import MyApplications from '../views/MyApplications.vue';
import SurveyList from '../views/SurveyList.vue';
import SurveyDetail from '../views/SurveyDetail.vue';
import FeedbackList from '../views/FeedbackList.vue'; 
import BoothList from '../views/BoothList.vue'; 

Vue.use(Router);

const router = new Router({
  mode: 'history',
  routes: [
    { path: '/', redirect: '/login' },
    { path: '/login', name: 'UserLogin', component: Login },
    { path: '/register', name: 'UserRegister', component: Register },
    {
      path: '/mall',
      name: 'MallHome',
      component: MallHome,
      meta: { requiresAuth: true },
    },
    {
      path: '/profile',
      name: 'UserProfile',
      component: UserProfile,
      meta: { requiresAuth: true },
    },
    {
      path: '/change-password',
      name: 'ChangePassword',
      component: ChangePassword,
      meta: { requiresAuth: true },
    },
    {
      path: '/announcement/detail/:id',
      name: 'AnnouncementDetail',
      component: AnnouncementDetail,
      meta: { requiresAuth: true },
    },
    {
      path: '/tickets',
      name: 'TicketList',
      component: TicketList,
      meta: { requiresAuth: true },
    },
    {
      path: '/my-tickets',
      name: 'MyTickets',
      component: MyTickets,
      meta: { requiresAuth: true },
    },
    {
      path: '/costumes',
      name: 'CostumeList',
      component: CostumeList,
      meta: { requiresAuth: true },
    },
    {
      path: '/merchandise',
      name: 'MerchandiseList',
      component: MerchandiseList,
      meta: { requiresAuth: true },
    },
    {
      path: '/food-stalls',
      name: 'FoodStallList',
      component: FoodStallList,
      meta: { requiresAuth: true },
    },
    {
      path: '/performances',
      name: 'PerformanceList',
      component: PerformanceList,
      meta: { requiresAuth: true },
    },
    {
      path: '/performances/:id',
      name: 'PerformanceDetail',
      component: PerformanceDetail,
      meta: { requiresAuth: true },
    },
    {
      path: '/lotteries',
      name: 'LotteryList',
      component: LotteryList,
      meta: { requiresAuth: true },
    },
    {
      path: '/competitions',
      name: 'CompetitionList',
      component: CompetitionList,
      meta: { requiresAuth: true },
    },
    {
      path: '/my-applications',
      name: 'MyApplications',
      component: MyApplications,
      meta: { requiresAuth: true },
    },
    {
      path: '/surveys',
      name: 'SurveyList',
      component: SurveyList,
      meta: { requiresAuth: true },
    },
    {
      path: '/surveys/:id',
      name: 'SurveyDetail',
      component: SurveyDetail,
      meta: { requiresAuth: true },
    },
    {
      path: '/feedbacks',
      name: 'FeedbackList',
      component: FeedbackList,
      meta: { requiresAuth: true },
    },
    {
      path: '/booths',
      name: 'BoothList',
      component: BoothList,
      meta: { requiresAuth: true },
    },
  ],
});

// Token 验证逻辑
async function validateToken() {
  const token = localStorage.getItem('token');
  if (!token) return false;

  try {
    const response = await axios.get('/api/auth/validate', {
      headers: { Authorization: `Bearer ${token}` },
    });
    return response.status === 200;
  } catch (error) {
    return false;
  }
}

// 路由守卫
router.beforeEach(async (to, from, next) => {
  if (to.matched.some((record) => record.meta.requiresAuth)) {
    const isValid = await validateToken();
    if (!isValid) {
      localStorage.removeItem('token');
      alert('登录已过期，请重新登录');
      next({ path: '/login', query: { redirect: to.fullPath } });
    } else {
      next();
    }
  } else {
    next();
  }
});

export default router;