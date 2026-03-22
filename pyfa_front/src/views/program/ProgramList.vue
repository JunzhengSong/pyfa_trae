<template>
  <div class="program-list">
    <div class="card">
      <div class="card-header">
        <h2>培养方案列表</h2>
      </div>
      <div class="card-body">
        <!-- 搜索表单 -->
        <div class="search-form">
          <div class="form-row">
            <div class="form-item">
              <label for="studentName">学生姓名</label>
              <input
                type="text"
                id="studentName"
                v-model="searchForm.studentName"
                placeholder="请输入学生姓名"
              />
            </div>
            <div class="form-item">
              <label for="major">专业</label>
              <select id="major" v-model="searchForm.major">
                <option value="">请选择</option>
                <option value="计算机科学与技术">计算机科学与技术</option>
                <option value="软件工程">软件工程</option>
                <option value="电子信息工程">电子信息工程</option>
                <option value="数据科学与大数据技术">数据科学与大数据技术</option>
              </select>
            </div>
            <div class="form-item form-buttons">
              <button class="btn btn-primary" @click="searchPrograms">查询</button>
              <button class="btn btn-outline" @click="resetForm">重置</button>
            </div>
          </div>
        </div>

        <!-- 培养方案列表 -->
        <div class="program-table">
          <table class="table">
            <thead>
              <tr>
                <th>方案ID</th>
                <th>学生ID</th>
                <th>学生姓名</th>
                <th>专业</th>
                <th>年级</th>
                <th>生成日期</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="program in programs" :key="program.id">
                <td>{{ program.id }}</td>
                <td>{{ program.studentId }}</td>
                <td>{{ program.studentName }}</td>
                <td>{{ program.major }}</td>
                <td>{{ program.grade }}</td>
                <td>{{ program.generateDate }}</td>
                <td>
                  <router-link to="/program/detail/" :params="{ id: program.id }" class="btn btn-primary btn-sm">
                    查看
                  </router-link>
                  <button class="btn btn-outline btn-sm ml-1">编辑</button>
                  <button class="btn btn-error btn-sm ml-1" @click="deleteProgram(program.id)">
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
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const searchForm = ref({
  studentName: '',
  major: ''
})

const programs = ref([
  {
    id: 1,
    studentId: '20210001',
    studentName: '张三',
    major: '计算机科学与技术',
    grade: '2021',
    generateDate: '2024-01-01'
  },
  {
    id: 2,
    studentId: '20210002',
    studentName: '李四',
    major: '软件工程',
    grade: '2021',
    generateDate: '2024-01-02'
  },
  {
    id: 3,
    studentId: '20210003',
    studentName: '王五',
    major: '电子信息工程',
    grade: '2021',
    generateDate: '2024-01-03'
  },
  {
    id: 4,
    studentId: '20210004',
    studentName: '赵六',
    major: '数据科学与大数据技术',
    grade: '2021',
    generateDate: '2024-01-04'
  }
])

const currentPage = ref(1)
const totalPages = ref(1)

// 搜索培养方案
const searchPrograms = () => {
  console.log('搜索培养方案:', searchForm.value)
  // 这里可以调用API进行搜索
}

// 重置表单
const resetForm = () => {
  searchForm.value = {
    studentName: '',
    major: ''
  }
}

// 删除培养方案
const deleteProgram = (id) => {
  if (confirm('确定要删除这个培养方案吗？')) {
    programs.value = programs.value.filter(program => program.id !== id)
    alert('培养方案删除成功')
  }
}

// 组件挂载时获取数据
onMounted(() => {
  // 这里可以从API获取培养方案数据
  console.log('ProgramList mounted')
})
</script>

<style scoped lang="scss">
.program-list {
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

      // 培养方案列表
      .program-table {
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
  .program-list {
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

        .program-table {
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