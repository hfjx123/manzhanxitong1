<template>
  <div class="app-container dashboard-container">
    <!-- 数据概览卡片 -->
    <el-row :gutter="20" class="panel-group">
      <el-col :xs="12" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-exhibitors">
            <svg-icon icon-class="peoples" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">参展商</div>
            <count-to :start-val="0" :end-val="overview.totalExhibitors || 0" :duration="2600" class="card-panel-num" />
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-tickets">
            <svg-icon icon-class="shopping" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">门票销量</div>
            <count-to :start-val="0" :end-val="overview.totalTickets || 0" :duration="3000" class="card-panel-num" />
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-income">
            <svg-icon icon-class="money" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">总收入</div>
            <count-to :start-val="0" :end-val="overview.totalIncome || 0" :duration="3200" :decimals="2" prefix="￥" class="card-panel-num" />
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-profit">
            <svg-icon icon-class="chart" class-name="card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">净利润</div>
            <count-to :start-val="0" :end-val="overview.netProfit || 0" :duration="3600" :decimals="2" prefix="￥" class="card-panel-num" />
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20">
      <!-- 门票销售趋势 -->
      <el-col :xs="24" :sm="24" :lg="16">
        <el-card class="chart-card">
          <div slot="header" class="card-header">
            <span>门票销售趋势</span>
            <el-radio-group v-model="trendDays" size="mini" @change="loadTicketTrend">
              <el-radio-button :label="7">近7天</el-radio-button>
              <el-radio-button :label="14">近14天</el-radio-button>
              <el-radio-button :label="30">近30天</el-radio-button>
            </el-radio-group>
          </div>
          <div ref="ticketTrendChart" class="chart" style="height: 300px;"></div>
        </el-card>
      </el-col>

      <!-- 收入分布 -->
      <el-col :xs="24" :sm="24" :lg="8">
        <el-card class="chart-card">
          <div slot="header" class="card-header">
            <span>收入分布</span>
          </div>
          <div ref="incomeDistributionChart" class="chart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 月度收入支出趋势 -->
      <el-col :xs="24" :sm="24" :lg="12">
        <el-card class="chart-card">
          <div slot="header" class="card-header">
            <span>月度收入支出趋势</span>
          </div>
          <div ref="monthlyTrendChart" class="chart" style="height: 280px;"></div>
        </el-card>
      </el-col>

      <!-- 展位使用情况 -->
      <el-col :xs="24" :sm="24" :lg="12">
        <el-card class="chart-card">
          <div slot="header" class="card-header">
            <span>展位使用情况</span>
          </div>
          <el-row :gutter="20" class="booth-stats">
            <el-col :span="8">
              <div class="stat-item">
                <div class="stat-value">{{ boothStats.totalBooths || 0 }}</div>
                <div class="stat-label">总展位</div>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="stat-item">
                <div class="stat-value occupied">{{ boothStats.occupiedBooths || 0 }}</div>
                <div class="stat-label">已占用</div>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="stat-item">
                <div class="stat-value available">{{ boothStats.availableBooths || 0 }}</div>
                <div class="stat-label">可用</div>
              </div>
            </el-col>
          </el-row>
          <div ref="boothChart" class="chart" style="height: 180px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 实时数据 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="24">
        <el-card class="chart-card">
          <div slot="header" class="card-header">
            <span>实时数据</span>
            <div class="ws-status">
              <el-tag v-if="wsConnected" size="small" type="success">
                <i class="el-icon-connection"></i> WebSocket实时推送
              </el-tag>
              <el-tag v-else size="small" type="info">离线模式</el-tag>
            </div>
          </div>
          <el-row :gutter="40" class="realtime-stats">
            <el-col :xs="12" :sm="12">
              <div class="realtime-item">
                <div class="realtime-icon tickets">
                  <i class="el-icon-tickets"></i>
                </div>
                <div class="realtime-info">
                  <div class="realtime-value">{{ realtime.todayTickets || 0 }}</div>
                  <div class="realtime-label">今日门票</div>
                </div>
              </div>
            </el-col>
            <el-col :xs="12" :sm="12">
              <div class="realtime-item">
                <div class="realtime-icon income">
                  <i class="el-icon-wallet"></i>
                </div>
                <div class="realtime-info">
                  <div class="realtime-value">￥{{ formatNumber(realtime.todayIncome) }}</div>
                  <div class="realtime-label">今日收入</div>
                </div>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import CountTo from 'vue-count-to'
