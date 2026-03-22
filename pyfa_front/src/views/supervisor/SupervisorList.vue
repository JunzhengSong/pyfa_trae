<template>
  <div class="supervisor-list">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>导师列表</h2>
        </div>
      </template>
      <div class="card-body">
        <!-- 搜索表单 -->
        <div class="search-form">
          <el-form :model="searchForm" label-width="80px" inline>
            <el-form-item label="姓名">
              <el-input v-model="searchForm.name" placeholder="请输入姓名" />
            </el-form-item>
            <el-form-item label="所属部门">
              <el-select v-model="searchForm.department" placeholder="请选择">
                <el-option label="请选择" value="" />
                <el-option label="计算机学院" value="计算机学院" />
                <el-option label="电子工程学院" value="电子工程学院" />
                <el-option label="数学学院" value="数学学院" />
                <el-option label="物理学院" value="物理学院" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchSupervisors">查询</el-button>
              <el-button @click="resetForm">重置</el-button>
            </el-form-item>
          </el-form>
        </div>

        <!-- 导师列表 -->
        <div class="supervisor-table">
          <el-table :data="supervisors" style="width: 100%" border>
            <el-table-column prop="name" label="姓名" width="100" />
            <el-table-column prop="department" label="所属部门" width="150" />
            <el-table-column prop="title" label="职称" width="100" />
            <el-table-column prop="researchArea" label="研究方向" />
            <el-table-column prop="phone" label="联系电话" width="120" />
            <el-table-column prop="email" label="邮箱" />
            <el-table-column label="操作" width="120" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small">查看</el-button>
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
const pageSize = ref(10)
const total = ref(4)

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

// 编辑导师
const handleEdit = (supervisor) => {
  console.log('编辑导师:', supervisor)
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
  // 这里可以从API获取导师数据
  console.log('SupervisorList mounted')
})
</script>

<style scoped lang="scss">
.supervisor-list {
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

    // 导师列表
    .supervisor-table {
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
  .supervisor-list {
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

      .supervisor-table {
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