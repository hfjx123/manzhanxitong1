<template>
  <div class="ticket-home">
    <div class="header">
      <h1 class="welcome-title">门票信息</h1>
      <div class="search-container">
        <el-input
          v-model="searchQuery"
          placeholder="请输入票务名称"
          class="search-input"
        ></el-input>
        <el-button type="primary" icon="el-icon-search" @click="searchTickets">搜索</el-button>
      </div>
    </div>
    <el-tabs v-model="activeType" @tab-click="handleTabClick" class="ticket-tabs">
      <el-tab-pane label="全部" name="all"></el-tab-pane>
      <el-tab-pane v-for="type in ticketTypes" :key="type" :label="type" :name="type"></el-tab-pane>
    </el-tabs>
    <div class="ticket-category">
      <el-row :gutter="20" class="ticket-list">
        <el-col :span="24" v-for="ticket in displayedTickets" :key="ticket.ticketId" class="ticket-card">
          <div class="card-container">
            <div class="info-container">
              <h3 class="ticket-title">{{ ticket.name }}</h3>
              <p class="intro"><strong>类型:</strong> {{ ticket.type }}</p>
              <p class="intro"><strong>描述:</strong> {{ ticket.description || '无描述' }}</p>
              <p class="intro"><strong>价格:</strong> ¥{{ ticket.price.toFixed(2) }}</p>
              <p class="intro"><strong>有效期:</strong> {{ formatDate(ticket.validStart) }} 至 {{ formatDate(ticket.validEnd) }}</p>
              <p class="intro"><strong>剩余数量:</strong> {{ ticket.number }}</p>
              <el-button type="primary" @click="selectTicket(ticket)" class="order-button">下单</el-button>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <!-- 下单弹窗 -->
    <el-dialog title="填写订单信息" :visible.sync="showOrderDialog" width="500px" class="order-dialog">
      <el-form :model="orderForm" :rules="rules" ref="orderForm" label-width="100px">
        <el-form-item label="购买数量" prop="quantity">
          <el-input-number v-model="orderForm.quantity" :min="1" :max="maxQuantity"></el-input-number>
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="orderForm.name"></el-input>
        </el-form-item>
        <el-form-item label="身份证号码" prop="idCard">
          <el-input v-model="orderForm.idCard"></el-input>
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="orderForm.phone"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="showOrderDialog = false">取消</el-button>
        <el-button type="primary" @click="submitOrder">确认下单</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import axios from '../api/api';