import { getDashboard, getTicketTrend } from '@/api/Anime/statistics'
import websocketClient from '@/utils/websocket'
import { mapGetters } from 'vuex'

export default {
  name: 'Dashboard',
  components: {
    CountTo
  },
  computed: {
    ...mapGetters(['userId'])
  },
  data() {
    return {
      loading: true,
      trendDays: 7,
      overview: {},
      realtime: {},
      boothStats: {},
      ticketTrendChart: null,
      incomeDistributionChart: null,
      monthlyTrendChart: null,
      boothChart: null,
      wsConnected: false
    }
  },
  mounted() {
    this.loadDashboardData()
    this.initWebSocket()
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    this.disconnectWebSocket()
    window.removeEventListener('resize', this.handleResize)
    this.disposeCharts()
  },
  methods: {
    /** 初始化WebSocket连接 */
    initWebSocket() {
      const userId = this.userId || 'anonymous'
      websocketClient.connect(userId)
      websocketClient.addMessageHandler(this.handleWebSocketMessage)
      this.wsConnected = true
      console.log('Dashboard WebSocket已初始化')
    },
    /** 断开WebSocket连接 */
    disconnectWebSocket() {
      websocketClient.removeMessageHandler(this.handleWebSocketMessage)
      // 不关闭连接，因为其他页面可能也在使用
      this.wsConnected = false
    },
    /** 处理WebSocket消息 */
    handleWebSocketMessage(data) {
      console.log('收到WebSocket消息:', data.type)
      switch (data.type) {
        case 'realtime_statistics':
          // 更新实时数据
          this.realtime = { ...this.realtime, ...data.data }
          break
        case 'overview_update':
          // 更新概览数据
          this.overview = { ...this.overview, ...data.data }
          break
        case 'dashboard_update':
          // 更新完整仪表盘数据
          this.updateDashboard(data.data)
          break
        case 'notification':
          // 显示通知
          this.$notify({
            title: data.title,
            message: data.content,
            type: 'info'
          })
          break
      }
    },
    /** 更新仪表盘数据 */
    updateDashboard(data) {
      if (data.overview) this.overview = data.overview
      if (data.realtime) this.realtime = data.realtime
      if (data.boothStats) this.boothStats = data.boothStats
      if (data.ticketTrend) this.initTicketTrendChart(data.ticketTrend)
      if (data.incomeDistribution) this.initIncomeDistributionChart(data.incomeDistribution)
      if (data.monthlyTrend) this.initMonthlyTrendChart(data.monthlyTrend)
      if (data.boothStats) this.initBoothChart(data.boothStats)
    },
    async loadDashboardData() {
      try {
        const res = await getDashboard()
        if (res.code === 200) {
          const data = res.data
          this.overview = data.overview || {}
          this.realtime = data.realtime || {}
          this.boothStats = data.boothStats || {}

          this.$nextTick(() => {
            this.initTicketTrendChart(data.ticketTrend)
            this.initIncomeDistributionChart(data.incomeDistribution)
            this.initMonthlyTrendChart(data.monthlyTrend)
            this.initBoothChart(data.boothStats)
          })
        }
      } catch (error) {
        console.error('加载仪表盘数据失败', error)
      } finally {
        this.loading = false
      }
    },
    async loadTicketTrend() {
      try {
        const res = await getTicketTrend(this.trendDays)
        if (res.code === 200) {
          this.initTicketTrendChart(res.data)
        }
      } catch (error) {
        console.error('加载门票趋势数据失败', error)
      }
    },
    initTicketTrendChart(data) {
      if (!this.$refs.ticketTrendChart) return
      if (this.ticketTrendChart) {
        this.ticketTrendChart.dispose()
      }
      this.ticketTrendChart = echarts.init(this.$refs.ticketTrendChart)
      const dates = data?.dates || []
      const sales = data?.sales || []
      const amounts = data?.amounts || []

      this.ticketTrendChart.setOption({
        tooltip: {
          trigger: 'axis',
          axisPointer: { type: 'cross' }
        },
        legend: {
          data: ['销售数量', '销售金额']
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: dates
        },
        yAxis: [
          {
            type: 'value',
            name: '数量',
            position: 'left'
          },
          {
            type: 'value',
            name: '金额(元)',
            position: 'right'
          }
        ],
        series: [
          {
            name: '销售数量',
            type: 'line',
            smooth: true,
            data: sales,
            itemStyle: { color: '#409EFF' },
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(64, 158, 255, 0.3)' },
                { offset: 1, color: 'rgba(64, 158, 255, 0.05)' }
              ])
            }
          },
          {
            name: '销售金额',
            type: 'line',
            smooth: true,
            yAxisIndex: 1,
            data: amounts,
            itemStyle: { color: '#67C23A' }
          }
        ]
      })
    },
    initIncomeDistributionChart(data) {
      if (!this.$refs.incomeDistributionChart) return
      if (this.incomeDistributionChart) {
        this.incomeDistributionChart.dispose()
      }
      this.incomeDistributionChart = echarts.init(this.$refs.incomeDistributionChart)
      const categories = data?.categories || []
      const values = data?.values || []

      const pieData = categories.map((name, index) => ({
        name,
        value: values[index] || 0
      }))

      this.incomeDistributionChart.setOption({
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: ￥{c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left',
          data: categories
        },
        series: [
          {
            name: '收入来源',
            type: 'pie',
            radius: ['40%', '70%'],
            avoidLabelOverlap: false,
            label: {
              show: false,
              position: 'center'
            },
            emphasis: {
              label: {
                show: true,
                fontSize: '16',
                fontWeight: 'bold'
              }
            },
            labelLine: {
              show: false
            },
            data: pieData
          }
        ]
      })
    },
    initMonthlyTrendChart(data) {
      if (!this.$refs.monthlyTrendChart) return
      if (this.monthlyTrendChart) {
        this.monthlyTrendChart.dispose()
      }
      this.monthlyTrendChart = echarts.init(this.$refs.monthlyTrendChart)
      const months = data?.months || []
      const income = data?.income || []
      const expense = data?.expense || []

      this.monthlyTrendChart.setOption({
        tooltip: {
          trigger: 'axis',
          axisPointer: { type: 'shadow' }
        },
        legend: {
          data: ['收入', '支出']
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: months
        },
        yAxis: {
          type: 'value',
          axisLabel: {
            formatter: '￥{value}'
          }
        },
        series: [
          {
            name: '收入',
            type: 'bar',
            data: income,
            itemStyle: { color: '#67C23A' }
          },
          {
            name: '支出',
            type: 'bar',
            data: expense,
            itemStyle: { color: '#F56C6C' }
          }
        ]
      })
    },
    initBoothChart(data) {
      if (!this.$refs.boothChart) return
      if (this.boothChart) {
        this.boothChart.dispose()
      }
      this.boothChart = echarts.init(this.$refs.boothChart)
      const occupied = data?.occupiedBooths || 0
      const available = data?.availableBooths || 0

      this.boothChart.setOption({
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} ({d}%)'
        },
        series: [
          {
            type: 'pie',
            radius: ['50%', '70%'],
            center: ['50%', '50%'],
            data: [
              { value: occupied, name: '已占用', itemStyle: { color: '#E6A23C' } },
              { value: available, name: '可用', itemStyle: { color: '#67C23A' } }
            ],
            label: {
              show: true,
              formatter: '{b}\n{d}%'
            }
          }
        ]
      })
    },
    handleResize() {
      if (this.ticketTrendChart) this.ticketTrendChart.resize()
      if (this.incomeDistributionChart) this.incomeDistributionChart.resize()
      if (this.monthlyTrendChart) this.monthlyTrendChart.resize()
      if (this.boothChart) this.boothChart.resize()
    },
    disposeCharts() {
      if (this.ticketTrendChart) this.ticketTrendChart.dispose()
      if (this.incomeDistributionChart) this.incomeDistributionChart.dispose()
      if (this.monthlyTrendChart) this.monthlyTrendChart.dispose()
      if (this.boothChart) this.boothChart.dispose()
    },
    formatNumber(num) {
      if (!num) return '0.00'
      return Number(num).toFixed(2).replace(/\B(?=(\d{3})+(?!\d))/g, ',')
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard-container {
  padding: 20px;
  background-color: #f0f2f5;
  min-height: calc(100vh - 84px);
}

.panel-group {
  margin-bottom: 20px;

  .card-panel-col {
    margin-bottom: 20px;
  }

  .card-panel {
    height: 108px;
    font-size: 12px;
    position: relative;
    overflow: hidden;
    color: #666;
    background: #fff;
    box-shadow: 4px 4px 40px rgba(0, 0, 0, 0.05);
    border-radius: 8px;
    display: flex;
    align-items: center;
    padding: 0 20px;

    .card-panel-icon-wrapper {
      padding: 16px;
      border-radius: 6px;
      transition: all 0.38s ease-out;
    }

    .card-panel-icon {
      font-size: 48px;
    }

    .icon-exhibitors {
      color: #40c9c6;
      background: rgba(64, 201, 198, 0.1);
    }

    .icon-tickets {
      color: #36a3f7;
      background: rgba(54, 163, 247, 0.1);
    }

    .icon-income {
      color: #67C23A;
      background: rgba(103, 194, 58, 0.1);
    }

    .icon-profit {
      color: #f4516c;
      background: rgba(244, 81, 108, 0.1);
    }

    .card-panel-description {
      margin-left: 20px;

      .card-panel-text {
        line-height: 18px;
        color: rgba(0, 0, 0, 0.45);
        font-size: 14px;
        margin-bottom: 8px;
      }

      .card-panel-num {
        font-size: 24px;
        font-weight: bold;
        color: #333;
      }
    }
  }
}

.chart-card {
  border-radius: 8px;

  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;

    span {
      font-weight: 600;
      font-size: 16px;
    }
  }

  .chart {
    width: 100%;
  }
}

