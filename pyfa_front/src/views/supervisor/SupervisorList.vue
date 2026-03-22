<template>
  <div class="supervisor-list">
    <div class="card">
      <div class="card-header">
        <h2>导师列表</h2>
      </div>
      <div class="card-body">
        <!-- 搜索表单 -->
        <div class="search-form">
          <div class="form-row">
            <div class="form-item">
              <label for="supervisorName">姓名</label>
              <input
                type="text"
                id="supervisorName"
                v-model="searchForm.name"
                placeholder="请输入姓名"
              />
            </div>
            <div class="form-item">
              <label for="supervisorDepartment">所属部门</label>
              <select id="supervisorDepartment" v-model="searchForm.department">
                <option value="">请选择</option>
                <option value="计算机学院">计算机学院</option>
                <option value="电子工程学院">电子工程学院</option>
                <option value="数学学院">数学学院</option>
                <option value="物理学院">物理学院</option>
              </select>
            </div>
            <div class="form-item form-buttons">
              <button class="btn btn-primary" @click="searchSupervisors">查询</button>
              <button class="btn btn-outline" @click="resetForm">重置</button>
            </div>
          </div>
        </div>

        <!-- 导师列表 -->
        <div class="supervisor-table">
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
  name: '',
  department: ''
})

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
  },
  {
    id: 4,
    name: '吴十',
    department: '数学学院',
    title: '副教授',
    researchArea: '应用数学',
    phone: '13800138004',
    email: 'wushi@example.com'
  }
])

const currentPage = ref(1)
const totalPages = ref(1)

// 搜索导师
const searchSupervisors = () => {
  console.log('搜索导师:', searchForm.value)
  // 这里可以调用API进行搜索
}

// 重置表单
const resetForm = () => {
  searchForm.value = {
    name: '',
    department: ''
  }
}

// 组件挂载时获取数据
onMounted(() => {
  // 这里可以从API获取导师数据
  console.log('SupervisorList mounted')
})
</script>

<style scoped lang="scss">
.supervisor-list {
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

      // 导师列表
      .supervisor-table {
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
  .supervisor-list {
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

        .supervisor-table {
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