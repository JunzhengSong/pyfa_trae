<template>
  <div class="program-generate">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>生成培养方案</h2>
        </div>
      </template>
      <div class="card-body">
        <el-form :model="form" :rules="rules" ref="programForm" label-width="80px">
          <el-form-item label="学生ID" prop="studentId">
            <el-input v-model="form.studentId" placeholder="请输入学生ID" />
          </el-form-item>
          <el-form-item label="学生姓名" prop="studentName">
            <el-input v-model="form.studentName" placeholder="请输入学生姓名" />
          </el-form-item>
          <el-form-item label="专业" prop="major">
            <el-select v-model="form.major" placeholder="请选择">
              <el-option label="请选择" value="" />
              <el-option label="计算机科学与技术" value="计算机科学与技术" />
              <el-option label="软件工程" value="软件工程" />
              <el-option label="电子信息工程" value="电子信息工程" />
              <el-option label="数据科学与大数据技术" value="数据科学与大数据技术" />
            </el-select>
          </el-form-item>
          <el-form-item label="年级" prop="grade">
            <el-input v-model="form.grade" placeholder="请输入年级" />
          </el-form-item>
          <el-form-item label="兴趣爱好" prop="interests">
            <el-input
              v-model="form.interests"
              type="textarea"
              placeholder="请输入兴趣爱好"
              :rows="4"
            />
          </el-form-item>
          <el-form-item label="职业目标" prop="careerGoals">
            <el-input
              v-model="form.careerGoals"
              type="textarea"
              placeholder="请输入职业目标"
              :rows="4"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="generateProgram">生成培养方案</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>

        <!-- 生成结果 -->
        <div class="generate-result" v-if="result">
          <h3>生成结果</h3>
          <el-card class="result-card" shadow="hover">
            <template #header>
              <div class="result-header">
                <h4>{{ result.studentName }}的个性化培养方案</h4>
                <span class="result-date">{{ result.generateDate }}</span>
              </div>
            </template>
            <div class="result-content">
              <div class="result-section">
                <h5>基本信息</h5>
                <el-descriptions border :column="1">
                  <el-descriptions-item label="学生ID">{{ result.studentId }}</el-descriptions-item>
                  <el-descriptions-item label="姓名">{{ result.studentName }}</el-descriptions-item>
                  <el-descriptions-item label="专业">{{ result.major }}</el-descriptions-item>
                  <el-descriptions-item label="年级">{{ result.grade }}</el-descriptions-item>
                </el-descriptions>
              </div>
              <div class="result-section">
                <h5>个性化分析</h5>
                <el-descriptions border :column="1">
                  <el-descriptions-item label="兴趣爱好">{{ result.interests }}</el-descriptions-item>
                  <el-descriptions-item label="职业目标">{{ result.careerGoals }}</el-descriptions-item>
                </el-descriptions>
              </div>
              <div class="result-section">
                <h5>推荐课程</h5>
                <el-table :data="result.recommendedCourses" style="width: 100%" border>
                  <el-table-column prop="name" label="课程名称" />
                  <el-table-column prop="credit" label="学分" width="80" />
                </el-table>
              </div>
              <div class="result-actions">
                <el-button type="primary" @click="downloadProgram">
                  <el-icon><i class="el-icon-download"></i></el-icon> 下载方案
                </el-button>
                <el-button @click="printProgram">
                  <el-icon><i class="el-icon-printer"></i></el-icon> 打印方案
                </el-button>
              </div>
            </div>
          </el-card>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const form = ref({
  studentId: '',
  studentName: '',
  major: '',
  grade: '',
  interests: '',
  careerGoals: ''
})

const programForm = ref(null)
const result = ref(null)

// 表单验证规则
const rules = {
  studentId: [
    { required: true, message: '请输入学生ID', trigger: 'blur' }
  ],
  studentName: [
    { required: true, message: '请输入学生姓名', trigger: 'blur' }
  ],
  major: [
    { required: true, message: '请选择专业', trigger: 'change' }
  ],
  grade: [
    { required: true, message: '请输入年级', trigger: 'blur' }
  ]
}

// 生成培养方案
const generateProgram = async () => {
  try {
    // 表单验证
    await programForm.value.validate()
    
    console.log('生成培养方案:', form.value)
    // 这里可以调用API生成培养方案
    
    // 模拟生成结果
    result.value = {
      studentId: form.value.studentId,
      studentName: form.value.studentName,
      major: form.value.major,
      grade: form.value.grade,
      interests: form.value.interests,
      careerGoals: form.value.careerGoals,
      generateDate: new Date().toLocaleString('zh-CN'),
      recommendedCourses: [
        { id: 1, name: '数据结构', credit: 4 },
        { id: 2, name: '算法设计与分析', credit: 4 },
        { id: 3, name: '人工智能导论', credit: 3 },
        { id: 4, name: '机器学习', credit: 3 },
        { id: 5, name: '深度学习', credit: 3 }
      ]
    }
    
    ElMessage.success('培养方案生成成功')
  } catch (error) {
    // 表单验证错误
    return
  }
}

// 重置表单
const resetForm = () => {
  form.value = {
    studentId: '',
    studentName: '',
    major: '',
    grade: '',
    interests: '',
    careerGoals: ''
  }
  result.value = null
}

// 下载培养方案
const downloadProgram = () => {
  console.log('下载培养方案')
  // 这里可以调用API下载培养方案
  ElMessage.info('培养方案下载功能开发中')
}

// 打印培养方案
const printProgram = () => {
  console.log('打印培养方案')
  window.print()
}
</script>

<style scoped lang="scss">
.program-generate {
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

    // 生成结果
    .generate-result {
      border-top: 1px solid #f0f0f0;
      padding-top: 24px;
      margin-top: 24px;

      h3 {
        font-size: 16px;
        font-weight: 600;
        color: #333;
        margin: 0 0 16px 0;
      }

      .result-card {
        .result-header {
          display: flex;
          justify-content: space-between;
          align-items: center;

          h4 {
            font-size: 16px;
            font-weight: 600;
            color: #333;
            margin: 0;
          }

          .result-date {
            font-size: 14px;
            color: #666;
          }
        }

        .result-content {
          padding: 20px 0;

          .result-section {
            margin-bottom: 24px;

            h5 {
              font-size: 14px;
              font-weight: 600;
              color: #333;
              margin: 0 0 12px 0;
            }
          }

          .result-actions {
            display: flex;
            justify-content: flex-end;
            margin-top: 24px;

            .el-button {
              margin-left: 8px;

              &:first-child {
                margin-left: 0;
              }
            }
          }
        }
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .program-generate {
    .card-body {
      .generate-result {
        .result-card {
          .result-header {
            flex-direction: column;
            align-items: flex-start;

            .result-date {
              margin-top: 8px;
            }
          }

          .result-content {
            padding: 16px 0;

            .result-actions {
              flex-direction: column;

              .el-button {
                margin-left: 0;
                margin-top: 8px;

                &:first-child {
                  margin-top: 0;
                }
              }
            }
          }
        }
      }
    }
  }
}
</style>