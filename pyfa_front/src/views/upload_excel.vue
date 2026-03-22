<template>
  <div class="app-container">
    <upload-excel-component :on-success="handleSuccess" :before-upload="beforeUpload" />
    <el-table :data="tableData" border highlight-current-row style="width: 100%;margin-top:20px;">
      <el-table-column v-for="item of tableHeader" :key="item" :prop="item" :label="item" />
    </el-table>
    <el-button type="primary" @click="confirmUpload" >上传</el-button>
    <!-- 加个文本区域告知上传excel的格式 -->
  </div>
</template>

<script>
import UploadExcelComponent from '@/components/UploadExcel/index.vue'
import XLSX from 'xlsx'

export default {
  name: 'UploadExcel',
  components: { UploadExcelComponent },
  data() {
    return {
      tableData: [],
      tableHeader: []
    }
  },
  methods: {
    confirmUpload(){
      // 发送课程数组到后端
      this.$http.post('/api/course/addList', this.tableData)
  .then(response => {
    // 请求成功处理逻辑
    console.log('课程数组发送成功');
  })
  .catch(error => {
    // 请求错误处理逻辑
    console.error('课程数组发送失败', error);
  });
    },
    beforeUpload(file) {
      const isLt1M = file.size / 1024 / 1024 < 1

      if (isLt1M) {
        return true
      }

      this.$message({
        message: 'Please do not upload files larger than 1m in size.',
        type: 'warning'
      })
      return false
    },
    handleSuccess({ results, header }) {
      this.tableData = results
      this.tableHeader = header
      console.log(this.tableData)
    }
  }
}
</script>