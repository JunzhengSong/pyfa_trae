<template>
  <div class="program-generate">
    <div class="card">
      <div class="card-header">
        <h2>生成培养方案</h2>
      </div>
      <div class="card-body">
        <form @submit.prevent="generateProgram">
          <div class="form-item">
            <label for="studentId">学生ID</label>
            <input
              type="text"
              id="studentId"
              v-model="form.studentId"
              placeholder="请输入学生ID"
              required
            />
          </div>
          <div class="form-item">
            <label for="studentName">学生姓名</label>
            <input
              type="text"
              id="studentName"
              v-model="form.studentName"
              placeholder="请输入学生姓名"
              required
            />
          </div>
          <div class="form-item">
            <label for="major">专业</label>
            <select id="major" v-model="form.major" required>
              <option value="">请选择</option>
              <option value="计算机科学与技术">计算机科学与技术</option>
              <option value="软件工程">软件工程</option>
              <option value="电子信息工程">电子信息工程</option>
              <option value="数据科学与大数据技术">数据科学与大数据技术</option>
            </select>
          </div>
          <div class="form-item">
            <label for="grade">年级</label>
            <input
              type="text"
              id="grade"
              v-model="form.grade"
              placeholder="请输入年级"
              required
            />
          </div>
          <div class="form-item">
            <label for="interests">兴趣爱好</label>
            <textarea
              id="interests"
              v-model="form.interests"
              placeholder="请输入兴趣爱好"
              rows="4"
            ></textarea>
          </div>
          <div class="form-item">
            <label for="careerGoals">职业目标</label>
            <textarea
              id="careerGoals"
              v-model="form.careerGoals"
              placeholder="请输入职业目标"
              rows="4"
            ></textarea>
          </div>
          <div class="form-buttons">
            <button type="button" class="btn btn-outline" @click="resetForm">
              重置
            </button>
            <button type="submit" class="btn btn-primary">
              生成培养方案
            </button>
          </div>
        </form>

        <!-- 生成结果 -->
        <div class="generate-result" v-if="result">
          <h3>生成结果</h3>
          <div class="result-card">
            <div class="result-header">
              <h4>{{ result.studentName }}的个性化培养方案</h4>
              <span class="result-date">{{ result.generateDate }}</span>
            </div>
            <div class="result-content">
              <div class="result-section">
                <h5>基本信息</h5>
                <p><strong>学生ID:</strong> {{ result.studentId }}</p>
                <p><strong>姓名:</strong> {{ result.studentName }}</p>
                <p><strong>专业:</strong> {{ result.major }}</p>
                <p><strong>年级:</strong> {{ result.grade }}</p>
              </div>
              <div class="result-section">
                <h5>个性化分析</h5>
                <p><strong>兴趣爱好:</strong> {{ result.interests }}</p>
                <p><strong>职业目标:</strong> {{ result.careerGoals }}</p>
              </div>
              <div class="result-section">
                <h5>推荐课程</h5>
                <ul class="course-list">
                  <li v-for="course in result.recommendedCourses" :key="course.id">
                    {{ course.name }} ({{ course.credit }}学分)
                  </li>
                </ul>
              </div>
              <div class="result-actions">
                <button class="btn btn-primary" @click="downloadProgram">
                  <i class="fas fa-download"></i> 下载方案
                </button>
                <button class="btn btn-outline ml-1" @click="printProgram">
                  <i class="fas fa-print"></i> 打印方案
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const form = ref({
  studentId: '',
  studentName: '',
  major: '',
  grade: '',
  interests: '',
  careerGoals: ''
})

const result = ref(null)

// 生成培养方案
const generateProgram = () => {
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
  
  alert('培养方案生成成功')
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
  alert('培养方案下载功能开发中')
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

      // 生成结果
      .generate-result {
        border-top: 1px solid #f0f0f0;
        padding-top: 24px;

        h3 {
          font-size: 16px;
          font-weight: 600;
          color: #333;
          margin: 0 0 16px 0;
        }

        .result-card {
          border: 1px solid #e8e8e8;
          border-radius: 8px;
          overflow: hidden;

          .result-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 16px 20px;
            background-color: #fafafa;
            border-bottom: 1px solid #e8e8e8;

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
            padding: 20px;

            .result-section {
              margin-bottom: 24px;

              h5 {
                font-size: 14px;
                font-weight: 600;
                color: #333;
                margin: 0 0 12px 0;
              }

              p {
                margin: 4px 0;
                font-size: 14px;
                color: #666;
              }

              .course-list {
                list-style: none;
                margin: 0;
                padding: 0;

                li {
                  padding: 8px 0;
                  border-bottom: 1px solid #f0f0f0;
                  font-size: 14px;
                  color: #333;

                  &:last-child {
                    border-bottom: none;
                  }
                }
              }
            }

            .result-actions {
              display: flex;
              justify-content: flex-end;
              margin-top: 24px;

              button {
                display: flex;
                align-items: center;
                margin-left: 8px;

                &:first-child {
                  margin-left: 0;
                }

                i {
                  margin-right: 8px;
                }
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
    .card {
      .card-body {
        .form-item {
          margin-bottom: 12px;
        }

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
              padding: 16px;

              .result-actions {
                flex-direction: column;

                button {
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
}
</style>