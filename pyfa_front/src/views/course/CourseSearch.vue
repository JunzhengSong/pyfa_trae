<template>
  <div class="course-search">
    <div class="card">
      <div class="card-header">
        <h2>课程查询</h2>
      </div>
      <div class="card-body">
        <!-- 搜索表单 -->
        <div class="search-form">
          <div class="form-row">
            <div class="form-item">
              <label for="courseName">课程名称</label>
              <input
                type="text"
                id="courseName"
                v-model="searchForm.courseName"
                placeholder="请输入课程名称"
              />
            </div>
            <div class="form-item">
              <label for="courseCode">课程代码</label>
              <input
                type="text"
                id="courseCode"
                v-model="searchForm.courseCode"
                placeholder="请输入课程代码"
              />
            </div>
            <div class="form-item">
              <label for="department">开课部门</label>
              <select id="department" v-model="searchForm.department">
                <option value="">请选择</option>
                <option value="计算机学院">计算机学院</option>
                <option value="电子工程学院">电子工程学院</option>
                <option value="数学学院">数学学院</option>
                <option value="物理学院">物理学院</option>
              </select>
            </div>
          </div>
          <div class="form-row">
            <div class="form-item">
              <label for="courseType">课程类型</label>
              <select id="courseType" v-model="searchForm.courseType">
                <option value="">请选择</option>
                <option value="必修课">必修课</option>
                <option value="选修课">选修课</option>
                <option value="通识课">通识课</option>
              </select>
            </div>
            <div class="form-item">
              <label for="credit">学分</label>
              <input
                type="number"
                id="credit"
                v-model="searchForm.credit"
                placeholder="请输入学分"
                min="0"
                step="0.5"
              />
            </div>
            <div class="form-item form-buttons">
              <button class="btn btn-primary" @click="searchCourses">查询</button>
              <button class="btn btn-outline" @click="resetForm">重置</button>
            </div>
          </div>
        </div>

        <!-- 课程列表 -->
        <div class="course-list">
          <table class="table">
            <thead>
              <tr>
                <th>课程代码</th>
                <th>课程名称</th>
                <th>开课部门</th>
                <th>课程类型</th>
                <th>学分</th>
                <th>课时</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="course in courses" :key="course.id">
                <td>{{ course.courseCode }}</td>
                <td>{{ course.courseName }}</td>
                <td>{{ course.department }}</td>
                <td>{{ course.courseType }}</td>
                <td>{{ course.credit }}</td>
                <td>{{ course.hours }}</td>
                <td>
                  <button class="btn btn-primary btn-sm">查看</button>
                  <button class="btn btn-outline btn-sm ml-1">编辑</button>
                </td>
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
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const searchForm = ref({
  courseName: '',
  courseCode: '',
  department: '',
  courseType: '',
  credit: ''
})

const courses = ref([
  {
    id: 1,
    courseCode: 'CS101',
    courseName: '数据结构与算法',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  },
  {
    id: 2,
    courseCode: 'CS102',
    courseName: '操作系统',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  },
  {
    id: 3,
    courseCode: 'CS103',
    courseName: '计算机网络',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  },
  {
    id: 4,
    courseCode: 'CS201',
    courseName: '数据库系统',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  },
  {
    id: 5,
    courseCode: 'CS202',
    courseName: '软件工程',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  }
])

const currentPage = ref(1)
const totalPages = ref(1)

// 搜索课程
const searchCourses = () => {
  console.log('搜索课程:', searchForm.value)
  // 这里可以调用API进行搜索
}

// 重置表单
const resetForm = () => {
  searchForm.value = {
    courseName: '',
    courseCode: '',
    department: '',
    courseType: '',
    credit: ''
  }
}

// 组件挂载时获取数据
onMounted(() => {
  // 这里可以从API获取课程数据
  console.log('CourseSearch mounted')
})
</script>

<style scoped lang="scss">
.course-search {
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

      // 搜索表单
      .search-form {
        margin-bottom: 24px;

        .form-row {
          display: flex;
          margin-bottom: 16px;

          .form-item {
            flex: 1;
            margin-right: 16px;

            &:last-child {
              margin-right: 0;
            }

            label {
              display: block;
              margin-bottom: 8px;
              font-size: 14px;
              font-weight: 500;
              color: #333;
            }

            input,
            select {
              width: 100%;
              padding: 8px 12px;
              border: 1px solid #e8e8e8;
              border-radius: 4px;
              font-size: 14px;
              transition: all 0.3s ease;

              &:focus {
                outline: none;
                border-color: #1890FF;
                box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
              }
            }

            &.form-buttons {
              display: flex;
              align-items: flex-end;

              button {
                margin-right: 8px;

                &:last-child {
                  margin-right: 0;
                }
              }
            }
          }
        }
      }

      // 课程列表
      .course-list {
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

          .btn-sm {
            padding: 4px 8px;
            font-size: 12px;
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
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .course-search {
    .card {
      .card-body {
        .search-form {
          .form-row {
            flex-direction: column;

            .form-item {
              margin-right: 0;
              margin-bottom: 16px;

              &:last-child {
                margin-bottom: 0;
              }
            }
          }
        }

        .course-list {
          .table {
            th,
            td {
              padding: 8px;
              font-size: 12px;
            }
          }
        }
      }
    }
  }
}
</style>