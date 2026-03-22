<template>
  <div class="course-manage">
    <div class="card">
      <div class="card-header">
        <h2>课程管理</h2>
        <button class="btn btn-primary" @click="openAddModal">
          <i class="fas fa-plus"></i> 添加课程
        </button>
      </div>
      <div class="card-body">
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
                  <button class="btn btn-primary btn-sm" @click="openEditModal(course)">
                    编辑
                  </button>
                  <button class="btn btn-error btn-sm ml-1" @click="deleteCourse(course.id)">
                    删除
                  </button>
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

    <!-- 添加/编辑课程模态框 -->
    <div class="modal" v-if="showModal">
      <div class="modal-content">
        <div class="modal-header">
          <h3>{{ isEdit ? '编辑课程' : '添加课程' }}</h3>
          <button class="close-btn" @click="closeModal">
            <i class="fas fa-times"></i>
          </button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveCourse">
            <div class="form-item">
              <label for="courseCode">课程代码</label>
              <input
                type="text"
                id="courseCode"
                v-model="form.courseCode"
                placeholder="请输入课程代码"
                required
              />
            </div>
            <div class="form-item">
              <label for="courseName">课程名称</label>
              <input
                type="text"
                id="courseName"
                v-model="form.courseName"
                placeholder="请输入课程名称"
                required
              />
            </div>
            <div class="form-item">
              <label for="department">开课部门</label>
              <select id="department" v-model="form.department" required>
                <option value="">请选择</option>
                <option value="计算机学院">计算机学院</option>
                <option value="电子工程学院">电子工程学院</option>
                <option value="数学学院">数学学院</option>
                <option value="物理学院">物理学院</option>
              </select>
            </div>
            <div class="form-item">
              <label for="courseType">课程类型</label>
              <select id="courseType" v-model="form.courseType" required>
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
                v-model="form.credit"
                placeholder="请输入学分"
                min="0"
                step="0.5"
                required
              />
            </div>
            <div class="form-item">
              <label for="hours">课时</label>
              <input
                type="number"
                id="hours"
                v-model="form.hours"
                placeholder="请输入课时"
                min="0"
                required
              />
            </div>
            <div class="form-buttons">
              <button type="button" class="btn btn-outline" @click="closeModal">
                取消
              </button>
              <button type="submit" class="btn btn-primary">
                保存
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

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
  }
])

const currentPage = ref(1)
const totalPages = ref(1)
const showModal = ref(false)
const isEdit = ref(false)
const form = ref({
  courseCode: '',
  courseName: '',
  department: '',
  courseType: '',
  credit: '',
  hours: ''
})

// 打开添加模态框
const openAddModal = () => {
  isEdit.value = false
  form.value = {
    courseCode: '',
    courseName: '',
    department: '',
    courseType: '',
    credit: '',
    hours: ''
  }
  showModal.value = true
}

// 打开编辑模态框
const openEditModal = (course) => {
  isEdit.value = true
  form.value = { ...course }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
}

// 保存课程
const saveCourse = () => {
  console.log('保存课程:', form.value)
  // 这里可以调用API保存课程
  if (isEdit.value) {
    // 编辑课程
    const index = courses.value.findIndex(course => course.id === form.value.id)
    if (index !== -1) {
      courses.value[index] = { ...form.value }
    }
  } else {
    // 添加课程
    const newCourse = {
      ...form.value,
      id: courses.value.length + 1
    }
    courses.value.push(newCourse)
  }
  closeModal()
  alert('课程保存成功')
}

// 删除课程
const deleteCourse = (id) => {
  if (confirm('确定要删除这门课程吗？')) {
    courses.value = courses.value.filter(course => course.id !== id)
    alert('课程删除成功')
  }
}
</script>

<style scoped lang="scss">
.course-manage {
  width: 100%;

  .card {
    background-color: white;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    overflow: hidden;

    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 16px 20px;
      border-bottom: 1px solid #f0f0f0;

      h2 {
        font-size: 16px;
        font-weight: 600;
        color: #333;
        margin: 0;
      }

      button {
        display: flex;
        align-items: center;

        i {
          margin-right: 8px;
        }
      }
    }

    .card-body {
      padding: 20px;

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

  // 模态框
  .modal {
    position: fixed;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    background-color: rgba(0, 0, 0, 0.5);
    display: flex;
    justify-content: center;
    align-items: center;
    z-index: 1000;

    .modal-content {
      background-color: white;
      border-radius: 8px;
      width: 100%;
      max-width: 500px;
      overflow: hidden;

      .modal-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 16px 20px;
        border-bottom: 1px solid #f0f0f0;

        h3 {
          font-size: 16px;
          font-weight: 600;
          color: #333;
          margin: 0;
        }

        .close-btn {
          background: none;
          border: none;
          font-size: 18px;
          color: #999;
          cursor: pointer;

          &:hover {
            color: #333;
          }
        }
      }

      .modal-body {
        padding: 20px;

        .form-item {
          margin-bottom: 16px;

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
        }

        .form-buttons {
          display: flex;
          justify-content: flex-end;
          margin-top: 24px;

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
}

/* 响应式设计 */
@media (max-width: 768px) {
  .course-manage {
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
      }
    }

    .modal {
      .modal-content {
        margin: 20px;
        max-width: none;
      }
    }
  }
}
</style>