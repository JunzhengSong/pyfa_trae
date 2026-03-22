<template>
  <div class="program-detail">
    <div class="card">
      <div class="card-header">
        <h2>培养方案详情</h2>
        <div class="header-actions">
          <button class="btn btn-primary" @click="downloadProgram">
            <i class="fas fa-download"></i> 下载方案
          </button>
          <button class="btn btn-outline ml-1" @click="printProgram">
            <i class="fas fa-print"></i> 打印方案
          </button>
        </div>
      </div>
      <div class="card-body">
        <div class="program-info">
          <div class="info-section">
            <h3>基本信息</h3>
            <div class="info-grid">
              <div class="info-item">
                <label>方案ID:</label>
                <span>{{ program.id }}</span>
              </div>
              <div class="info-item">
                <label>学生ID:</label>
                <span>{{ program.studentId }}</span>
              </div>
              <div class="info-item">
                <label>学生姓名:</label>
                <span>{{ program.studentName }}</span>
              </div>
              <div class="info-item">
                <label>专业:</label>
                <span>{{ program.major }}</span>
              </div>
              <div class="info-item">
                <label>年级:</label>
                <span>{{ program.grade }}</span>
              </div>
              <div class="info-item">
                <label>生成日期:</label>
                <span>{{ program.generateDate }}</span>
              </div>
            </div>
          </div>

          <div class="info-section">
            <h3>个性化分析</h3>
            <div class="analysis-content">
              <div class="analysis-item">
                <label>兴趣爱好:</label>
                <p>{{ program.interests }}</p>
              </div>
              <div class="analysis-item">
                <label>职业目标:</label>
                <p>{{ program.careerGoals }}</p>
              </div>
            </div>
          </div>

          <div class="info-section">
            <h3>推荐课程</h3>
            <div class="course-list">
              <div class="course-category" v-for="category in program.courseCategories" :key="category.name">
                <h4>{{ category.name }}</h4>
                <table class="table">
                  <thead>
                    <tr>
                      <th>课程名称</th>
                      <th>学分</th>
                      <th>课程类型</th>
                      <th>学期</th>
                    </tr>
                  </thead>
                  <tbody>
                    <tr v-for="course in category.courses" :key="course.id">
                      <td>{{ course.name }}</td>
                      <td>{{ course.credit }}</td>
                      <td>{{ course.type }}</td>
                      <td>{{ course.semester }}</td>
                    </tr>
                  </tbody>
                </table>
              </div>
            </div>
          </div>

          <div class="info-section">
            <h3>学分统计</h3>
            <div class="credit-summary">
              <div class="credit-item">
                <label>总学分:</label>
                <span>{{ program.totalCredits }} 学分</span>
              </div>
              <div class="credit-item">
                <label>必修课学分:</label>
                <span>{{ program.requiredCredits }} 学分</span>
              </div>
              <div class="credit-item">
                <label>选修课学分:</label>
                <span>{{ program.electiveCredits }} 学分</span>
              </div>
              <div class="credit-item">
                <label>实践课学分:</label>
                <span>{{ program.practicalCredits }} 学分</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const programId = route.params.id

