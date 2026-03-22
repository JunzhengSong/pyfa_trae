<template>
  <div class="student-manage">
    <div class="card">
      <div class="card-header">
        <h2>学生信息管理</h2>
        <button class="btn btn-primary" @click="openAddModal">
          <i class="fas fa-plus"></i> 添加学生
        </button>
      </div>
      <div class="card-body">
        <!-- 学生列表 -->
        <div class="student-list">
          <table class="table">
            <thead>
              <tr>
                <th>学号</th>
                <th>姓名</th>
                <th>学院</th>
                <th>专业</th>
                <th>班级</th>
                <th>导师</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="student in students" :key="student.id">
                <td>{{ student.number }}</td>
                <td>{{ student.name }}</td>
                <td>{{ student.school }}</td>
                <td>{{ student.major }}</td>
                <td>{{ student.class }}</td>
                <td>{{ student.supervisor }}</td>
                <td>
                  <button class="btn btn-primary btn-sm" @click="openEditModal(student)">
                    编辑
                  </button>
                  <button class="btn btn-error btn-sm ml-1" @click="deleteStudent(student.id)">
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

    <!-- 添加/编辑学生模态框 -->
    <div class="modal" v-if="showModal">
      <div class="modal-content">
        <div class="modal-header">
          <h3>{{ isEdit ? '编辑学生' : '添加学生' }}</h3>
          <button class="close-btn" @click="closeModal">
            <i class="fas fa-times"></i>
          </button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveStudent">
            <div class="form-item">
              <label for="number">学号</label>
              <input
                type="text"
                id="number"
                v-model="form.number"
                placeholder="请输入学号"
                required
              />
            </div>
            <div class="form-item">
              <label for="name">姓名</label>
              <input
                type="text"
                id="name"
                v-model="form.name"
                placeholder="请输入姓名"
                required
              />
            </div>
            <div class="form-item">
              <label for="school">学院</label>
              <input
                type="text"
                id="school"
                v-model="form.school"
                placeholder="请输入学院"
                required
              />
            </div>
            <div class="form-item">
              <label for="major">专业</label>
              <input
                type="text"
                id="major"
                v-model="form.major"
                placeholder="请输入专业"
                required
              />
            </div>
            <div class="form-item">
              <label for="class">班级</label>
              <input
                type="text"
                id="class"
                v-model="form.class"
                placeholder="请输入班级"
                required
              />
            </div>
            <div class="form-item">
              <label for="supervisor">导师</label>
              <input
                type="text"
                id="supervisor"
                v-model="form.supervisor"
                placeholder="请输入导师姓名"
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

const students = ref([
  {
    id: 1,
    number: '20230001',
    name: '张三',
    school: '计算机学院',
    major: '计算机科学与技术',
    class: '计科1班',
    supervisor: '李四'
  },
  {
    id: 2,
    number: '20230002',
    name: '王五',
    school: '计算机学院',
    major: '软件工程',
    class: '软工1班',
    supervisor: '赵六'
  },
  {
    id: 3,
    number: '20230003',
    name: '钱七',
    school: '电子工程学院',
    major: '电子信息工程',
    class: '电信1班',
    supervisor: '孙八'
  }
])

const currentPage = ref(1)
const totalPages = ref(1)
const showModal = ref(false)
const isEdit = ref(false)
const form = ref({
  number: '',
  name: '',
  school: '',
  major: '',
  class: '',
  supervisor: ''
})

// 打开添加模态框
const openAddModal = () => {
  isEdit.value = false
  form.value = {
    number: '',
    name: '',
    school: '',
    major: '',
    class: '',
    supervisor: ''
  }
  showModal.value = true
}

// 打开编辑模态框
const openEditModal = (student) => {
  isEdit.value = true
  form.value = { ...student }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
}

// 保存学生
const saveStudent = () => {
  console.log('保存学生:', form.value)
  // 这里可以调用API保存学生
  if (isEdit.value) {
    // 编辑学生
    const index = students.value.findIndex(student => student.id === form.value.id)
    if (index !== -1) {
      students.value[index] = { ...form.value }
    }
  } else {
    // 添加学生
    const newStudent = {
      ...form.value,
      id: students.value.length + 1
    }
    students.value.push(newStudent)
  }
  closeModal()
  alert('学生信息保存成功')
}

// 删除学生
const deleteStudent = (id) => {
  if (confirm('确定要删除这个学生吗？')) {
    students.value = students.value.filter(student => student.id !== id)
    alert('学生删除成功')
  }
}
</script>

<style scoped lang="scss">
.student-manage {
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

      // 学生列表
      .student-list {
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

          input {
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
  .student-manage {
    .card {
      .card-body {
        .student-list {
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