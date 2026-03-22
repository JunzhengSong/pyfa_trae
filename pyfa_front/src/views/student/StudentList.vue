<template>
  <div class="student-list">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>学生列表</h2>
        </div>
      </template>
      <div class="card-body">
        <!-- 搜索表单 -->
        <el-form :model="searchForm" class="search-form" label-width="80px">
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="姓名">
                <el-input v-model="searchForm.name" placeholder="请输入姓名" />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="学号">
                <el-input v-model="searchForm.number" placeholder="请输入学号" />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="学院">
                <el-select v-model="searchForm.school" placeholder="请选择">
                  <el-option value="" label="请选择" />
                  <el-option value="计算机学院" label="计算机学院" />
                  <el-option value="电子工程学院" label="电子工程学院" />
                  <el-option value="数学学院" label="数学学院" />
                  <el-option value="物理学院" label="物理学院" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6" class="form-buttons">
              <el-form-item>
                <el-button type="primary" @click="searchStudents">查询</el-button>
                <el-button @click="resetForm">重置</el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <!-- 学生列表 -->
        <div class="student-table">
          <el-table :data="students" style="width: 100%" border>
            <el-table-column prop="number" label="学号" width="120" />
            <el-table-column prop="name" label="姓名" width="100" />
            <el-table-column prop="school" label="学院" width="150" />
            <el-table-column prop="major" label="专业" />
            <el-table-column prop="class" label="班级" width="100" />
            <el-table-column prop="supervisor" label="导师" width="100" />
            <el-table-column label="操作" width="120" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small" @click="viewStudent(scope.row)">查看</el-button>
                <el-button size="small" @click="editStudent(scope.row)">编辑</el-button>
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
const pageSize = ref(10)
const total = ref(4)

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

// 查看学生详情
const viewStudent = (student) => {
  console.log('查看学生:', student)
  // 这里可以跳转到学生详情页面
}

// 编辑学生
const editStudent = (student) => {
  console.log('编辑学生:', student)
  // 这里可以跳转到学生编辑页面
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
  // 这里可以从API获取学生数据
  console.log('StudentList mounted')
})
</script>

<style scoped lang="scss">
.student-list {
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
    padding: 20px 0;

    // 搜索表单
    .search-form {
      margin-bottom: 24px;
      padding: 0 20px;

      .form-buttons {
        display: flex;
        align-items: flex-end;
      }
    }

    // 学生列表
    .student-table {
      padding: 0 20px;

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
  .student-list {
    .card-body {
      .search-form {
        .el-row {
          .el-col {
            &:not(:last-child) {
              margin-bottom: 16px;
            }
          }
        }
      }
    }
  }
}
</style>