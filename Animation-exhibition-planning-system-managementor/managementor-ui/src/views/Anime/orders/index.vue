```vue
<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="ID" prop="orderId">
        <el-input
          v-model="queryParams.orderId"
          placeholder="请输入ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户ID" prop="uId">
        <el-input
          v-model="queryParams.uId"
          placeholder="请输入用户ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="门票名称" prop="ticketId">
        <el-select v-model="queryParams.ticketId" placeholder="请选择门票" clearable filterable>
          <el-option
            v-for="ticket in ticketList"
            :key="ticket.ticketId"
            :label="ticket.name"
            :value="String(ticket.ticketId)"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="门票唯一码" prop="ticketCode">
        <el-input
          v-model="queryParams.ticketCode"
          placeholder="请输入门票唯一码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户信息" prop="client">
        <el-input
          v-model="queryParams.client"
          placeholder="请输入用户信息"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.sys_job_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['Anime:orders:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['Anime:orders:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['Anime:orders:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['Anime:orders:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExportEasyExcel"
          v-hasPermi="['Anime:orders:export']"
        >高性能导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ordersList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="orderId" />
      <el-table-column label="用户ID" align="center" prop="uId" />
      <el-table-column label="门票名称" align="center" prop="ticketId">
        <template slot-scope="scope">
          {{ formatTicketName(scope.row.ticketId) }}
        </template>
      </el-table-column>
      <el-table-column label="门票唯一码" align="center" prop="ticketCode" />
      <el-table-column label="购买数量" align="center" prop="quantity" />
      <el-table-column label="总价" align="center" prop="totalPrice" />
      <el-table-column label="用户信息" align="center" prop="client" />
      <el-table-column label="下单时间" align="center" prop="orderTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_job_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['Anime:orders:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['Anime:orders:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改门票订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户ID" prop="uId">
          <el-input v-model="form.uId" placeholder="请输入用户ID" />
        </el-form-item>
        <el-form-item label="门票名称" prop="ticketId">
          <el-select v-model="form.ticketId" placeholder="请选择门票" clearable filterable>
            <el-option
              v-for="ticket in ticketList"
              :key="ticket.ticketId"
              :label="ticket.name"
              :value="String(ticket.ticketId)"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="门票唯一码" prop="ticketCode">
          <el-input v-model="form.ticketCode" placeholder="请输入门票唯一码" />
        </el-form-item>
        <el-form-item label="购买数量" prop="quantity">
          <el-input v-model="form.quantity" placeholder="请输入购买数量" />
        </el-form-item>
        <el-form-item label="总价" prop="totalPrice">
          <el-input v-model="form.totalPrice" placeholder="请输入总价" />
        </el-form-item>
        <el-form-item label="用户信息" prop="client">
          <el-input v-model="form.client" placeholder="请输入用户信息" />
        </el-form-item>
        <el-form-item label="下单时间" prop="orderTime">
          <el-date-picker clearable
            v-model="form.orderTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择下单时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.sys_job_status"
              :key="dict.value"
              :label="parseInt(dict.value)"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listOrders, getOrders, delOrders, addOrders, updateOrders, exportOrdersEasyExcel } from "@/api/Anime/orders";
import { listTicket } from "@/api/Anime/ticket";

export default {
  name: "Orders",
  dicts: ['sys_job_status'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      ordersList: [],
      ticketList: [],
      ticketMap: {},
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderId: null,
        uId: null,
        ticketId: null,
        ticketCode: null,
        client: null,
        status: null,
      },
      form: {},
      rules: {
        uId: [
          { required: true, message: "用户ID不能为空", trigger: "blur" }
        ],
        ticketId: [
          { required: true, message: "门票名称不能为空", trigger: "change" }
        ],
        ticketCode: [
          { required: true, message: "门票唯一码不能为空", trigger: "blur" }
        ],
        quantity: [
          { required: true, message: "购买数量不能为空", trigger: "blur" }
        ],
        totalPrice: [
          { required: true, message: "总价不能为空", trigger: "blur" }
        ],
        client: [
          { required: true, message: "用户信息不能为空", trigger: "blur" }
        ]
      }
    };
  },
  async created() {
    await this.loadTickets();
    await this.getList();
  },
  methods: {
    async loadTickets() {
      try {
        const params = { pageNum: 1, pageSize: 1000 };
        const response = await listTicket(params);
        let allTickets = response.rows || [];
        console.log('Fetched tickets (page 1):', allTickets); // Debug: Log fetched tickets
        if (response.total > params.pageSize) {
          const totalPages = Math.ceil(response.total / params.pageSize);
          for (let pageNum = 2; pageNum <= totalPages; pageNum++) {
            const additionalParams = { pageNum: pageNum, pageSize: params.pageSize };
            const additionalResponse = await listTicket(additionalParams);
            allTickets.push(...(additionalResponse.rows || []));
          }
        }
        this.ticketList = allTickets;
        this.ticketMap = allTickets.reduce((map, ticket) => {
          const ticketId = String(ticket.ticketId).trim(); // Ensure ticketId is string
          map[ticketId] = {
            name: ticket.name || '未知门票'
          };
          return map;
        }, {});
        console.log('ticketMap:', this.ticketMap); // Debug: Log ticketMap
      } catch (error) {
        console.error('获取门票数据失败:', error);
        this.$modal.msgError('获取门票数据失败，请刷新重试');
      }
    },
    formatTicketName(ticketId) {
      const id = String(ticketId).trim(); // Ensure ticketId is string
      const ticket = this.ticketMap[id];
      if (!ticket) {
        console.warn(`No ticket found for ticketId: ${id}`); // Debug: Log unmatched ticketId
        return `未知门票 (ID: ${id})`;
      }
      return ticket.name;
    },
    async getList() {
      this.loading = true;
      try {
        const response = await listOrders(this.queryParams);
        this.ordersList = response.rows.map(order => {
          const ticketId = String(order.ticketId).trim(); // Ensure ticketId is string
          if (!this.ticketMap[ticketId]) {
            console.warn(`No ticket found for ticketId: ${ticketId}, Order ID: ${order.orderId}`); // Debug: Log unmatched ticketId
          }
          return {
            ...order,
            ticketName: this.ticketMap[ticketId]?.name || '未知门票'
          };
        });
        this.total = response.total;
        this.loading = false;
      } catch (error) {
        console.error('获取门票订单数据失败:', error);
        this.$modal.msgError('获取门票订单数据失败，请刷新重试');
      }
    },
    cancel() {
      this.open = false;
      this.reset();
    },
    reset() {
      this.form = {
        orderId: null,
        uId: null,
        ticketId: null,
        ticketCode: null,
        quantity: null,
        totalPrice: null,
        client: null,
        orderTime: null,
        status: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      };
      this.resetForm("form");
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.orderId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加门票订单";
    },
    handleUpdate(row) {
      this.reset();
      const orderId = row.orderId || this.ids;
      getOrders(orderId).then(response => {
        this.form = {
          ...response.data,
          ticketId: String(response.data.ticketId).trim() // Ensure ticketId is string
        };
        this.open = true;
        this.title = "修改门票订单";
      });
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // Calculate totalPrice if ticket price is available
          const ticket = this.ticketList.find(t => String(t.ticketId) === String(this.form.ticketId));
          if (ticket && ticket.price) {
            this.form.totalPrice = (parseFloat(ticket.price) * parseInt(this.form.quantity)).toFixed(2);
          } else {
            console.warn(`No price found for ticketId: ${this.form.ticketId}`);
          }
          if (this.form.orderId != null) {
            updateOrders(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOrders(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    handleDelete(row) {
      const orderIds = row.orderId || this.ids;
      this.$modal.confirm('是否确认删除门票订单编号为"' + orderIds + '"的数据项？').then(() => {
        return delOrders(orderIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    handleExport() {
      this.download('Anime/orders/export', {
        ...this.queryParams
      }, `orders_${new Date().getTime()}.xlsx`);
    },
    /** EasyExcel高性能导出 */
    handleExportEasyExcel() {
      this.$modal.confirm('是否确认导出门票订单数据？').then(() => {
        this.exportLoading = true;
        return exportOrdersEasyExcel(this.queryParams);
      }).then(response => {
        const blob = new Blob([response], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
        const link = document.createElement('a');
        link.href = window.URL.createObjectURL(blob);
        link.download = `门票订单数据_${new Date().getTime()}.xlsx`;
        link.click();
        window.URL.revokeObjectURL(link.href);
        this.exportLoading = false;
        this.$modal.msgSuccess("导出成功");
      }).catch(() => {
        this.exportLoading = false;
      });
    }
  }
};
</script>
```