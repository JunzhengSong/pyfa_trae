<template>
  <div class="course-upload">
    <div class="card">
      <div class="card-header">
        <h2>上传课程</h2>
      </div>
      <div class="card-body">
        <div class="upload-section">
          <div class="upload-area">
            <input
              type="file"
              id="fileInput"
              ref="fileInput"
              accept=".xlsx,.xls"
              @change="handleFileChange"
              style="display: none"
            />
            <div class="upload-content" @click="triggerFileInput">
              <i class="fas fa-cloud-upload-alt"></i>
              <p>点击或拖拽文件到此处上传</p>
              <p class="hint">支持 .xlsx, .xls 格式</p>
            </div>
          </div>
          <div class="file-list" v-if="selectedFile">
            <div class="file-item">
              <i class="fas fa-file-excel"></i>
              <span>{{ selectedFile.name }}</span>
              <button class="btn btn-error btn-sm" @click="removeFile">
                <i class="fas fa-times"></i>
              </button>
            </div>
          </div>
          <div class="upload-buttons">
            <button class="btn btn-primary" @click="uploadFile" :disabled="!selectedFile">
              上传
            </button>
            <button class="btn btn-outline" @click="resetUpload">
              重置
            </button>
          </div>
        </div>
        <div class="template-section">
          <h3>下载模板</h3>
          <p>请按照模板格式填写课程信息后上传</p>
          <button class="btn btn-outline">
            <i class="fas fa-download"></i> 下载模板
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const fileInput = ref(null)
const selectedFile = ref(null)

// 触发文件选择
const triggerFileInput = () => {
  fileInput.value.click()
}

// 处理文件选择
const handleFileChange = (event) => {
  const file = event.target.files[0]
  if (file) {
    selectedFile.value = file
  }
}

// 移除文件
const removeFile = () => {
  selectedFile.value = null
  fileInput.value.value = ''
}

// 上传文件
const uploadFile = () => {
  if (!selectedFile.value) return
  
  console.log('上传文件:', selectedFile.value)
  // 这里可以调用API上传文件
  alert('文件上传成功')
}

// 重置上传
const resetUpload = () => {
  selectedFile.value = null
  fileInput.value.value = ''
}
</script>

<style scoped lang="scss">
.course-upload {
  width: 100%;

  .card {
    background-color: white;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    overflow: hidden;

    .card-header {
      padding: 16px 20px;
      border-bottom: 1px solid #f0f0f0;

      h2 {
        font-size: 16px;
        font-weight: 600;
        color: #333;
        margin: 0;
      }
    }

    .card-body {
      padding: 20px;

      // 上传区域
      .upload-section {
        margin-bottom: 32px;

        .upload-area {
          border: 2px dashed #e8e8e8;
          border-radius: 8px;
          padding: 48px 24px;
          text-align: center;
          cursor: pointer;
          transition: all 0.3s ease;

          &:hover {
            border-color: #1890FF;
            background-color: #f0f9ff;
          }

          .upload-content {
            i {
              font-size: 48px;
              color: #999;
              margin-bottom: 16px;
            }

            p {
              margin: 0 0 8px;
              color: #666;
              font-size: 14px;

              &.hint {
                font-size: 12px;
                color: #999;
              }
            }
          }
        }

        .file-list {
          margin: 16px 0;

          .file-item {
            display: flex;
            align-items: center;
            padding: 12px;
            background-color: #f5f5f5;
            border-radius: 4px;

            i {
              font-size: 20px;
              color: #52C41A;
              margin-right: 12px;
            }

            span {
              flex: 1;
              font-size: 14px;
              color: #333;
            }

            .btn-sm {
              padding: 4px 8px;
              font-size: 12px;
            }
          }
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

        button {
          display: flex;
          align-items: center;

          i {
            margin-right: 8px;
          }
        }
      }
    }
  }
}
</style>