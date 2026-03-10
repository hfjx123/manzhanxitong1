import request from '@/utils/request'

// 获取任务详情
export function getAsyncTask(taskId) {
  return request({
    url: '/system/asyncTask/' + taskId,
    method: 'get'
  })
}

// 获取任务进度
export function getTaskProgress(taskId) {
  return request({
    url: '/system/asyncTask/progress/' + taskId,
    method: 'get'
  })
}

// 获取当前用户的任务列表
export function getMyTasks() {
  return request({
    url: '/system/asyncTask/myTasks',
    method: 'get'
  })
}

// 获取所有任务列表
export function getAllTasks() {
  return request({
    url: '/system/asyncTask/list',
    method: 'get'
  })
}

// 按状态获取任务列表
export function getTasksByStatus(status) {
  return request({
    url: '/system/asyncTask/listByStatus/' + status,
    method: 'get'
  })
}

// 取消任务
export function cancelTask(taskId) {
  return request({
    url: '/system/asyncTask/cancel/' + taskId,
    method: 'post'
  })
}

// 删除任务
export function removeTask(taskId) {
  return request({
    url: '/system/asyncTask/' + taskId,
    method: 'delete'
  })
}

// 清理过期任务
export function cleanTasks() {
  return request({
    url: '/system/asyncTask/clean',
    method: 'post'
  })
}

// 获取任务统计
export function getTaskStatistics() {
  return request({
    url: '/system/asyncTask/statistics',
    method: 'get'
  })
}

/**
 * 轮询任务进度
 * @param {string} taskId 任务ID
 * @param {function} callback 进度回调函数，参数为任务对象
 * @param {number} interval 轮询间隔（毫秒），默认1000
 * @returns {function} 停止轮询的函数
 */
export function pollTaskProgress(taskId, callback, interval = 1000) {
  let timer = null
  let stopped = false

  const poll = async () => {
    if (stopped) return

    try {
      const response = await getTaskProgress(taskId)
      if (response.code === 200) {
        callback(response)
        // 如果任务已完成或失败，停止轮询
        if (response.status !== 'RUNNING') {
          stopped = true
          return
        }
      }
    } catch (error) {
      console.error('获取任务进度失败:', error)
    }

    if (!stopped) {
      timer = setTimeout(poll, interval)
    }
  }

  poll()

  // 返回停止函数
  return () => {
    stopped = true
    if (timer) {
      clearTimeout(timer)
    }
  }
}
