<template>
  <div class="student-manage">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>学生信息管理</h2>
          <el-button type="primary" @click="openAddModal">
            <el-icon><i class="el-icon-plus"></i></el-icon> 添加学生
          </el-button>
        </div>
      </template>
      <div class="card-body">
        <!-- 学生列表 -->
        <div class="student-list">
          <el-table :data="students" style="width: 100%" border>
            <el-table-column prop="number" label="学号" width="120" />
            <el-table-column prop="name" label="姓名" width="100" />
            <el-table-column prop="school" label="学院" width="150" />
            <el-table-column prop="major" label="专业" />
            <el-table-column prop="class" label="班级" width="100" />
            <el-table-column prop="supervisor" label="导师" width="100" />
            <el-table-column label="操作" width="150" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small" @click="openEditModal(scope.row)">编辑</el-button>
                <el-button type="danger" size="small" @click="deleteStudent(scope.row.id)">删除</el-button>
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

    <!-- 添加/编辑学生对话框 -->
    <el-dialog
      v-model="showModal"
      :title="isEdit ? '编辑学生' : '添加学生'"
      width="500px"
    >
      <el-form :model="form" :rules="rules" ref="studentForm" label-width="80px">
        <el-form-item label="学号" prop="number">
          <el-input v-model="form.number" placeholder="请输入学号" />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="学院" prop="school">
          <el-input v-model="form.school" placeholder="请输入学院" />
        </el-form-item>
        <el-form-item label="专业" prop="major">
          <el-input v-model="form.major" placeholder="请输入专业" />
        </el-form-item>
        <el-form-item label="班级" prop="class">
          <el-input v-model="form.class" placeholder="请输入班级" />
        </el-form-item>
        <el-form-item label="导师" prop="supervisor">
          <el-input v-model="form.supervisor" placeholder="请输入导师姓名" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="closeModal">取消</el-button>
          <el-button type="primary" @click="saveStudent">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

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
  }
])

const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(3)
const showModal = ref(false)
const isEdit = ref(false)
const studentForm = ref(null)

const form = ref({
  number: '',
  name: '',
  school: '',
  major: '',
  class: '',
  supervisor: ''
})

// 表单验证规则
const rules = {
  number: [
    { required: true, message: '请输入学号', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  school: [
    { required: true, message: '请输入学院', trigger: 'blur' }
  ],
  major: [
    { required: true, message: '请输入专业', trigger: 'blur' }
  ],
  class: [
    { required: true, message: '请输入班级', trigger: 'blur' }
  ]
}

// 打开添加模态框
const openAddModal = () => {
  isEdit.value = false
  form.value = {
    number: '',
    name: '',
    school: '',
    major: '',
    class: '',
    supervisor: ''
  }
  showModal.value = true
}

// 打开编辑模态框
const openEditModal = (student) => {
  isEdit.value = true
  form.value = { ...student }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
}

// 保存学生
const saveStudent = async () => {
  try {
    // 表单验证
    await studentForm.value.validate()
    
    console.log('保存学生:', form.value)
    // 这里可以调用API保存学生
    if (isEdit.value) {
      // 编辑学生
      const index = students.value.findIndex(student => student.id === form.value.id)
      if (index !== -1) {
        students.value[index] = { ...form.value }
      }
    } else {
      // 添加学生
      const newStudent = {
        ...form.value,
        id: students.value.length + 1
      }
      students.value.push(newStudent)
    }
    closeModal()
    ElMessage.success('学生信息保存成功')
  } catch (error) {
    // 表单验证错误
    return
  }
}

// 删除学生
const deleteStudent = (id) => {
  ElMessageBox.confirm('确定要删除这个学生吗？', '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    students.value = students.value.filter(student => student.id !== id)
    ElMessage.success('学生删除成功')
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
.student-manage {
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

    // 学生列表
    .student-list {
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
  .student-manage {
    .card-body {
      .student-list {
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