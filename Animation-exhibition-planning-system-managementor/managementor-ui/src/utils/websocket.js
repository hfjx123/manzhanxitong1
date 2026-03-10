/**
 * WebSocket工具类
 * 用于管理WebSocket连接和消息处理
 */
class WebSocketClient {
  constructor() {
    this.ws = null
    this.url = ''
    this.reconnectAttempts = 0
    this.maxReconnectAttempts = 5
    this.reconnectInterval = 3000
    this.heartbeatInterval = 30000
    this.heartbeatTimer = null
    this.reconnectTimer = null
    this.messageHandlers = []
    this.isManualClose = false
  }

  /**
   * 连接WebSocket
   * @param {String} userId - 用户ID
   * @param {String} token - 认证token(可选)
   */
  connect(userId, token = '') {
    if (this.ws && this.ws.readyState === WebSocket.OPEN) {
      console.log('WebSocket已连接')
      return
    }

    // 构建WebSocket URL
    // 优先使用专用的WebSocket URL配置，否则根据当前页面地址构建
    let wsBaseUrl = process.env.VUE_APP_WS_URL
    if (!wsBaseUrl) {
      const protocol = window.location.protocol === 'https:' ? 'wss:' : 'ws:'
      wsBaseUrl = `${protocol}//${window.location.host}`
    }
    this.url = `${wsBaseUrl}/websocket?userId=${userId}`
    if (token) {
      this.url += `&token=${token}`
    }

    try {
      this.ws = new WebSocket(this.url)
      this.ws.onopen = this.onOpen.bind(this)
      this.ws.onmessage = this.onMessage.bind(this)
      this.ws.onerror = this.onError.bind(this)
      this.ws.onclose = this.onClose.bind(this)
    } catch (error) {
      console.error('WebSocket连接失败:', error)
      this.reconnect()
    }
  }

  /**
   * 连接成功
   */
  onOpen() {
    console.log('WebSocket连接成功')
    this.reconnectAttempts = 0
    this.startHeartbeat()
  }

  /**
   * 接收消息
   */
  onMessage(event) {
    try {
      const data = JSON.parse(event.data)
      console.log('收到WebSocket消息:', data)

      // 触发所有消息处理器
      this.messageHandlers.forEach(handler => {
        try {
          handler(data)
        } catch (error) {
          console.error('消息处理器执行失败:', error)
        }
      })
    } catch (error) {
      console.error('解析WebSocket消息失败:', error)
    }
  }

  /**
   * 连接错误
   */
  onError(error) {
    console.error('WebSocket错误:', error)
  }

  /**
   * 连接关闭
   */
  onClose() {
    console.log('WebSocket连接关闭')
    this.stopHeartbeat()

    if (!this.isManualClose) {
      this.reconnect()
    }
  }

  /**
   * 重连
   */
  reconnect() {
    if (this.reconnectAttempts >= this.maxReconnectAttempts) {
      console.error('WebSocket重连次数已达上限')
      return
    }

    this.reconnectAttempts++
    console.log(`WebSocket重连中... (${this.reconnectAttempts}/${this.maxReconnectAttempts})`)

    this.reconnectTimer = setTimeout(() => {
      const match = this.url.match(/userId=([^&]+)/)
      const userId = match ? match[1] : ''
      const tokenMatch = this.url.match(/token=([^&]+)/)
      const token = tokenMatch ? tokenMatch[1] : ''
      this.connect(userId, token)
    }, this.reconnectInterval)
  }

  /**
   * 发送消息
   * @param {Object|String} message - 要发送的消息
   */
  send(message) {
    if (this.ws && this.ws.readyState === WebSocket.OPEN) {
      const data = typeof message === 'string' ? message : JSON.stringify(message)
      this.ws.send(data)
    } else {
      console.warn('WebSocket未连接，无法发送消息')
    }
  }

  /**
   * 添加消息处理器
   * @param {Function} handler - 消息处理函数
   */
  addMessageHandler(handler) {
    if (typeof handler === 'function') {
      this.messageHandlers.push(handler)
    }
  }

  /**
   * 移除消息处理器
   * @param {Function} handler - 要移除的处理函数
   */
  removeMessageHandler(handler) {
    const index = this.messageHandlers.indexOf(handler)
    if (index > -1) {
      this.messageHandlers.splice(index, 1)
    }
  }

  /**
   * 开始心跳
   */
  startHeartbeat() {
    this.stopHeartbeat()
    this.heartbeatTimer = setInterval(() => {
      this.send({ type: 'heartbeat', timestamp: Date.now() })
    }, this.heartbeatInterval)
  }

  /**
   * 停止心跳
   */
  stopHeartbeat() {
    if (this.heartbeatTimer) {
      clearInterval(this.heartbeatTimer)
      this.heartbeatTimer = null
    }
  }

  /**
   * 关闭连接
   */
  close() {
    this.isManualClose = true
    this.stopHeartbeat()

    if (this.reconnectTimer) {
      clearTimeout(this.reconnectTimer)
      this.reconnectTimer = null
    }

    if (this.ws) {
      this.ws.close()
      this.ws = null
    }

    this.messageHandlers = []
  }

  /**
   * 获取连接状态
   */
  getReadyState() {
    return this.ws ? this.ws.readyState : WebSocket.CLOSED
  }

  /**
   * 是否已连接
   */
  isConnected() {
    return this.ws && this.ws.readyState === WebSocket.OPEN
  }
}

// 创建单例
const websocketClient = new WebSocketClient()

export default websocketClient
