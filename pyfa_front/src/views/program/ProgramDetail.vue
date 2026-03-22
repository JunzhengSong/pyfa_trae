<template>
  <div class="program-detail">
    <el-card shadow="hover">
      <template #header>
        <div class="card-header">
          <h2>培养方案详情</h2>
          <div class="header-actions">
            <el-button type="primary" @click="downloadProgram">
              <el-icon><i class="el-icon-download"></i></el-icon> 下载方案
            </el-button>
            <el-button @click="printProgram">
              <el-icon><i class="el-icon-printer"></i></el-icon> 打印方案
            </el-button>
          </div>
        </div>
      </template>
      <div class="card-body">
        <div class="program-info">
          <div class="info-section">
            <h3>基本信息</h3>
            <el-descriptions border :column="3">
              <el-descriptions-item label="方案ID">{{ program.id }}</el-descriptions-item>
              <el-descriptions-item label="学生ID">{{ program.studentId }}</el-descriptions-item>
              <el-descriptions-item label="学生姓名">{{ program.studentName }}</el-descriptions-item>
              <el-descriptions-item label="专业">{{ program.major }}</el-descriptions-item>
              <el-descriptions-item label="年级">{{ program.grade }}</el-descriptions-item>
              <el-descriptions-item label="生成日期">{{ program.generateDate }}</el-descriptions-item>
            </el-descriptions>
          </div>

          <div class="info-section">
            <h3>个性化分析</h3>
            <el-descriptions border :column="1">
              <el-descriptions-item label="兴趣爱好">{{ program.interests }}</el-descriptions-item>
              <el-descriptions-item label="职业目标">{{ program.careerGoals }}</el-descriptions-item>
            </el-descriptions>
          </div>

          <div class="info-section">
            <h3>推荐课程</h3>
            <div class="course-list">
              <el-card v-for="category in program.courseCategories" :key="category.name" shadow="hover" class="course-category">
                <template #header>
                  <h4>{{ category.name }}</h4>
                </template>
                <el-table :data="category.courses" style="width: 100%" border>
                  <el-table-column prop="name" label="课程名称" />
                  <el-table-column prop="credit" label="学分" width="80" />
                  <el-table-column prop="type" label="课程类型" width="100" />
                  <el-table-column prop="semester" label="学期" width="100" />
                </el-table>
              </el-card>
            </div>
          </div>

          <div class="info-section">
            <h3>学分统计</h3>
            <div class="credit-summary">
              <el-row :gutter="20">
                <el-col :span="6">
                  <el-statistic :value="program.totalCredits" label="总学分">
                    <template #suffix>
                      <span>学分</span>
                    </template>
                  </el-statistic>
                </el-col>
                <el-col :span="6">
                  <el-statistic :value="program.requiredCredits" label="必修课学分">
                    <template #suffix>
                      <span>学分</span>
                    </template>
                  </el-statistic>
                </el-col>
                <el-col :span="6">
                  <el-statistic :value="program.electiveCredits" label="选修课学分">
                    <template #suffix>
                      <span>学分</span>
                    </template>
                  </el-statistic>
                </el-col>
                <el-col :span="6">
                  <el-statistic :value="program.practicalCredits" label="实践课学分">
                    <template #suffix>
                      <span>学分</span>
                    </template>
                  </el-statistic>
                </el-col>
              </el-row>
            </div>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'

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
  ElMessage.info('培养方案下载功能开发中')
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

    .header-actions {
      display: flex;

      .el-button {
        margin-left: 8px;

        &:first-child {
          margin-left: 0;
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

        // 课程列表
        .course-list {
          .course-category {
            margin-bottom: 24px;

            h4 {
              font-size: 14px;
              font-weight: 600;
              color: #333;
              margin: 0;
            }
          }
        }

        // 学分统计
        .credit-summary {
          margin-top: 16px;
        }
      }
    }
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .program-detail {
    .card-body {
      padding: 16px;

      .program-info {
        .info-section {
          .el-descriptions {
            :deep(.el-descriptions__item) {
              font-size: 12px;
            }
          }

          .course-list {
            .course-category {
              .el-table {
                th,
                td {
                  padding: 8px;
                  font-size: 12px;
                }
              }
            }
          }

          .credit-summary {
            .el-row {
              .el-col {
                :deep(.el-statistic__content) {
                  font-size: 16px;
                }
                :deep(.el-statistic__label) {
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
</style>