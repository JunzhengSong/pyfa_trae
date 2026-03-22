<template>
  <div class="dashboard">
    <div class="dashboard-header">
      <h1>系统概览</h1>
    </div>
    <div class="dashboard-content">
      <!-- 统计卡片 -->
      <div class="stats-cards">
        <div class="stat-card">
          <div class="stat-icon stat-icon-blue">
            <i class="fas fa-book"></i>
          </div>
          <div class="stat-info">
            <h3>课程总数</h3>
            <p>{{ stats.courses }}</p>
          </div>
        </div>
        <div class="stat-card">
          <div class="stat-icon stat-icon-green">
            <i class="fas fa-user-graduate"></i>
          </div>
          <div class="stat-info">
            <h3>学生总数</h3>
            <p>{{ stats.students }}</p>
          </div>
        </div>
        <div class="stat-card">
          <div class="stat-icon stat-icon-yellow">
            <i class="fas fa-chalkboard-teacher"></i>
          </div>
          <div class="stat-info">
            <h3>导师总数</h3>
            <p>{{ stats.supervisors }}</p>
          </div>
        </div>
        <div class="stat-card">
          <div class="stat-icon stat-icon-red">
            <i class="fas fa-clipboard-list"></i>
          </div>
          <div class="stat-info">
            <h3>培养方案总数</h3>
            <p>{{ stats.programs }}</p>
          </div>
        </div>
      </div>

      <!-- 最近活动 -->
      <div class="recent-activities">
        <div class="card-header">
          <h2>最近活动</h2>
        </div>
        <div class="card-body">
          <ul class="activity-list">
            <li v-for="activity in activities" :key="activity.id" class="activity-item">
              <div class="activity-icon">
                <i :class="activity.icon"></i>
              </div>
              <div class="activity-content">
                <p class="activity-text">{{ activity.text }}</p>
                <p class="activity-time">{{ activity.time }}</p>
              </div>
            </li>
          </ul>
        </div>
      </div>

      <!-- 系统状态 -->
      <div class="system-status">
        <div class="card-header">
          <h2>系统状态</h2>
        </div>
        <div class="card-body">
          <div class="status-item">
            <span class="status-label">后端服务</span>
            <span class="status-value status-online">在线</span>
          </div>
          <div class="status-item">
            <span class="status-label">数据库</span>
            <span class="status-value status-online">在线</span>
          </div>
          <div class="status-item">
            <span class="status-label">Nacos服务</span>
            <span class="status-value status-online">在线</span>
          </div>
          <div class="status-item">
            <span class="status-label">MongoDB</span>
            <span class="status-value status-online">在线</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const stats = ref({
  courses: 128,
  students: 56,
  supervisors: 24,
  programs: 72
})

const activities = ref([
  {
    id: 1,
    icon: 'fas fa-book text-blue',
    text: '新增课程：数据结构与算法',
    time: '2026-03-22 14:30'
  },
  {
    id: 2,
    icon: 'fas fa-user-graduate text-green',
    text: '新增学生：张三',
    time: '2026-03-22 13:15'
  },
  {
    id: 3,
    icon: 'fas fa-clipboard-list text-red',
    text: '生成培养方案：2026级计算机科学与技术',
    time: '2026-03-22 11:45'
  },
  {
    id: 4,
    icon: 'fas fa-chalkboard-teacher text-yellow',
    text: '新增导师：李四',
    time: '2026-03-22 10:20'
  }
])

// 组件挂载时获取数据
onMounted(() => {
  // 这里可以从API获取真实数据
  console.log('Dashboard mounted')
})
</script>

<style scoped lang="scss">
.dashboard {
  width: 100%;

  .dashboard-header {
    margin-bottom: 24px;

    h1 {
      font-size: 20px;
      font-weight: 600;
      color: #333;
      margin: 0;
    }
  }

  .dashboard-content {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 24px;

    // 统计卡片
    .stats-cards {
      grid-column: 1 / -1;
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
      gap: 16px;

      .stat-card {
        display: flex;
        align-items: center;
        padding: 20px;
        background-color: white;
        border-radius: 8px;
        box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);

        .stat-icon {
          width: 48px;
          height: 48px;
          border-radius: 8px;
          display: flex;
          justify-content: center;
          align-items: center;
          margin-right: 16px;
          font-size: 24px;
          color: white;

          &.stat-icon-blue {
            background-color: #1890FF;
          }

          &.stat-icon-green {
            background-color: #52C41A;
          }

          &.stat-icon-yellow {
            background-color: #FAAD14;
          }

          &.stat-icon-red {
            background-color: #F5222D;
          }
        }

        .stat-info {
          flex: 1;

          h3 {
            font-size: 14px;
            font-weight: 500;
            color: #666;
            margin: 0 0 4px;
          }

          p {
            font-size: 24px;
            font-weight: 600;
            color: #333;
            margin: 0;
          }
        }
      }
    }

    // 最近活动
    .recent-activities {
      grid-column: 1 / -1;
      background-color: white;
      border-radius: 8px;
      box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
      overflow: hidden;

      .card-header {
        padding: 16px 20px;
        border-bottom: 1px solid #f0f0f0;

        h2 {
          font-size: 16px;
          font-weight: 600;
          color: #333;
          margin: 0;
        }
      }

      .card-body {
        padding: 20px;

        .activity-list {
          list-style: none;
          margin: 0;
          padding: 0;

          .activity-item {
            display: flex;
            align-items: flex-start;
            padding: 12px 0;
            border-bottom: 1px solid #f0f0f0;

            &:last-child {
              border-bottom: none;
            }

            .activity-icon {
              width: 32px;
              height: 32px;
              border-radius: 50%;
              background-color: #f5f5f5;
              display: flex;
              justify-content: center;
              align-items: center;
              margin-right: 12px;
              font-size: 16px;

              i {
                &.text-blue {
                  color: #1890FF;
                }

                &.text-green {
                  color: #52C41A;
                }

                &.text-yellow {
                  color: #FAAD14;
                }

                &.text-red {
                  color: #F5222D;
                }
              }
            }

            .activity-content {
              flex: 1;

              .activity-text {
                font-size: 14px;
                color: #333;
                margin: 0 0 4px;
              }

              .activity-time {
                font-size: 12px;
                color: #999;
                margin: 0;
              }
            }
          }
        }
      }
    }

    // 系统状态
    .system-status {
      background-color: white;
      border-radius: 8px;
      box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
      overflow: hidden;

      .card-header {
        padding: 16px 20px;
        border-bottom: 1px solid #f0f0f0;

        h2 {
          font-size: 16px;
          font-weight: 600;
          color: #333;
          margin: 0;
        }
      }

      .card-body {
        padding: 20px;

        .status-item {
          display: flex;
          justify-content: space-between;
          align-items: center;
          padding: 8px 0;
          border-bottom: 1px solid #f0f0f0;

          &:last-child {
            border-bottom: none;
          }

          .status-label {
            font-size: 14px;
            color: #666;
          }

          .status-value {
            font-size: 14px;
            font-weight: 500;

            &.status-online {
              color: #52C41A;
            }

            &.status-offline {
              color: #F5222D;
            }
          }
        }
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .dashboard {
    .dashboard-content {
      .stats-cards {
        grid-template-columns: repeat(2, 1fr);
      }
    }
  }
}

@media (max-width: 480px) {
  .dashboard {
    .dashboard-content {
      .stats-cards {
        grid-template-columns: 1fr;
      }
    }
  }
}
</style>