<template>
  <div class="supervisor-manage">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>导师信息管理</h2>
          <el-button type="primary" @click="openAddModal">
            <el-icon><i class="el-icon-plus"></i></el-icon> 添加导师
          </el-button>
        </div>
      </template>
      <div class="card-body">
        <!-- 导师列表 -->
        <div class="supervisor-list">
          <el-table :data="supervisors" style="width: 100%" border>
            <el-table-column prop="name" label="姓名" width="100" />
            <el-table-column prop="department" label="所属部门" width="150" />
            <el-table-column prop="title" label="职称" width="100" />
            <el-table-column prop="researchArea" label="研究方向" />
            <el-table-column prop="phone" label="联系电话" width="120" />
            <el-table-column prop="email" label="邮箱" />
            <el-table-column label="操作" width="150" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small" @click="openEditModal(scope.row)">编辑</el-button>
                <el-button type="danger" size="small" @click="deleteSupervisor(scope.row.id)">删除</el-button>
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

    <!-- 添加/编辑导师对话框 -->
    <el-dialog
      v-model="showModal"
      :title="isEdit ? '编辑导师' : '添加导师'"
      width="500px"
    >
      <el-form :model="form" :rules="rules" ref="supervisorForm" label-width="80px">
        <el-form-item label="姓名" prop="name">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="所属部门" prop="department">
          <el-select v-model="form.department" placeholder="请选择">
            <el-option label="请选择" value="" />
            <el-option label="计算机学院" value="计算机学院" />
            <el-option label="电子工程学院" value="电子工程学院" />
            <el-option label="数学学院" value="数学学院" />
            <el-option label="物理学院" value="物理学院" />
          </el-select>
        </el-form-item>
        <el-form-item label="职称" prop="title">
          <el-select v-model="form.title" placeholder="请选择">
            <el-option label="请选择" value="" />
            <el-option label="教授" value="教授" />
            <el-option label="副教授" value="副教授" />
            <el-option label="讲师" value="讲师" />
            <el-option label="助教" value="助教" />
          </el-select>
        </el-form-item>
        <el-form-item label="研究方向" prop="researchArea">
          <el-input v-model="form.researchArea" placeholder="请输入研究方向" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" type="email" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="closeModal">取消</el-button>
          <el-button type="primary" @click="saveSupervisor">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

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
  }
])

const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(3)
const showModal = ref(false)
const isEdit = ref(false)
const supervisorForm = ref(null)

const form = ref({
  name: '',
  department: '',
  title: '',
  researchArea: '',
  phone: '',
  email: ''
})

// 表单验证规则
const rules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  department: [
    { required: true, message: '请选择所属部门', trigger: 'change' }
  ],
  title: [
    { required: true, message: '请选择职称', trigger: 'change' }
  ],
  researchArea: [
    { required: true, message: '请输入研究方向', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
  ]
}

// 打开添加模态框
const openAddModal = () => {
  isEdit.value = false
  form.value = {
    name: '',
    department: '',
    title: '',
    researchArea: '',
    phone: '',
    email: ''
  }
  showModal.value = true
}

// 打开编辑模态框
const openEditModal = (supervisor) => {
  isEdit.value = true
  form.value = { ...supervisor }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
}

// 保存导师
const saveSupervisor = async () => {
  try {
    // 表单验证
    await supervisorForm.value.validate()
    
    console.log('保存导师:', form.value)
    // 这里可以调用API保存导师
    if (isEdit.value) {
      // 编辑导师
      const index = supervisors.value.findIndex(supervisor => supervisor.id === form.value.id)
      if (index !== -1) {
        supervisors.value[index] = { ...form.value }
      }
    } else {
      // 添加导师
      const newSupervisor = {
        ...form.value,
        id: supervisors.value.length + 1
      }
      supervisors.value.push(newSupervisor)
    }
    closeModal()
    ElMessage.success('导师信息保存成功')
  } catch (error) {
    // 表单验证错误
    return
  }
}

// 删除导师
const deleteSupervisor = (id) => {
  ElMessageBox.confirm('确定要删除这个导师吗？', '删除确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    supervisors.value = supervisors.value.filter(supervisor => supervisor.id !== id)
    ElMessage.success('导师删除成功')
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
.supervisor-manage {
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

    // 导师列表
    .supervisor-list {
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
  .supervisor-manage {
    .card-body {
      .supervisor-list {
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