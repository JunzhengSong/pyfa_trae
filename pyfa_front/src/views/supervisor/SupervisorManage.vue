<template>
  <div class="supervisor-manage">
    <div class="card">
      <div class="card-header">
        <h2>导师信息管理</h2>
        <button class="btn btn-primary" @click="openAddModal">
          <i class="fas fa-plus"></i> 添加导师
        </button>
      </div>
      <div class="card-body">
        <!-- 导师列表 -->
        <div class="supervisor-list">
          <table class="table">
            <thead>
              <tr>
                <th>姓名</th>
                <th>所属部门</th>
                <th>职称</th>
                <th>研究方向</th>
                <th>联系电话</th>
                <th>邮箱</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="supervisor in supervisors" :key="supervisor.id">
                <td>{{ supervisor.name }}</td>
                <td>{{ supervisor.department }}</td>
                <td>{{ supervisor.title }}</td>
                <td>{{ supervisor.researchArea }}</td>
                <td>{{ supervisor.phone }}</td>
                <td>{{ supervisor.email }}</td>
                <td>
                  <button class="btn btn-primary btn-sm" @click="openEditModal(supervisor)">
                    编辑
                  </button>
                  <button class="btn btn-error btn-sm ml-1" @click="deleteSupervisor(supervisor.id)">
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

    <!-- 添加/编辑导师模态框 -->
    <div class="modal" v-if="showModal">
      <div class="modal-content">
        <div class="modal-header">
          <h3>{{ isEdit ? '编辑导师' : '添加导师' }}</h3>
          <button class="close-btn" @click="closeModal">
            <i class="fas fa-times"></i>
          </button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveSupervisor">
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
              <label for="department">所属部门</label>
              <select id="department" v-model="form.department" required>
                <option value="">请选择</option>
                <option value="计算机学院">计算机学院</option>
                <option value="电子工程学院">电子工程学院</option>
                <option value="数学学院">数学学院</option>
                <option value="物理学院">物理学院</option>
              </select>
            </div>
            <div class="form-item">
              <label for="title">职称</label>
              <select id="title" v-model="form.title" required>
                <option value="">请选择</option>
                <option value="教授">教授</option>
                <option value="副教授">副教授</option>
                <option value="讲师">讲师</option>
                <option value="助教">助教</option>
              </select>
            </div>
            <div class="form-item">
              <label for="researchArea">研究方向</label>
              <input
                type="text"
                id="researchArea"
                v-model="form.researchArea"
                placeholder="请输入研究方向"
                required
              />
            </div>
            <div class="form-item">
              <label for="phone">联系电话</label>
              <input
                type="text"
                id="phone"
                v-model="form.phone"
                placeholder="请输入联系电话"
                required
              />
            </div>
            <div class="form-item">
              <label for="email">邮箱</label>
              <input
                type="email"
                id="email"
                v-model="form.email"
                placeholder="请输入邮箱"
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

const supervisors = ref([
  {
    id: 1,
    name: '李四',
    department: '计算机学院',
    title: '教授',
    researchArea: '人工智能',
    phone: '13800138001',
    email: 'lisi@example.com'
  },
  {
    id: 2,
    name: '赵六',
    department: '计算机学院',
    title: '副教授',
    researchArea: '软件工程',
    phone: '13800138002',
    email: 'zhaoliu@example.com'
  },
  {
    id: 3,
    name: '孙八',
    department: '电子工程学院',
    title: '教授',
    researchArea: '电子信息工程',
    phone: '13800138003',
    email: 'sunba@example.com'
  }
])

const currentPage = ref(1)
const totalPages = ref(1)
const showModal = ref(false)
const isEdit = ref(false)
const form = ref({
  name: '',
  department: '',
  title: '',
  researchArea: '',
  phone: '',
  email: ''
})

// 打开添加模态框
const openAddModal = () => {
  isEdit.value = false
  form.value = {
    name: '',
    department: '',
    title: '',
    researchArea: '',
    phone: '',
    email: ''
  }
  showModal.value = true
}

// 打开编辑模态框
const openEditModal = (supervisor) => {
  isEdit.value = true
  form.value = { ...supervisor }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
}

// 保存导师
const saveSupervisor = () => {
  console.log('保存导师:', form.value)
  // 这里可以调用API保存导师
  if (isEdit.value) {
    // 编辑导师
    const index = supervisors.value.findIndex(supervisor => supervisor.id === form.value.id)
    if (index !== -1) {
      supervisors.value[index] = { ...form.value }
    }
  } else {
    // 添加导师
    const newSupervisor = {
      ...form.value,
      id: supervisors.value.length + 1
    }
    supervisors.value.push(newSupervisor)
  }
  closeModal()
  alert('导师信息保存成功')
}

// 删除导师
const deleteSupervisor = (id) => {
  if (confirm('确定要删除这个导师吗？')) {
    supervisors.value = supervisors.value.filter(supervisor => supervisor.id !== id)
    alert('导师删除成功')
  }
}
</script>

<style scoped lang="scss">
.supervisor-manage {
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

      // 导师列表
      .supervisor-list {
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
  .supervisor-manage {
    .card {
      .card-body {
        .supervisor-list {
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