export default {
  name: 'TicketList',
  data() {
    return {
      tickets: [],
      ticketTypes: [],
      activeType: 'all',
      displayedTickets: [],
      searchQuery: '',
      selectedTicket: null,
      showOrderDialog: false,
      orderForm: {
        quantity: 1,
        name: '',
        idCard: '',
        phone: '',
      },
      rules: {
        quantity: [{ required: true, message: '请选择购买数量', trigger: 'change' }],
        name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
        idCard: [
          { required: true, message: '请输入身份证号码', trigger: 'blur' },
          { pattern: /^[1-9]\d{5}(19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\d|3[01])\d{3}(\d|X)$/i, message: '请输入正确的身份证号码', trigger: 'blur' },
        ],
        phone: [
          { required: true, message: '请输入手机号', trigger: 'blur' },
          { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' },
        ],
      },
    };
  },
  computed: {
    maxQuantity() {
      return this.selectedTicket ? parseInt(this.selectedTicket.number) : 1;
    },
  },
  mounted() {
    this.fetchTickets();
  },
  methods: {
    fetchTickets() {
      axios
        .get('/api/tickets')
        .then((response) => {
          this.tickets = response.data;
          this.updateTicketTypes();
          this.updateDisplayedTickets();
        })
        .catch((error) => {
          console.error('获取门票信息失败:', error);
          this.$message.error('获取门票信息失败');
        });
    },

    updateTicketTypes() {
      this.ticketTypes = [...new Set(this.tickets.map((ticket) => ticket.type))];
    },

    updateDisplayedTickets() {
      let filteredTickets = [...this.tickets];
      if (this.activeType !== 'all') {
        filteredTickets = filteredTickets.filter((ticket) => ticket.type === this.activeType);
      }
      if (this.searchQuery.trim()) {
        const query = this.searchQuery.trim().toLowerCase();
        filteredTickets = filteredTickets.filter((ticket) =>
          ticket.name.toLowerCase().includes(query)
        );
      }
      this.displayedTickets = filteredTickets;
    },

    handleTabClick() {
      this.updateDisplayedTickets();
    },

    searchTickets() {
      this.updateDisplayedTickets();
    },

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

    selectTicket(ticket) {
      this.selectedTicket = ticket;
      this.orderForm.quantity = 1;
      this.orderForm.name = '';
      this.orderForm.idCard = '';
      this.orderForm.phone = '';
      this.showOrderDialog = true;
    },

    submitOrder() {
      this.$refs['orderForm'].validate((valid) => {
        if (valid) {
          const accountId = localStorage.getItem('accountId');
          if (!accountId) {
            this.$message.error('用户未登录，请重新登录');
            this.$router.push('/login');
            return;
          }
          const clientInfo = `姓名：${this.orderForm.name}，电话：${this.orderForm.phone}，身份证号码：${this.orderForm.idCard}`;
          const order = {
            uId: Number(accountId),
            ticketId: this.selectedTicket.ticketId,
            ticketCode: 'TICKET_' + Date.now(),
            quantity: this.orderForm.quantity,
            totalPrice: this.selectedTicket.price * this.orderForm.quantity,
            client: clientInfo,
            createBy: localStorage.getItem('accountName') || 'system',
          };
          console.log('发送的订单数据:', JSON.stringify(order));

          axios
            .post('/api/ticket-orders', order)
            .then((response) => {
              console.log('订单创建响应:', response.data);
              const newNumber = parseInt(this.selectedTicket.number) - this.orderForm.quantity;
              axios
                .put(`/api/tickets/${this.selectedTicket.ticketId}/quantity?number=${newNumber}`)
                .then(() => {
                  this.$message.success('下单成功');
                  this.showOrderDialog = false;
                  this.fetchTickets();
                })
                .catch((error) => {
                  console.error('更新门票数量失败:', error);
                  this.$message.error('更新门票数量失败');
                });
            })
            .catch((error) => {
              console.error('下单失败:', error.response ? error.response.data : error);
              this.$message.error('下单失败');
            });
        }
      });
    },
  },
};
</script>

<style scoped>
.ticket-home {
  max-width: 1600px;
  margin: 0 auto;
  padding: 40px 20px;
  background: linear-gradient(135deg, #f0f7ff 0%, #e6f0ff 100%);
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
  transition: background 0.3s, transform 0.3s;
}

.el-button--primary:hover {
  background: #40c4ff;
  transform: translateY(-2px);
}

.ticket-tabs {
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  margin-bottom: 30px;
}

.ticket-tabs >>> .el-tabs__item {
  font-size: 1.1rem;
  padding: 10px 20px;
  color: #666;
  transition: color 0.3s;
}

.ticket-tabs >>> .el-tabs__item:hover {
  color: #409eff;
}

.ticket-tabs >>> .el-tabs__item.is-active {
  color: #409eff;
  font-weight: 600;
}

.ticket-tabs >>> .el-tabs__active-bar {
  background: #409eff;
}

.ticket-list {
  padding: 0 20px;
}

.ticket-card {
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
  padding: 20px;
}

.card-container:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
  border-image: linear-gradient(90deg, #409eff, #1890ff) 1;
}

.info-container {
  flex: 1;
  text-align: left;
}

.ticket-title {
  font-size: 1.8rem;
  font-weight: 600;
  background: linear-gradient(90deg, #409eff, #1890ff);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
  -webkit-text-fill-color: transparent;
  margin: 0 0 15px 0;
}

.intro {
  font-size: 1rem;
  color: #666;
  line-height: 1.6;
  margin: 0 0 10px;
}

.intro strong {
  color: #333;
}

.order-button {
  border-radius: 8px;
  padding: 8px 20px;
  margin-top: 10px;
}

.order-dialog >>> .el-dialog {
  border-radius: 15px;
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.order-dialog >>> .el-dialog__header {
  background: linear-gradient(90deg, #409eff, #1890ff);
  border-radius: 15px 15px 0 0;
  padding: 15px;
}

.order-dialog >>> .el-dialog__title {
  color: #fff;
  font-weight: 600;
}

.order-dialog >>> .el-form-item__label {
  color: #333;
  font-weight: 500;
}

.order-dialog >>> .el-input__inner {
  border-radius: 8px;
  border: 1px solid #dcdfe6;
  transition: border-color 0.3s, box-shadow 0.3s;
}

.order-dialog >>> .el-input__inner:focus {
  border-color: #409eff;
  box-shadow: 0 0 6px rgba(64, 158, 255, 0.3);
}

.order-dialog >>> .el-input-number {
  width: 100%;
}

.dialog-footer .el-button {
  border-radius: 8px;
  padding: 8px 20px;
}

.dialog-footer .el-button--primary:hover {
  background: #40c4ff;
}

/* Responsive Design */
@media (max-width: 900px) {
  .ticket-title {
    font-size: 1.5rem;
  }

  .intro {
    font-size: 0.9rem;
  }

  .card-container {
    padding: 15px;
  }

  .order-button {
    padding: 6px 15px;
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

  .ticket-tabs >>> .el-tabs__item {
    font-size: 1rem;
    padding: 8px 15px;
  }
}
</style>