const program = ref({
  id: programId || '1',
  studentId: '20210001',
  studentName: '张三',
  major: '计算机科学与技术',
  grade: '2021',
  generateDate: '2024-01-01',
  interests: '人工智能、机器学习、数据分析',
  careerGoals: '成为人工智能工程师，专注于机器学习算法研发',
  totalCredits: 140,
  requiredCredits: 80,
  electiveCredits: 40,
  practicalCredits: 20,
  courseCategories: [
    {
      name: '公共基础课',
      courses: [
        { id: 1, name: '高等数学', credit: 5, type: '必修课', semester: '第1学期' },
        { id: 2, name: '大学英语', credit: 4, type: '必修课', semester: '第1-4学期' },
        { id: 3, name: '计算机基础', credit: 3, type: '必修课', semester: '第1学期' },
        { id: 4, name: '线性代数', credit: 3, type: '必修课', semester: '第2学期' }
      ]
    },
    {
      name: '专业核心课',
      courses: [
        { id: 5, name: '数据结构', credit: 4, type: '必修课', semester: '第3学期' },
        { id: 6, name: '算法设计与分析', credit: 4, type: '必修课', semester: '第4学期' },
        { id: 7, name: '操作系统', credit: 4, type: '必修课', semester: '第4学期' },
        { id: 8, name: '计算机网络', credit: 4, type: '必修课', semester: '第5学期' }
      ]
    },
    {
      name: '专业选修课',
      courses: [
        { id: 9, name: '人工智能导论', credit: 3, type: '选修课', semester: '第5学期' },
        { id: 10, name: '机器学习', credit: 3, type: '选修课', semester: '第6学期' },
        { id: 11, name: '深度学习', credit: 3, type: '选修课', semester: '第6学期' },
        { id: 12, name: '数据挖掘', credit: 3, type: '选修课', semester: '第7学期' }
      ]
    },
    {
      name: '实践课程',
      courses: [
        { id: 13, name: '程序设计实践', credit: 2, type: '实践课', semester: '第3学期' },
        { id: 14, name: '数据库课程设计', credit: 2, type: '实践课', semester: '第5学期' },
        { id: 15, name: '人工智能项目实践', credit: 3, type: '实践课', semester: '第7学期' },
        { id: 16, name: '毕业设计', credit: 10, type: '实践课', semester: '第8学期' }
      ]
    }
  ]
})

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

// 组件挂载时获取数据
onMounted(() => {
  // 这里可以从API获取培养方案详情
  console.log('ProgramDetail mounted, id:', programId)
})
</script>

<style scoped lang="scss">
.program-detail {
  width: 100%;

  .card {
    background-color: white;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    overflow: hidden;

    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 16px 20px;
      border-bottom: 1px solid #f0f0f0;

      h2 {
        font-size: 16px;
        font-weight: 600;
        color: #333;
        margin: 0;
      }

      .header-actions {
        display: flex;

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

    .card-body {
      padding: 20px;

      .program-info {
        .info-section {
          margin-bottom: 32px;

          h3 {
            font-size: 16px;
            font-weight: 600;
            color: #333;
            margin: 0 0 16px 0;
            padding-bottom: 8px;
            border-bottom: 1px solid #f0f0f0;
          }

          // 基本信息网格
          .info-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
            gap: 16px;

            .info-item {
              display: flex;
              flex-direction: column;

              label {
                font-size: 14px;
                font-weight: 500;
                color: #666;
                margin-bottom: 4px;
              }

              span {
                font-size: 14px;
                color: #333;
              }
            }
          }

          // 分析内容
          .analysis-content {
            .analysis-item {
              margin-bottom: 16px;

              label {
                font-size: 14px;
                font-weight: 500;
                color: #666;
                margin-bottom: 4px;
                display: block;
              }

              p {
                font-size: 14px;
                color: #333;
                margin: 0;
                line-height: 1.5;
              }
            }
          }

          // 课程列表
          .course-list {
            .course-category {
              margin-bottom: 24px;

              h4 {
                font-size: 14px;
                font-weight: 600;
                color: #333;
                margin: 0 0 12px 0;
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
              }
            }
          }

          // 学分统计
          .credit-summary {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
            gap: 16px;

            .credit-item {
              display: flex;
              flex-direction: column;
              padding: 16px;
              background-color: #fafafa;
              border-radius: 8px;

              label {
                font-size: 14px;
                font-weight: 500;
                color: #666;
                margin-bottom: 4px;
              }

              span {
                font-size: 16px;
                font-weight: 600;
                color: #1890FF;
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
  .program-detail {
    .card {
      .card-body {
        padding: 16px;

        .program-info {
          .info-section {
            .info-grid,
            .credit-summary {
              grid-template-columns: 1fr;
            }

            .course-list {
              .course-category {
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
    }
  }
}
</style>