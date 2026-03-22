<template>
  <div class="course-upload">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>上传课程</h2>
        </div>
      </template>
      <div class="card-body">
        <div class="upload-section">
          <el-upload
            class="upload-area"
            ref="uploadRef"
            action="#"
            :auto-upload="false"
            :on-change="handleFileChange"
            :limit="1"
            :file-list="fileList"
            accept=".xlsx,.xls"
            drag
          >
            <el-icon class="el-icon--upload"><i class="el-icon-upload2"></i></el-icon>
            <div class="el-upload__text">点击或拖拽文件到此处上传</div>
            <template #tip>
              <div class="el-upload__tip">支持 .xlsx, .xls 格式</div>
            </template>
          </el-upload>
          <div class="upload-buttons">
            <el-button type="primary" @click="uploadFile" :disabled="fileList.length === 0">
              上传
            </el-button>
            <el-button @click="resetUpload">
              重置
            </el-button>
          </div>
        </div>
        <div class="template-section">
          <h3>下载模板</h3>
          <p>请按照模板格式填写课程信息后上传</p>
          <el-button type="default" @click="downloadTemplate">
            <el-icon><i class="el-icon-download"></i></el-icon> 下载模板
          </el-button>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const uploadRef = ref(null)
const fileList = ref([])

// 处理文件选择
const handleFileChange = (file, fileList) => {
  fileList.value = fileList
}

// 上传文件
const uploadFile = () => {
  if (fileList.value.length === 0) return
  
  const file = fileList.value[0]
  console.log('上传文件:', file)
  // 这里可以调用API上传文件
  ElMessage.success('文件上传成功')
}

// 重置上传
const resetUpload = () => {
  fileList.value = []
}

// 下载模板
const downloadTemplate = () => {
  console.log('下载模板')
  // 这里可以调用API下载模板
  ElMessage.info('模板下载功能开发中')
}
</script>

<style scoped lang="scss">
.course-upload {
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

    // 上传区域
    .upload-section {
      margin-bottom: 32px;
      padding: 0 20px;

      .upload-area {
        margin-bottom: 16px;
      }

      .upload-buttons {
        display: flex;
        justify-content: flex-start;

        button {
          margin-right: 8px;

          &:last-child {
            margin-right: 0;
          }
        }
      }
    }

    // 模板下载
    .template-section {
      padding: 0 20px;

      h3 {
        font-size: 14px;
        font-weight: 500;
        color: #333;
        margin: 0 0 8px;
      }

      p {
        font-size: 14px;
        color: #666;
        margin: 0 0 16px;
      }
    }
  }
}
</style>