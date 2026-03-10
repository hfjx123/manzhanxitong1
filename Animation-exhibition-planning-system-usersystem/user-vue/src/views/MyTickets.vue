<template>
  <div class="my-tickets">
    <div class="header">
      <h1>我的票务</h1>
    </div>
    <el-row :gutter="20" class="ticket-list">
      <el-col :span="24" v-for="order in orders" :key="order.orderId" class="ticket-card">
        <div class="card-container">
          <div class="info-container">
            <h3 class="ticket-title">{{ getTicketName(order.ticketId) }}</h3>
            <p class="intro"><strong>类型:</strong> {{ getTicketType(order.ticketId) }}</p>
            <p class="intro"><strong>有效期:</strong> {{ formatDate(getTicketValidStart(order.ticketId)) }} 至 {{ formatDate(getTicketValidEnd(order.ticketId)) }}</p>
            <p class="intro"><strong>购买数量:</strong> {{ order.quantity }}</p>
            <p class="intro"><strong>总价:</strong> ¥{{ order.totalPrice.toFixed(2) }}</p>
            <p class="intro"><strong>订单时间:</strong> {{ formatDate(order.orderTime) }}</p>
            <p class="intro"><strong>票务唯一码:</strong> {{ order.ticketCode }}</p>
            <p class="intro"><strong>用户信息:</strong> {{ order.client }}</p>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import axios from '../api/api'; // 引入自定义 axios

export default {
name: 'MyTickets',
data() {
  return {
    orders: [], // 存储用户订单
    tickets: [], // 存储所有票务信息
  };
},
mounted() {
  this.fetchTickets(); // 先获取所有票务信息
  this.fetchOrders(); // 获取用户订单
},
methods: {
  // 获取所有票务信息
  fetchTickets() {
    axios
      .get('/api/tickets')
      .then((response) => {
        this.tickets = response.data;
      })
      .catch((error) => {
        console.error('获取票务信息失败:', error);
        this.$message.error('获取票务信息失败');
      });
  },

  // 获取用户订单
  fetchOrders() {
    const accountId = localStorage.getItem('accountId'); // 使用 accountId
    axios
      .get(`/api/ticket-orders/user/${accountId}`)
      .then((response) => {
        this.orders = response.data;
      })
      .catch((error) => {
        console.error('获取订单失败:', error);
        this.$message.error('获取订单失败');
      });
  },

  // 根据 ticketId 获取票务名称
  getTicketName(ticketId) {
    const ticket = this.tickets.find((t) => t.ticketId === ticketId);
    return ticket ? ticket.name : '未知票务';
  },

  // 根据 ticketId 获取票务类型
  getTicketType(ticketId) {
    const ticket = this.tickets.find((t) => t.ticketId === ticketId);
    return ticket ? ticket.type : '未知类型';
  },

  // 根据 ticketId 获取票务开始时间
  getTicketValidStart(ticketId) {
    const ticket = this.tickets.find((t) => t.ticketId === ticketId);
    return ticket ? ticket.validStart : null;
  },

  // 根据 ticketId 获取票务结束时间
  getTicketValidEnd(ticketId) {
    const ticket = this.tickets.find((t) => t.ticketId === ticketId);
    return ticket ? ticket.validEnd : null;
  },

  // 格式化日期
  formatDate(date) {
    if (!date) return '';
    const d = new Date(date);
    const year = d.getFullYear();
    const month = String(d.getMonth() + 1).padStart(2, '0');
    const day = String(d.getDate()).padStart(2, '0');
    const hours = String(d.getHours()).padStart(2, '0');
    const minutes = String(d.getMinutes()).padStart(2, '0');
    const seconds = String(d.getSeconds()).padStart(2, '0');
    return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
  },
},
};
</script>

<style scoped>
.my-tickets {
max-width: 1600px;
margin: 0 auto;
padding: 40px 20px;
background: linear-gradient(135deg, #fff7e6 0%, #feebc8 100%);
min-height: 100vh;
font-family: 'Poppins', sans-serif;
box-sizing: border-box;
}

.header {
display: flex;
justify-content: center;
align-items: center;
margin-bottom: 40px;
padding: 20px;
background: linear-gradient(90deg, #f6ad55, #ed8936);
border-radius: 12px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
position: relative;
z-index: 10;
}

.header h1 {
font-size: 2.5rem;
font-weight: 700;
color: #fff;
margin: 0;
text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.2);
}

.ticket-list {
margin-top: 20px;
}

.ticket-card {
margin-bottom: 30px;
}

.card-container {
background: #fff;
border-radius: 15px;
box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
padding: 20px;
transition: transform 0.3s, box-shadow 0.3s;
border: 2px solid transparent;
background-clip: padding-box;
}

.card-container:hover {
transform: scale(1.03);
box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
border-image: linear-gradient(90deg, #f6ad55, #ed8936) 1;
}

.info-container {
text-align: left;
}

.ticket-title {
font-size: 1.5rem;
font-weight: 600;
background: linear-gradient(90deg, #f6ad55, #ed8936);
background-clip: text;
-webkit-background-clip: text;
color: transparent;
-webkit-text-fill-color: transparent;
margin: 0 0 15px;
}

.intro {
font-size: 0.95rem;
color: #666;
margin: 0 0 10px;
line-height: 1.5;
}

.intro strong {
color: #2d3748;
font-weight: 600;
}

/* 响应式设计 */
@media (max-width: 1200px) {
.my-tickets {
  padding: 30px 15px;
}
.header {
  padding: 15px;
}
.header h1 {
  font-size: 2rem;
}
}

@media (max-width: 900px) {
.ticket-title {
  font-size: 1.3rem;
}
.intro {
  font-size: 0.9rem;
}
.card-container {
  padding: 15px;
}
}

@media (max-width: 600px) {
.my-tickets {
  padding: 20px 10px;
}
.header h1 {
  font-size: 1.8rem;
}
.ticket-title {
  font-size: 1.2rem;
}
.intro {
  font-size: 0.85rem;
}
.card-container {
  padding: 12px;
}
}
</style>