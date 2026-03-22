<template>
  <div class="student-list">
    <div class="card">
      <div class="card-header">
        <h2>学生列表</h2>
      </div>
      <div class="card-body">
        <!-- 搜索表单 -->
        <div class="search-form">
          <div class="form-row">
            <div class="form-item">
              <label for="studentName">姓名</label>
              <input
                type="text"
                id="studentName"
                v-model="searchForm.name"
                placeholder="请输入姓名"
              />
            </div>
            <div class="form-item">
              <label for="studentNumber">学号</label>
              <input
                type="text"
                id="studentNumber"
                v-model="searchForm.number"
                placeholder="请输入学号"
              />
            </div>
            <div class="form-item">
              <label for="studentSchool">学院</label>
              <select id="studentSchool" v-model="searchForm.school">
                <option value="">请选择</option>
                <option value="计算机学院">计算机学院</option>
                <option value="电子工程学院">电子工程学院</option>
                <option value="数学学院">数学学院</option>
                <option value="物理学院">物理学院</option>
              </select>
            </div>
            <div class="form-item form-buttons">
              <button class="btn btn-primary" @click="searchStudents">查询</button>
              <button class="btn btn-outline" @click="resetForm">重置</button>
            </div>
          </div>
        </div>

        <!-- 学生列表 -->
        <div class="student-table">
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
  number: '',
  school: ''
})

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
  },
  {
    id: 4,
    number: '20230004',
    name: '周九',
    school: '数学学院',
    major: '数学与应用数学',
    class: '数学1班',
    supervisor: '吴十'
  }
])

const currentPage = ref(1)
const totalPages = ref(1)

// 搜索学生
const searchStudents = () => {
  console.log('搜索学生:', searchForm.value)
  // 这里可以调用API进行搜索
}

// 重置表单
const resetForm = () => {
  searchForm.value = {
    name: '',
    number: '',
    school: ''
  }
}

// 组件挂载时获取数据
onMounted(() => {
  // 这里可以从API获取学生数据
  console.log('StudentList mounted')
})
</script>

<style scoped lang="scss">
.student-list {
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

      // 学生列表
      .student-table {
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
  .student-list {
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

        .student-table {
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