.booth-stats {
  padding: 20px 0;
  text-align: center;

  .stat-item {
    .stat-value {
      font-size: 28px;
      font-weight: bold;
      color: #409EFF;

      &.occupied {
        color: #E6A23C;
      }

      &.available {
        color: #67C23A;
      }
    }

    .stat-label {
      font-size: 14px;
      color: #909399;
      margin-top: 8px;
    }
  }
}

.realtime-stats {
  padding: 10px 0;

  .realtime-item {
    display: flex;
    align-items: center;
    padding: 15px;
    background: #f9fafc;
    border-radius: 8px;
    margin-bottom: 10px;

    .realtime-icon {
      width: 50px;
      height: 50px;
      border-radius: 50%;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 24px;

      &.tickets {
        background: rgba(103, 194, 58, 0.1);
        color: #67C23A;
      }

      &.income {
        background: rgba(230, 162, 60, 0.1);
        color: #E6A23C;
      }
    }

    .realtime-info {
      margin-left: 15px;

      .realtime-value {
        font-size: 22px;
        font-weight: bold;
        color: #333;
      }

      .realtime-label {
        font-size: 13px;
        color: #909399;
        margin-top: 4px;
      }
    }
  }
}

@media (max-width: 768px) {
  .card-panel-description {
    .card-panel-num {
      font-size: 18px !important;
    }
  }

  .realtime-item {
    flex-direction: column;
    text-align: center;

    .realtime-info {
      margin-left: 0 !important;
      margin-top: 10px;
    }
  }
}
</style>
