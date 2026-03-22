<template>
  <div class="report-upload">
    <div class="card">
      <div class="card-header">
        <h2>报告上传</h2>
      </div>
      <div class="card-body">
        <form @submit.prevent="uploadReport">
          <div class="form-item">
            <label for="reportName">报告名称</label>
            <input
              type="text"
              id="reportName"
              v-model="form.name"
              placeholder="请输入报告名称"
              required
            />
          </div>
          <div class="form-item">
            <label for="reportType">报告类型</label>
            <select id="reportType" v-model="form.type" required>
              <option value="">请选择</option>
              <option value="周报">周报</option>
              <option value="月报">月报</option>
              <option value="学期报告">学期报告</option>
              <option value="毕设报告">毕设报告</option>
            </select>
          </div>
          <div class="form-item">
            <label for="reportFile">上传文件</label>
            <div class="file-upload">
              <input
                type="file"
                id="reportFile"
                ref="fileInput"
                @change="handleFileChange"
                accept=".pdf,.doc,.docx,.txt"
                required
              />
              <div class="file-info" v-if="selectedFile">
                <span>{{ selectedFile.name }}</span>
                <button type="button" class="btn btn-error btn-sm" @click="removeFile">
                  移除
                </button>
              </div>
              <div class="file-placeholder" v-else>
                <i class="fas fa-cloud-upload-alt"></i>
                <span>点击或拖拽文件到此处上传</span>
                <p>支持 PDF、Word、TXT 格式</p>
              </div>
            </div>
          </div>
          <div class="form-item">
            <label for="reportDescription">报告描述</label>
            <textarea
              id="reportDescription"
              v-model="form.description"
              placeholder="请输入报告描述"
              rows="4"
            ></textarea>
          </div>
          <div class="form-buttons">
            <button type="button" class="btn btn-outline" @click="resetForm">
              重置
            </button>
            <button type="submit" class="btn btn-primary" :disabled="!selectedFile">
              上传报告
            </button>
          </div>
        </form>

        <!-- 上传历史 -->
        <div class="upload-history">
          <h3>上传历史</h3>
          <table class="table">
            <thead>
              <tr>
                <th>报告名称</th>
                <th>报告类型</th>
                <th>上传时间</th>
                <th>文件大小</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="history in uploadHistory" :key="history.id">
                <td>{{ history.name }}</td>
                <td>{{ history.type }}</td>
                <td>{{ history.uploadTime }}</td>
                <td>{{ history.fileSize }}</td>
                <td>
                  <button class="btn btn-primary btn-sm" @click="downloadFile(history.id)">
                    下载
                  </button>
                  <button class="btn btn-outline btn-sm ml-1" @click="viewFile(history.id)">
                    查看
                  </button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const form = ref({
  name: '',
  type: '',
  description: ''
})

const selectedFile = ref(null)
const fileInput = ref(null)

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

// 处理文件选择
const handleFileChange = (event) => {
  selectedFile.value = event.target.files[0]
}

// 移除文件
const removeFile = () => {
  selectedFile.value = null
  if (fileInput.value) {
    fileInput.value.value = ''
  }
}

// 上传报告
const uploadReport = () => {
  if (!selectedFile.value) {
    alert('请选择要上传的文件')
    return
  }

  console.log('上传报告:', form.value, selectedFile.value)
  // 这里可以调用API上传报告
  
  // 模拟上传成功
  const newHistory = {
    id: uploadHistory.value.length + 1,
    name: form.value.name,
    type: form.value.type,
    uploadTime: new Date().toLocaleString('zh-CN'),
    fileSize: `${(selectedFile.value.size / 1024 / 1024).toFixed(2)} MB`
  }
  uploadHistory.value.unshift(newHistory)
  
  // 重置表单
  resetForm()
  alert('报告上传成功')
}

// 重置表单
const resetForm = () => {
  form.value = {
    name: '',
    type: '',
    description: ''
  }
  removeFile()
}

// 下载文件
const downloadFile = (id) => {
  console.log('下载文件:', id)
  // 这里可以调用API下载文件
  alert('文件下载功能开发中')
}

// 查看文件
const viewFile = (id) => {
  console.log('查看文件:', id)
  // 这里可以调用API查看文件
  alert('文件查看功能开发中')
}
</script>

<style scoped lang="scss">
.report-upload {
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

      .form-item {
        margin-bottom: 16px;

        label {
          display: block;
          margin-bottom: 8px;
          font-size: 14px;
          font-weight: 500;
          color: #333;
        }

        input,
        select,
        textarea {
          width: 100%;
          padding: 8px 12px;
          border: 1px solid #e8e8e8;
          border-radius: 4px;
          font-size: 14px;
          transition: all 0.3s ease;

          &:focus {
            outline: none;
            border-color: #1890FF;
            box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
          }
        }

        textarea {
          resize: vertical;
        }

        // 文件上传
        .file-upload {
          position: relative;
          border: 2px dashed #e8e8e8;
          border-radius: 4px;
          padding: 32px;
          text-align: center;
          transition: all 0.3s ease;

          &:hover {
            border-color: #1890FF;
          }

          input[type="file"] {
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            opacity: 0;
            cursor: pointer;
          }

          .file-info {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 8px 12px;
            background-color: #f5f5f5;
            border-radius: 4px;
          }

          .file-placeholder {
            display: flex;
            flex-direction: column;
            align-items: center;

            i {
              font-size: 48px;
              color: #999;
              margin-bottom: 16px;
            }

            span {
              font-size: 14px;
              color: #666;
              margin-bottom: 8px;
            }

            p {
              font-size: 12px;
              color: #999;
              margin: 0;
            }
          }
        }
      }

      .form-buttons {
        display: flex;
        justify-content: flex-end;
        margin-top: 24px;
        margin-bottom: 32px;

        button {
          margin-left: 8px;

          &:first-child {
            margin-left: 0;
          }
        }
      }

      // 上传历史
      .upload-history {
        border-top: 1px solid #f0f0f0;
        padding-top: 24px;

        h3 {
          font-size: 16px;
          font-weight: 600;
          color: #333;
          margin: 0 0 16px 0;
        }

        .table {
          width: 100%;
          border-collapse: collapse;

          th,
          td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #f0f0f0;
          }

          th {
            font-weight: 500;
            background-color: #fafafa;
            color: #333;
          }

          tr:hover {
            background-color: #f5f5f5;
          }

          .btn-sm {
            padding: 4px 8px;
            font-size: 12px;
          }
        }
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .report-upload {
    .card {
      .card-body {
        .form-item {
          .file-upload {
            padding: 24px;

            .file-placeholder {
              i {
                font-size: 32px;
                margin-bottom: 12px;
              }
            }
          }
        }

        .upload-history {
          .table {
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
}
</style>