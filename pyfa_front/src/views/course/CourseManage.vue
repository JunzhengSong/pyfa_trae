<template>
  <div class="course-manage">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>课程管理</h2>
          <el-button type="primary" @click="openAddModal">
            <el-icon><i class="el-icon-plus"></i></el-icon> 添加课程
          </el-button>
        </div>
      </template>
      <div class="card-body">
        <!-- 课程列表 -->
        <div class="course-list">
          <el-table :data="courses" style="width: 100%" border>
            <el-table-column prop="courseCode" label="课程代码" width="120" />
            <el-table-column prop="courseName" label="课程名称" />
            <el-table-column prop="department" label="开课部门" width="150" />
            <el-table-column prop="courseType" label="课程类型" width="100" />
            <el-table-column prop="credit" label="学分" width="80" />
            <el-table-column prop="hours" label="课时" width="80" />
            <el-table-column label="操作" width="150" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small" @click="openEditModal(scope.row)">编辑</el-button>
                <el-button type="danger" size="small" @click="deleteCourse(scope.row.id)">删除</el-button>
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

    <!-- 添加/编辑课程对话框 -->
    <el-dialog
      v-model="showModal"
      :title="isEdit ? '编辑课程' : '添加课程'"
      width="500px"
    >
      <el-form :model="form" :rules="rules" ref="courseForm" label-width="80px">
        <el-form-item label="课程代码" prop="courseCode">
          <el-input v-model="form.courseCode" placeholder="请输入课程代码" />
        </el-form-item>
        <el-form-item label="课程名称" prop="courseName">
          <el-input v-model="form.courseName" placeholder="请输入课程名称" />
        </el-form-item>
        <el-form-item label="开课部门" prop="department">
          <el-select v-model="form.department" placeholder="请选择">
            <el-option value="" label="请选择" />
            <el-option value="计算机学院" label="计算机学院" />
            <el-option value="电子工程学院" label="电子工程学院" />
            <el-option value="数学学院" label="数学学院" />
            <el-option value="物理学院" label="物理学院" />
          </el-select>
        </el-form-item>
        <el-form-item label="课程类型" prop="courseType">
          <el-select v-model="form.courseType" placeholder="请选择">
            <el-option value="" label="请选择" />
            <el-option value="必修课" label="必修课" />
            <el-option value="选修课" label="选修课" />
            <el-option value="通识课" label="通识课" />
          </el-select>
        </el-form-item>
        <el-form-item label="学分" prop="credit">
          <el-input 
            v-model="form.credit" 
            type="number" 
            placeholder="请输入学分"
            :min="0"
            :step="0.5"
          />
        </el-form-item>
        <el-form-item label="课时" prop="hours">
          <el-input 
            v-model="form.hours" 
            type="number" 
            placeholder="请输入课时"
            :min="0"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="closeModal">取消</el-button>
          <el-button type="primary" @click="saveCourse">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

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
  }
])

const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(3)
const showModal = ref(false)
const isEdit = ref(false)
const courseForm = ref(null)

const form = ref({
  courseCode: '',
  courseName: '',
  department: '',
  courseType: '',
  credit: '',
  hours: ''
})

// 表单验证规则
const rules = {
  courseCode: [
    { required: true, message: '请输入课程代码', trigger: 'blur' }
  ],
  courseName: [
    { required: true, message: '请输入课程名称', trigger: 'blur' }
  ],
  department: [
    { required: true, message: '请选择开课部门', trigger: 'blur' }
  ],
  courseType: [
    { required: true, message: '请选择课程类型', trigger: 'blur' }
  ],
  credit: [
    { required: true, message: '请输入学分', trigger: 'blur' },
    { type: 'number', message: '学分必须为数字', trigger: 'blur' }
  ],
  hours: [
    { required: true, message: '请输入课时', trigger: 'blur' },
    { type: 'number', message: '课时必须为数字', trigger: 'blur' }
  ]
}

// 打开添加模态框
const openAddModal = () => {
  isEdit.value = false
  form.value = {
    courseCode: '',
    courseName: '',
    department: '',
    courseType: '',
    credit: '',
    hours: ''
  }
  showModal.value = true
}

// 打开编辑模态框
const openEditModal = (course) => {
  isEdit.value = true
  form.value = { ...course }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
}

// 保存课程
const saveCourse = async () => {
  try {
    // 表单验证
    await courseForm.value.validate()
    
    console.log('保存课程:', form.value)
    // 这里可以调用API保存课程
    if (isEdit.value) {
      // 编辑课程
      const index = courses.value.findIndex(course => course.id === form.value.id)
      if (index !== -1) {
        courses.value[index] = { ...form.value }
      }
    } else {
      // 添加课程
      const newCourse = {
        ...form.value,
        id: courses.value.length + 1
      }
      courses.value.push(newCourse)
    }
    closeModal()
    ElMessage.success('课程保存成功')
  } catch (error) {
    // 表单验证错误
    return
  }
}

// 删除课程
const deleteCourse = (id) => {
  ElMessageBox.confirm('确定要删除这门课程吗？', '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    courses.value = courses.value.filter(course => course.id !== id)
    ElMessage.success('课程删除成功')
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
</script>

<style scoped lang="scss">
.course-manage {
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
  .course-manage {
    .card-body {
      .course-list {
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