<template>
  <div class="course-select">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>选择课程</h2>
        </div>
      </template>
      <div class="card-body">
        <!-- 课程列表 -->
        <div class="course-list">
          <el-table :data="courses" style="width: 100%" border>
            <el-table-column type="selection" width="55" />
            <el-table-column prop="courseCode" label="课程代码" width="120" />
            <el-table-column prop="courseName" label="课程名称" />
            <el-table-column prop="department" label="开课部门" width="150" />
            <el-table-column prop="courseType" label="课程类型" width="100" />
            <el-table-column prop="credit" label="学分" width="80" />
            <el-table-column prop="hours" label="课时" width="80" />
          </el-table>

          <!-- 分页 -->
          <div class="pagination">
            <el-pagination
              v-model:current-page="currentPage"
              v-model:page-size="pageSize"
              :page-sizes="[10, 20, 50, 100]"
              layout="total, sizes, prev, pager, next, jumper"
              :total="total"
              @size-change="handleSizeChange"
              @current-change="handleCurrentChange"
            />
          </div>
        </div>

        <!-- 学分统计 -->
        <div class="credit-summary">
          <el-descriptions :column="3" border>
            <el-descriptions-item label="已选课程数">{{ selectedCourses.length }}</el-descriptions-item>
            <el-descriptions-item label="已选学分">{{ totalCredit }}</el-descriptions-item>
            <el-descriptions-item label="已选课时">{{ totalHours }}</el-descriptions-item>
          </el-descriptions>
        </div>

        <!-- 操作按钮 -->
        <div class="action-buttons">
          <el-button type="primary" @click="confirmSelection">
            确认选择
          </el-button>
          <el-button @click="clearSelection">
            清空选择
          </el-button>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'

const courses = ref([
  {
    id: 1,
    courseCode: 'CS101',
    courseName: '数据结构与算法',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64,
    selected: false
  },
  {
    id: 2,
    courseCode: 'CS102',
    courseName: '操作系统',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64,
    selected: false
  },
  {
    id: 3,
    courseCode: 'CS103',
    courseName: '计算机网络',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64,
    selected: false
  },
  {
    id: 4,
    courseCode: 'CS201',
    courseName: '数据库系统',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64,
    selected: false
  },
  {
    id: 5,
    courseCode: 'CS202',
    courseName: '软件工程',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64,
    selected: false
  }
])

const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(5)
const multipleSelection = ref([])

// 计算已选课程
const selectedCourses = computed(() => {
  return multipleSelection.value
})

// 计算总学分
const totalCredit = computed(() => {
  return selectedCourses.value.reduce((total, course) => total + course.credit, 0)
})

// 计算总课时
const totalHours = computed(() => {
  return selectedCourses.value.reduce((total, course) => total + course.hours, 0)
})

// 处理选择变化
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}

// 确认选择
const confirmSelection = () => {
  console.log('确认选择的课程:', selectedCourses.value)
  ElMessage.success('课程选择成功')
}

// 清空选择
const clearSelection = () => {
  multipleSelection.value = []
  // 这里需要调用Table的clearSelection方法
}

// 分页处理
const handleSizeChange = (size) => {
  pageSize.value = size
  console.log('每页条数:', size)
  // 这里可以调用API获取数据
}

const handleCurrentChange = (current) => {
  currentPage.value = current
  console.log('当前页码:', current)
  // 这里可以调用API获取数据
}
</script>

<style scoped lang="scss">
.course-select {
  width: 100%;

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

  .card-body {
    padding: 20px 0;

    // 课程列表
    .course-list {
      margin-bottom: 24px;
      padding: 0 20px;

      // 分页
      .pagination {
        margin-top: 20px;
        display: flex;
        justify-content: flex-end;
      }
    }

    // 学分统计
    .credit-summary {
      margin-bottom: 24px;
      padding: 0 20px;
    }

    // 操作按钮
    .action-buttons {
      padding: 0 20px;
      display: flex;
      justify-content: flex-end;

      button {
        margin-left: 8px;

        &:first-child {
          margin-left: 0;
        }
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .course-select {
    .card-body {
      .credit-summary {
        :deep(.el-descriptions) {
          :deep(.el-descriptions__row) {
            flex-direction: column;
            align-items: flex-start;

            :deep(.el-descriptions__cell) {
              margin-bottom: 8px;
            }
          }
        }
      }

      .action-buttons {
        flex-direction: column;

        button {
          margin-left: 0;
          margin-bottom: 8px;

          &:last-child {
            margin-bottom: 0;
          }
        }
      }
    }
  }
}
</style>