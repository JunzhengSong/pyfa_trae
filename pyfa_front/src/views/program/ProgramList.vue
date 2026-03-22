<template>
  <div class="program-list">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>培养方案列表</h2>
        </div>
      </template>
      <div class="card-body">
        <!-- 搜索表单 -->
        <div class="search-form">
          <el-form :model="searchForm" label-width="80px" inline>
            <el-form-item label="学生姓名">
              <el-input v-model="searchForm.studentName" placeholder="请输入学生姓名" />
            </el-form-item>
            <el-form-item label="专业">
              <el-select v-model="searchForm.major" placeholder="请选择">
                <el-option label="请选择" value="" />
                <el-option label="计算机科学与技术" value="计算机科学与技术" />
                <el-option label="软件工程" value="软件工程" />
                <el-option label="电子信息工程" value="电子信息工程" />
                <el-option label="数据科学与大数据技术" value="数据科学与大数据技术" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchPrograms">查询</el-button>
              <el-button @click="resetForm">重置</el-button>
            </el-form-item>
          </el-form>
        </div>

        <!-- 培养方案列表 -->
        <div class="program-table">
          <el-table :data="programs" style="width: 100%" border>
            <el-table-column prop="id" label="方案ID" width="80" />
            <el-table-column prop="studentId" label="学生ID" width="100" />
            <el-table-column prop="studentName" label="学生姓名" width="100" />
            <el-table-column prop="major" label="专业" />
            <el-table-column prop="grade" label="年级" width="80" />
            <el-table-column prop="generateDate" label="生成日期" width="120" />
            <el-table-column label="操作" width="180" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small">
                  <router-link :to="`/program/detail/${scope.row.id}`" style="color: white; text-decoration: none;">查看</router-link>
                </el-button>
                <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
                <el-button type="danger" size="small" @click="deleteProgram(scope.row.id)">删除</el-button>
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
import { ElMessage, ElMessageBox } from 'element-plus'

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
const pageSize = ref(10)
const total = ref(4)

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

// 编辑培养方案
const handleEdit = (program) => {
  console.log('编辑培养方案:', program)
  // 这里可以打开编辑对话框
}

// 删除培养方案
const deleteProgram = (id) => {
  ElMessageBox.confirm('确定要删除这个培养方案吗？', '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    programs.value = programs.value.filter(program => program.id !== id)
    ElMessage.success('培养方案删除成功')
  }).catch(() => {
    // 取消删除
  })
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
  // 这里可以从API获取培养方案数据
  console.log('ProgramList mounted')
})
</script>

<style scoped lang="scss">
.program-list {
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

    // 培养方案列表
    .program-table {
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
  .program-list {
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

      .program-table {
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