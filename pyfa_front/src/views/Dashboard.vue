<template>
  <div class="dashboard">
    <div class="dashboard-header">
      <h1>系统概览</h1>
    </div>
    <div class="dashboard-content">
      <!-- 统计卡片 -->
      <div class="stats-cards">
        <el-card shadow="hover" class="stat-card">
          <el-statistic :value="stats.courses" :precision="0">
            <template #prefix>
              <el-icon class="stat-icon stat-icon-blue"><i class="el-icon-document"></i></el-icon>
            </template>
            <template #label>
              课程总数
            </template>
          </el-statistic>
        </el-card>
        <el-card shadow="hover" class="stat-card">
          <el-statistic :value="stats.students" :precision="0">
            <template #prefix>
              <el-icon class="stat-icon stat-icon-green"><i class="el-icon-user"></i></el-icon>
            </template>
            <template #label>
              学生总数
            </template>
          </el-statistic>
        </el-card>
        <el-card shadow="hover" class="stat-card">
          <el-statistic :value="stats.supervisors" :precision="0">
            <template #prefix>
              <el-icon class="stat-icon stat-icon-yellow"><i class="el-icon-teacher"></i></el-icon>
            </template>
            <template #label>
              导师总数
            </template>
          </el-statistic>
        </el-card>
        <el-card shadow="hover" class="stat-card">
          <el-statistic :value="stats.programs" :precision="0">
            <template #prefix>
              <el-icon class="stat-icon stat-icon-red"><i class="el-icon-notebook-2"></i></el-icon>
            </template>
            <template #label>
              培养方案总数
            </template>
          </el-statistic>
        </el-card>
      </div>

      <!-- 最近活动 -->
      <el-card shadow="hover" class="recent-activities">
        <template #header>
          <div class="card-header">
            <h2>最近活动</h2>
          </div>
        </template>
        <el-timeline>
          <el-timeline-item 
            v-for="activity in activities" 
            :key="activity.id"
            :icon="activity.icon"
            :timestamp="activity.time"
          >
            {{ activity.text }}
          </el-timeline-item>
        </el-timeline>
      </el-card>

      <!-- 系统状态 -->
      <el-card shadow="hover" class="system-status">
        <template #header>
          <div class="card-header">
            <h2>系统状态</h2>
          </div>
        </template>
        <el-descriptions :column="1" border>
          <el-descriptions-item label="后端服务">
            <el-tag type="success">在线</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="数据库">
            <el-tag type="success">在线</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="Nacos服务">
            <el-tag type="success">在线</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="MongoDB">
            <el-tag type="success">在线</el-tag>
          </el-descriptions-item>
        </el-descriptions>
      </el-card>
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
    icon: 'el-icon-document',
    text: '新增课程：数据结构与算法',
    time: '2026-03-22 14:30'
  },
  {
    id: 2,
    icon: 'el-icon-user',
    text: '新增学生：张三',
    time: '2026-03-22 13:15'
  },
  {
    id: 3,
    icon: 'el-icon-notebook-2',
    text: '生成培养方案：2026级计算机科学与技术',
    time: '2026-03-22 11:45'
  },
  {
    id: 4,
    icon: 'el-icon-teacher',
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
        .stat-icon {
          font-size: 24px;
          margin-right: 16px;

          &.stat-icon-blue {
            color: #1890FF;
          }

          &.stat-icon-green {
            color: #52C41A;
          }

          &.stat-icon-yellow {
            color: #FAAD14;
          }

          &.stat-icon-red {
            color: #F5222D;
          }
        }
      }
    }

    // 最近活动
    .recent-activities {
      grid-column: 1 / -1;

      .card-header {
        display: flex;
        justify-content: space-between;
        align-items: center;

        h2 {
          font-size: 16px;
          font-weight: 600;
          color: #333;
          margin: 0;
        }
      }
    }

    // 系统状态
    .system-status {
      .card-header {
        display: flex;
        justify-content: space-between;
        align-items: center;

        h2 {
          font-size: 16px;
          font-weight: 600;
          color: #333;
          margin: 0;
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