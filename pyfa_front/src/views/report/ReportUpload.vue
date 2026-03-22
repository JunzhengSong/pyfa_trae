<template>
  <div class="report-upload">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>报告上传</h2>
        </div>
      </template>
      <div class="card-body">
        <el-form :model="form" :rules="rules" ref="reportForm" label-width="80px">
          <el-form-item label="报告名称" prop="name">
            <el-input v-model="form.name" placeholder="请输入报告名称" />
          </el-form-item>
          <el-form-item label="报告类型" prop="type">
            <el-select v-model="form.type" placeholder="请选择">
              <el-option label="请选择" value="" />
              <el-option label="周报" value="周报" />
              <el-option label="月报" value="月报" />
              <el-option label="学期报告" value="学期报告" />
              <el-option label="毕设报告" value="毕设报告" />
            </el-select>
          </el-form-item>
          <el-form-item label="上传文件" prop="file">
            <el-upload
              class="file-upload"
              :auto-upload="false"
              :on-change="handleFileChange"
              :on-remove="handleFileRemove"
              :file-list="fileList"
              accept=".pdf,.doc,.docx,.txt"
              :limit="1"
            >
              <el-button type="primary">
                <el-icon><i class="el-icon-upload"></i></el-icon> 选择文件
              </el-button>
              <template #tip>
                <div class="el-upload__tip">
                  支持 PDF、Word、TXT 格式
                </div>
              </template>
            </el-upload>
          </el-form-item>
          <el-form-item label="报告描述" prop="description">
            <el-input
              v-model="form.description"
              type="textarea"
              placeholder="请输入报告描述"
              :rows="4"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="uploadReport" :disabled="fileList.length === 0">上传报告</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>

        <!-- 上传历史 -->
        <div class="upload-history">
          <h3>上传历史</h3>
          <el-table :data="uploadHistory" style="width: 100%" border>
            <el-table-column prop="name" label="报告名称" />
            <el-table-column prop="type" label="报告类型" width="120" />
            <el-table-column prop="uploadTime" label="上传时间" width="180" />
            <el-table-column prop="fileSize" label="文件大小" width="100" />
            <el-table-column label="操作" width="120" fixed="right">
              <template #default="scope">
                <el-button type="primary" size="small" @click="downloadFile(scope.row.id)">下载</el-button>
                <el-button size="small" @click="viewFile(scope.row.id)">查看</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const form = ref({
  name: '',
  type: '',
  description: ''
})

const reportForm = ref(null)
const fileList = ref([])

const uploadHistory = ref([
  {
    id: 1,
    name: '第一周周报',
    type: '周报',
    uploadTime: '2024-01-01 10:00:00',
    fileSize: '1.2 MB'
  },
  {
    id: 2,
    name: '1月份月报',
    type: '月报',
    uploadTime: '2024-02-01 14:30:00',
    fileSize: '2.5 MB'
  },
  {
    id: 3,
    name: '第一学期报告',
    type: '学期报告',
    uploadTime: '2024-01-15 09:15:00',
    fileSize: '3.8 MB'
  }
])

// 表单验证规则
const rules = {
  name: [
    { required: true, message: '请输入报告名称', trigger: 'blur' }
  ],
  type: [
    { required: true, message: '请选择报告类型', trigger: 'change' }
  ],
  file: [
    { required: true, message: '请选择要上传的文件', trigger: 'change' }
  ]
}

// 处理文件选择
const handleFileChange = (file, fileList) => {
  fileList.value = fileList
  form.value.file = file.raw
}

// 处理文件移除
const handleFileRemove = (file, fileList) => {
  fileList.value = fileList
  form.value.file = null
}

// 上传报告
const uploadReport = async () => {
  try {
    // 表单验证
    await reportForm.value.validate()
    
    if (fileList.value.length === 0) {
      ElMessage.error('请选择要上传的文件')
      return
    }

    console.log('上传报告:', form.value, form.value.file)
    // 这里可以调用API上传报告
    
    // 模拟上传成功
    const newHistory = {
      id: uploadHistory.value.length + 1,
      name: form.value.name,
      type: form.value.type,
      uploadTime: new Date().toLocaleString('zh-CN'),
      fileSize: `${(form.value.file.size / 1024 / 1024).toFixed(2)} MB`
    }
    uploadHistory.value.unshift(newHistory)
    
    // 重置表单
    resetForm()
    ElMessage.success('报告上传成功')
  } catch (error) {
    // 表单验证错误
    return
  }
}

// 重置表单
const resetForm = () => {
  form.value = {
    name: '',
    type: '',
    description: ''
  }
  fileList.value = []
}

// 下载文件
const downloadFile = (id) => {
  console.log('下载文件:', id)
  // 这里可以调用API下载文件
  ElMessage.info('文件下载功能开发中')
}

// 查看文件
const viewFile = (id) => {
  console.log('查看文件:', id)
  // 这里可以调用API查看文件
  ElMessage.info('文件查看功能开发中')
}
</script>

<style scoped lang="scss">
.report-upload {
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

    // 上传历史
    .upload-history {
      border-top: 1px solid #f0f0f0;
      padding-top: 24px;
      margin-top: 24px;

      h3 {
        font-size: 16px;
        font-weight: 600;
        color: #333;
        margin: 0 0 16px 0;
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .report-upload {
    .card-body {
      padding: 16px;

      .upload-history {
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