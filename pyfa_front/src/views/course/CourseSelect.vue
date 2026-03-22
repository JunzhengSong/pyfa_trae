<template>
  <div class="course-select">
    <div class="card">
      <div class="card-header">
        <h2>选择课程</h2>
      </div>
      <div class="card-body">
        <!-- 课程列表 -->
        <div class="course-list">
          <table class="table">
            <thead>
              <tr>
                <th>
                  <input type="checkbox" v-model="selectAll" @change="toggleSelectAll" />
                </th>
                <th>课程代码</th>
                <th>课程名称</th>
                <th>开课部门</th>
                <th>课程类型</th>
                <th>学分</th>
                <th>课时</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="course in courses" :key="course.id">
                <td>
                  <input type="checkbox" v-model="course.selected" @change="updateSelectAll" />
                </td>
                <td>{{ course.courseCode }}</td>
                <td>{{ course.courseName }}</td>
                <td>{{ course.department }}</td>
                <td>{{ course.courseType }}</td>
                <td>{{ course.credit }}</td>
                <td>{{ course.hours }}</td>
              </tr>
            </tbody>
          </table>

          <!-- 分页 -->
          <div class="pagination">
            <button class="btn btn-outline" :disabled="currentPage === 1" @click="currentPage--">上一页</button>
            <span class="page-info">第 {{ currentPage }} 页，共 {{ totalPages }} 页</span>
            <button class="btn btn-outline" :disabled="currentPage === totalPages" @click="currentPage++">下一页</button>
          </div>
        </div>

        <!-- 学分统计 -->
        <div class="credit-summary">
          <div class="summary-item">
            <span class="label">已选课程数：</span>
            <span class="value">{{ selectedCourses.length }}</span>
          </div>
          <div class="summary-item">
            <span class="label">已选学分：</span>
            <span class="value">{{ totalCredit }}</span>
          </div>
          <div class="summary-item">
            <span class="label">已选课时：</span>
            <span class="value">{{ totalHours }}</span>
          </div>
        </div>

        <!-- 操作按钮 -->
        <div class="action-buttons">
          <button class="btn btn-primary" @click="confirmSelection">
            确认选择
          </button>
          <button class="btn btn-outline" @click="clearSelection">
            清空选择
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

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
const totalPages = ref(1)
const selectAll = ref(false)

// 计算已选课程
const selectedCourses = computed(() => {
  return courses.value.filter(course => course.selected)
})

// 计算总学分
const totalCredit = computed(() => {
  return selectedCourses.value.reduce((total, course) => total + course.credit, 0)
})

// 计算总课时
const totalHours = computed(() => {
  return selectedCourses.value.reduce((total, course) => total + course.hours, 0)
})

// 切换全选
const toggleSelectAll = () => {
  courses.value.forEach(course => {
    course.selected = selectAll.value
  })
}

// 更新全选状态
const updateSelectAll = () => {
  selectAll.value = courses.value.every(course => course.selected)
}

// 确认选择
const confirmSelection = () => {
  console.log('确认选择的课程:', selectedCourses.value)
  alert('课程选择成功')
}

// 清空选择
const clearSelection = () => {
  courses.value.forEach(course => {
    course.selected = false
  })
  selectAll.value = false
}
</script>

<style scoped lang="scss">
.course-select {
  width: 100%;

  .card {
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

      // 课程列表
      .course-list {
        margin-bottom: 24px;

        .table {
          width: 100%;
          border-collapse: collapse;
          margin-bottom: 16px;

          th,
          td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #f0f0f0;
          }

          th {
            font-weight: 500;
            background-color: #fafafa;
            color: #333;
          }

          tr:hover {
            background-color: #f5f5f5;
          }
        }

        // 分页
        .pagination {
          display: flex;
          align-items: center;
          justify-content: flex-end;

          .page-info {
            margin: 0 16px;
            font-size: 14px;
            color: #666;
          }
        }
      }

      // 学分统计
      .credit-summary {
        display: flex;
        margin-bottom: 24px;
        padding: 16px;
        background-color: #f5f5f5;
        border-radius: 4px;

        .summary-item {
          margin-right: 32px;

          &:last-child {
            margin-right: 0;
          }

          .label {
            font-size: 14px;
            color: #666;
          }

          .value {
            font-size: 14px;
            font-weight: 500;
            color: #333;
          }
        }
      }

      // 操作按钮
      .action-buttons {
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
}

/* 响应式设计 */
@media (max-width: 768px) {
  .course-select {
    .card {
      .card-body {
        .course-list {
          .table {
            th,
            td {
              padding: 8px;
              font-size: 12px;
            }
          }
        }

        .credit-summary {
          flex-direction: column;

          .summary-item {
            margin-right: 0;
            margin-bottom: 8px;

            &:last-child {
              margin-bottom: 0;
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
}
</style>