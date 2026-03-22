<template>
  <div class="course-search">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>课程查询</h2>
        </div>
      </template>
      <div class="card-body">
        <!-- 搜索表单 -->
        <el-form :model="searchForm" class="search-form" label-width="80px">
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="课程名称">
                <el-input v-model="searchForm.courseName" placeholder="请输入课程名称" />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="课程代码">
                <el-input v-model="searchForm.courseCode" placeholder="请输入课程代码" />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="开课部门">
                <el-select v-model="searchForm.department" placeholder="请选择">
                  <el-option value="" label="请选择" />
                  <el-option value="计算机学院" label="计算机学院" />
                  <el-option value="电子工程学院" label="电子工程学院" />
                  <el-option value="数学学院" label="数学学院" />
                  <el-option value="物理学院" label="物理学院" />
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="课程类型">
                <el-select v-model="searchForm.courseType" placeholder="请选择">
                  <el-option value="" label="请选择" />
                  <el-option value="必修课" label="必修课" />
                  <el-option value="选修课" label="选修课" />
                  <el-option value="通识课" label="通识课" />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="学分">
                <el-input 
                  v-model="searchForm.credit" 
                  type="number" 
                  placeholder="请输入学分"
                  :min="0"
                  :step="0.5"
                />
              </el-form-item>
            </el-col>
            <el-col :span="18" class="form-buttons">
              <el-form-item>
                <el-button type="primary" @click="searchCourses">查询</el-button>
                <el-button @click="resetForm">重置</el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <!-- 课程列表 -->
        <div class="course-list">
          <el-table :data="courses" style="width: 100%" border>
            <el-table-column prop="courseCode" label="课程代码" width="120" />
            <el-table-column prop="courseName" label="课程名称" />
            <el-table-column prop="department" label="开课部门" width="150" />
            <el-table-column prop="courseType" label="课程类型" width="100" />
            <el-table-column prop="credit" label="学分" width="80" />
            <el-table-column prop="hours" label="课时" width="80" />
            <el-table-column label="操作" width="120" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small" @click="viewCourse(scope.row)">查看</el-button>
                <el-button size="small" @click="editCourse(scope.row)">编辑</el-button>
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
  courseName: '',
  courseCode: '',
  department: '',
  courseType: '',
  credit: ''
})

const courses = ref([
  {
    id: 1,
    courseCode: 'CS101',
    courseName: '数据结构与算法',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  },
  {
    id: 2,
    courseCode: 'CS102',
    courseName: '操作系统',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  },
  {
    id: 3,
    courseCode: 'CS103',
    courseName: '计算机网络',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  },
  {
    id: 4,
    courseCode: 'CS201',
    courseName: '数据库系统',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  },
  {
    id: 5,
    courseCode: 'CS202',
    courseName: '软件工程',
    department: '计算机学院',
    courseType: '必修课',
    credit: 4,
    hours: 64
  }
])

const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(5)

// 搜索课程
const searchCourses = () => {
  console.log('搜索课程:', searchForm.value)
  // 这里可以调用API进行搜索
}

// 重置表单
const resetForm = () => {
  searchForm.value = {
    courseName: '',
    courseCode: '',
    department: '',
    courseType: '',
    credit: ''
  }
}

// 查看课程详情
const viewCourse = (course) => {
  console.log('查看课程:', course)
  // 这里可以跳转到课程详情页面
}

// 编辑课程
const editCourse = (course) => {
  console.log('编辑课程:', course)
  // 这里可以跳转到课程编辑页面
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
  // 这里可以从API获取课程数据
  console.log('CourseSearch mounted')
})
</script>

<style scoped lang="scss">
.course-search {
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

    // 课程列表
    .course-list {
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
  .course-search {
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