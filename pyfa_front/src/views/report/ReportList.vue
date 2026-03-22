<template>
  <div class="report-list">
    <div class="card">
      <div class="card-header">
        <h2>报告列表</h2>
      </div>
      <div class="card-body">
        <!-- 搜索表单 -->
        <div class="search-form">
          <div class="form-row">
            <div class="form-item">
              <label for="reportName">报告名称</label>
              <input
                type="text"
                id="reportName"
                v-model="searchForm.name"
                placeholder="请输入报告名称"
              />
            </div>
            <div class="form-item">
              <label for="reportType">报告类型</label>
              <select id="reportType" v-model="searchForm.type">
                <option value="">请选择</option>
                <option value="周报">周报</option>
                <option value="月报">月报</option>
                <option value="学期报告">学期报告</option>
                <option value="毕设报告">毕设报告</option>
              </select>
            </div>
            <div class="form-item form-buttons">
              <button class="btn btn-primary" @click="searchReports">查询</button>
              <button class="btn btn-outline" @click="resetForm">重置</button>
            </div>
          </div>
        </div>

        <!-- 报告列表 -->
        <div class="report-table">
          <table class="table">
            <thead>
              <tr>
                <th>报告名称</th>
                <th>报告类型</th>
                <th>提交时间</th>
                <th>提交人</th>
                <th>状态</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="report in reports" :key="report.id">
                <td>{{ report.name }}</td>
                <td>{{ report.type }}</td>
                <td>{{ report.submitTime }}</td>
                <td>{{ report.submitter }}</td>
                <td>
                  <span class="status-badge" :class="report.status">
                    {{ report.statusText }}
                  </span>
                </td>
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
  type: ''
})

const reports = ref([
  {
    id: 1,
    name: '第一周周报',
    type: '周报',
    submitTime: '2024-01-01 10:00:00',
    submitter: '张三',
    status: 'pending',
    statusText: '待审核'
  },
  {
    id: 2,
    name: '1月份月报',
    type: '月报',
    submitTime: '2024-02-01 14:30:00',
    submitter: '李四',
    status: 'approved',
    statusText: '已通过'
  },
  {
    id: 3,
    name: '第一学期报告',
    type: '学期报告',
    submitTime: '2024-01-15 09:15:00',
    submitter: '王五',
    status: 'rejected',
    statusText: '已拒绝'
  },
  {
    id: 4,
    name: '毕设中期报告',
    type: '毕设报告',
    submitTime: '2024-03-10 11:00:00',
    submitter: '赵六',
    status: 'pending',
    statusText: '待审核'
  }
])

const currentPage = ref(1)
const totalPages = ref(1)

// 搜索报告
const searchReports = () => {
  console.log('搜索报告:', searchForm.value)
  // 这里可以调用API进行搜索
}

// 重置表单
const resetForm = () => {
  searchForm.value = {
    name: '',
    type: ''
  }
}

// 组件挂载时获取数据
onMounted(() => {
  // 这里可以从API获取报告数据
  console.log('ReportList mounted')
})
</script>

<style scoped lang="scss">
.report-list {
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

      // 报告列表
      .report-table {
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

          .status-badge {
            display: inline-block;
            padding: 2px 8px;
            border-radius: 12px;
            font-size: 12px;
            font-weight: 500;

            &.pending {
              background-color: #fff2e8;
              color: #fa8c16;
            }

            &.approved {
              background-color: #f6ffed;
              color: #52c41a;
            }

            &.rejected {
              background-color: #fff2f0;
              color: #ff4d4f;
            }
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
  .report-list {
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

        .report-table {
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