<template>
  <div class="report-list">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>报告列表</h2>
        </div>
      </template>
      <div class="card-body">
        <!-- 搜索表单 -->
        <div class="search-form">
          <el-form :model="searchForm" label-width="80px" inline>
            <el-form-item label="报告名称">
              <el-input v-model="searchForm.name" placeholder="请输入报告名称" />
            </el-form-item>
            <el-form-item label="报告类型">
              <el-select v-model="searchForm.type" placeholder="请选择">
                <el-option label="请选择" value="" />
                <el-option label="周报" value="周报" />
                <el-option label="月报" value="月报" />
                <el-option label="学期报告" value="学期报告" />
                <el-option label="毕设报告" value="毕设报告" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchReports">查询</el-button>
              <el-button @click="resetForm">重置</el-button>
            </el-form-item>
          </el-form>
        </div>

        <!-- 报告列表 -->
        <div class="report-table">
          <el-table :data="reports" style="width: 100%" border>
            <el-table-column prop="name" label="报告名称" />
            <el-table-column prop="type" label="报告类型" width="120" />
            <el-table-column prop="submitTime" label="提交时间" width="180" />
            <el-table-column prop="submitter" label="提交人" width="100" />
            <el-table-column label="状态" width="100">
              <template #default="scope">
                <el-tag :type="getTagType(scope.row.status)">
                  {{ scope.row.statusText }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="120" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small" @click="handleView(scope.row)">查看</el-button>
                <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
              </template>
            </el-table-column>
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
      </div>
    </el-card>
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
const pageSize = ref(10)
const total = ref(4)

// 获取标签类型
const getTagType = (status) => {
  switch (status) {
    case 'pending':
      return 'warning'
    case 'approved':
      return 'success'
    case 'rejected':
      return 'danger'
    default:
      return 'info'
  }
}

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

// 查看报告
const handleView = (report) => {
  console.log('查看报告:', report)
  // 这里可以打开查看对话框
}

// 编辑报告
const handleEdit = (report) => {
  console.log('编辑报告:', report)
  // 这里可以打开编辑对话框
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

// 组件挂载时获取数据
onMounted(() => {
  // 这里可以从API获取报告数据
  console.log('ReportList mounted')
})
</script>

<style scoped lang="scss">
.report-list {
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
    padding: 20px;

    // 搜索表单
    .search-form {
      margin-bottom: 24px;
    }

    // 报告列表
    .report-table {
      // 分页
      .pagination {
        margin-top: 20px;
        display: flex;
        justify-content: flex-end;
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .report-list {
    .card-body {
      .search-form {
        .el-form {
          display: flex;
          flex-direction: column;
          align-items: flex-start;

          .el-form-item {
            margin-bottom: 16px;
            margin-right: 0 !important;
          }
        }
      }

      .report-table {
        .el-table {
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
</style>