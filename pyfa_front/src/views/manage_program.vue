<template>
  <div class="root">
    <div class="pro_area_1">
      <el-input class="pro_input" style="width: 800px" placeholder="输入学生学号以查询培养方案" v-model="input" clearable>
      </el-input>
      <el-button type="primary" @click="searchPyfa" class="pro_input_search_button">搜索</el-button>
      <el-button type="primary" @click="createPyfa" class="pro_input_search_button">新建培养方案</el-button>
    </div>
    <div id="pdf" ref="myDiv">
      <div class="table_area">
        <div class="pro_area_2">
          <el-table :data="stu_info" border style="width: 1171px">
            <el-table-column prop="stu_name" label="学生姓名" width="292">
            </el-table-column>
            <el-table-column prop="group" label="所在团队" width="292">
            </el-table-column>
            <el-table-column prop="major" label="出口专业" width="294">
            </el-table-column>
            <el-table-column prop="supervisor" label="责任导师" width="292">
            </el-table-column>
          </el-table>
        </div>
        <div class="pro_area_3">
          <el-table :data="pyfa" :sortable="true" border style="width: 1171px">
            <el-table-column prop="classification" label="课程类型" sortable :sort-method="sortClassification"
              width="110"></el-table-column>
            <el-table-column prop="code" label="课程编号" width="90"></el-table-column>
            <el-table-column prop="courseName" label="课程名称" width="180"></el-table-column>
            <el-table-column prop="crs" label="学分" width="50"></el-table-column>
            <el-table-column prop="hrs" label="课内总学时" width="100"></el-table-column>
            <el-table-column prop="lec" label="讲课" width="70" v-if="showSemesters"></el-table-column>
            <el-table-column prop="lab" label="课内实验" width="90" v-if="showSemesters"></el-table-column>
            <el-table-column prop="lab_res" label="实验/科研实践" width="70" v-if="showSemesters"></el-table-column>
            <el-table-column prop="dis" label="研讨" width="70" v-if="showSemesters"></el-table-column>
            <el-table-column prop="exp" label="素质拓展" width="90" v-if="showSemesters"></el-table-column>
            <el-table-column prop="prerequisite_courses" label="先修课程" width="100"></el-table-column>
            <el-table-column prop="school" label="课程开设院系" width="120"></el-table-column>
            <el-table-column prop="module" label="所属模块" width="100"></el-table-column>
            <el-table-column prop="type" label="课程性质" width="100"></el-table-column>
            <el-table-column prop="campus" label="上课校区" width="100"></el-table-column>
            <el-table-column prop="crs1" label="学期1" width="50" v-if="showSemesters"></el-table-column>
            <el-table-column prop="crs2" label="学期2" width="50" v-if="showSemesters"></el-table-column>
            <el-table-column prop="crs3" label="学期3" width="50" v-if="showSemesters"></el-table-column>
            <el-table-column prop="crs4" label="学期4" width="50" v-if="showSemesters"></el-table-column>
            <el-table-column prop="crs5" label="学期5" width="50" v-if="showSemesters"></el-table-column>
            <el-table-column prop="crs6" label="学期6" width="50" v-if="showSemesters"></el-table-column>
            <el-table-column prop="crs7" label="学期7" width="50" v-if="showSemesters"></el-table-column>
            <el-table-column prop="crs8" label="学期8" width="50" v-if="showSemesters"></el-table-column>
            <el-table-column>
              <template slot-scope="scope">
                <el-button @click="showSemesters = !showSemesters">
                  {{ showSemesters ? '缩略' : '详细' }}
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <div class="pro_area_4">
          教学计划表分类统计
        </div>
        <div class="pro_area_5">
          <el-table ref="staTable" :data="statistics" border style="width: 1171px">
            <el-table-column prop="sum_sort" label="统计课程类别" width="100">
            </el-table-column>
            <el-table-column prop="general_education_courses_1" label="通识教育课程（必修）" width="100">
            </el-table-column>
            <el-table-column prop="general_education_courses_2" label="通识教育课程（选修）" width="100">
            </el-table-column>
            <el-table-column prop="mathematical_basis_1" label="数理基础（必修）" width="100">
            </el-table-column>
            <el-table-column prop="mathematical_basis_2" label="数理基础（选修）" width="100">
            </el-table-column>
            <el-table-column prop="subject_basis" label="学科基础" width="100">
            </el-table-column>
            <el-table-column prop="main_course" label="主干课" width="90">
            </el-table-column>
            <el-table-column prop="elective_course" label="选修课" width="90">
            </el-table-column>
            <el-table-column prop="practice" label="实践环节" width="100">
            </el-table-column>
            <!-- <el-table-column prop="practice_2" label="实践选修" width="100">
            </el-table-column>没告诉哪门课是必修还是选修 -->
            <el-table-column prop="innovation_entrepreneurship" label="创新创业自主学分" width="100">
            </el-table-column>
            <el-table-column prop="total" label="学分总计" width="90">
            </el-table-column>
          </el-table>
        </div>
      </div>
      <div class="createPyfaDialog">
        <el-dialog :visible.sync="centerDialogVisiblePyfa" title="新建培养方案" width="50%" align-center>
          <el-row>
            <el-col :span="18">
              <el-input class="dialog_input" placeholder="查询学生信息" v-model="input_student" clearable></el-input>
            </el-col>
            <el-col :span="6">
              <el-button type="primary" @click="searchStudent" class="input_search_button2" style="margin-left: 10px;">搜索</el-button>
            </el-col>
          </el-row>
          <el-table ref="studentTable" :data="studentList" border style="width: 100%;margin-top: 10px;">
            <el-table-column prop="name" label="姓名" width="110"></el-table-column>
            <el-table-column prop="number" label="学号" width="90"></el-table-column>
            <el-table-column prop="clazz" label="班级" width="180"></el-table-column>
            <el-table-column prop="major" label="专业" width="50"></el-table-column>
            <el-table-column prop="team" label="所在团队" width="100"></el-table-column>
            <el-table-column prop="supervisor" label="责任导师" width="100"></el-table-column>

            <el-table-column label="操作" align="center" width="150">
    <template slot-scope="scope">
      <el-button type="success" @click="chooseStudent(scope.row)" :class="{ 'selected-button': scope.row.selected }">
        {{ scope.row.selected ? '已选中' : '选择' }}
      </el-button>
    </template>
  </el-table-column>

          </el-table>
          <template #footer>
            <span class="dialog-footer">
              <el-button @click="cancelCreate()">Cancel</el-button>
              <el-button type="primary" @click="confirmCreate()">Confirm</el-button>
            </span>
          </template>
        </el-dialog>
      </div>
      <!-- <el-button @click="printTable" type="primary">导出</el-button>
      <button @click="saveAsImage">保存为图片</button> -->
    </div>
    <!-- <div class=pro_area_6>
      <el-button @click="save" type="success">保存</el-button>

      <el-button @click="printWindow" type="primary">打印</el-button>
      <el-button @click="deletePyfa" type="danger">删除该培养方案</el-button>
    </div> -->
    <div class="pro_area_6">
  <el-button @click="handleSave" type="success">检查</el-button>
  <el-button @click="handlePrint" type="primary">打印</el-button>
  <el-button @click="handleDelete" type="danger">删除该培养方案</el-button>
</div>

  </div>
</template>

<script>
import html2canvas from "html2canvas";
import canvas2image from "canvas2image";
import { saveAs } from "file-saver";
import jsPDF from 'jspdf';
import { MessageBox } from 'element-ui';
import { Row } from 'element-ui';
import { mapActions } from 'vuex'
import { mapState } from 'vuex';
import { mapGetters } from 'vuex'
export default {

  data() {
    return {
      //表格的data属性需要的都是array，所以会一直报 data expected array but got string 的错误
      showSemesters: false,
      centerDialogVisiblePyfa: false,
      input: '',
      input_student: '',
      stu_info: [
        {
          stu_name: '',
          team: '',
          major: '',
          supervisor: '',
          id:'',
          number:''
        }],
      student: {

      },
      program: {},//用于接收整个培养方案的response
      pyfa: [],
      pyfa_id: '',
      statistics: [//数组接收的bug吗？
        {
          sum_sort: '学分',
          general_education_courses_1: 0,
          general_education_courses_2: 0,
          mathematical_basis_1: 0,
          mathematical_basis_2: 0,
          subject_basis: 0,
          main_course: 0,
          elective_course: 0,
          practice: 0,
          innovation_entrepreneurship: 0,
          total: 0
        }
      ],
      // 这里的数据只能是数组，那么怎么把reponse切割出来
      course: {
        id: '',
        classification: '',
        code: '',
        courseName: '',
        crs: '',
        hrs: '',
        lec: '',
        lab: '',
        lab_res: '',
        dis: '',
        exp: '',
        prerequisite_courses: '',
        crs1: '',
        crs2: '',
        crs3: '',
        crs4: '',
        crs5: '',
        crs6: '',
        crs7: '',
        crs8: '',
        school: '',
        type: '',
        campus: ''
      },
      studentList: [],

      student: {
        number: '',
        name: '',
        clazz: '',
        major: '',
        team: '',
        supervisor: ''
      }
    }
  },
  methods: {
    handleSave() {
    if (!this.stu_info[0].id) {
      this.$message.error('当前没有选择培养方案')
    } else {
      // 执行保存操作的逻辑
      this.save()
    }
  },
  handlePrint() {
    if (!this.stu_info[0].id) {
      this.$message.error('当前没有选择培养方案')
    } else {
      // 执行打印操作的逻辑
      this.printWindow()
    }
  },
  handleDelete() {
    if (!this.stu_info[0].id) {
      this.$message.error('当前没有选择培养方案')
    } else {
      // 弹出删除警告
      this.$confirm('确认删除该培养方案？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      // 点击确认执行删除操作的逻辑
      this.deletePyfa()
    }).catch(() => {
      // 点击取消不进行任何操作
    })
    }



    
  },
    printWindow() {

      // 在按钮的点击事件处理程序中
      // window.open('/print', '_blank');
      this.$router.push("/print")
    },
    ...mapActions(['saveSearchResult']),
    sortClassification(a, b) {
      const order = { '通识教育课程': 1, '数理基础课': 2, '学科基础': 3, '以研代学': 4, '主干课': 5, '选修课': 6, '创新创业': 7, '实践环节': 8 };
      return order[a.classification] - order[b.classification];
    },
    save() {



      console.log("保存时的培养发id为？")
      console.log(this.pyfa_id)
      if (this.pyfa_id === null) {
        console.log("当前没有选中培养方案！")
      }
      this.$http.put('/api/program/save', {
        id: this.pyfa_id
      }).then(response => {
        // 请求成功
        MessageBox.alert('', '提示', {
          message: response.data.data.replace(/\n/g, '<br>'), // 将换行符转换为<br>标签
          confirmButtonText: '确定',
          dangerouslyUseHTMLString: true // 使用HTML字符串，以便将<br>标签渲染为换行
        });
        console.log(response.data)
      }).catch(error => {
        // 请求失败
        MessageBox.alert(error.message, '提示', {
          confirmButtonText: '确定',
        });
        console.log(error);
      });

    },
    saveAsImage() {
      const myDiv = this.$refs.myDiv;
      html2canvas(myDiv).then(canvas => {
        const imgData = canvas2image.convertToPNG(canvas);
        const imgBlob = canvas2image.convertToBlob(imgData);
        const imgFile = new File([imgBlob], "myImage.png", { type: "image/png" });
        saveAs(imgFile);
      });
    },
    printTable() {
      window.print();
    },
    exportPDF() {
      // 获取需要导出的HTML元素
      const element = document.getElementById('pdf');

      // 使用html2canvas将HTML元素转换为canvas
      html2canvas(element).then(canvas => {
        // 创建一个新的jsPDF对象
        const pdf = new jsPDF('p', 'pt', 'a4');

        // 将canvas转换为图像并添加到PDF
        const imgData = canvas.toDataURL('image/png');
        pdf.addImage(imgData, 'PNG', 10, 10, 0, 0);

        // 下载PDF文件
        pdf.save('table.pdf');
      })
    },
    deletePyfa() {

    },
    btnClick() {
      this.$nextTick(() => { this.getPdf(); })
    },
    createPyfa() {//点击添加课程打开dialog
      this.centerDialogVisiblePyfa = true;
    },
    chooseStudent(row) {
      this.student = Object.assign({}, row);
    },
    confirmCreate() {
      this.$http.post('/api/program/create', this.student).then(response => {
        // 触发 Vuex 中的 setPyfaList 方法
        this.$store.commit('setPyfaList', this.pyfa)
        //把stu_info也发过去、
        this.$store.commit('setStuInfo', this.stu_info)
        //把统计数据清空
        // 清空数组
this.$set(this, 'setStatistics', []);
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      });
      this.centerDialogVisiblePyfa = false;
    },
    cancelCreate() {
      this.centerDialogVisiblePyfa = false;
    },
    searchPyfa() {
      this.$http.get('/api/program/get', {
        params: {
          name: this.input,
        }
      }).then(response => {

        this.program = response.data;
        console.log("获取到的完整program为：")
        console.log(this.program)
        //console.log(response.data.data.name + "是什么？")
        this.stu_info[0].stu_name = response.data.data.name;
        this.stu_info[0].team = response.data.data.team;
        this.stu_info[0].major = response.data.data.major;
        this.stu_info[0].supervisor = response.data.data.supervisor;
        this.stu_info[0].id=response.data.data.id;
        this.stu_info[0].number=response.data.data.number;
        this.pyfa_id = response.data.data.id;
        //console.log("培养方案的id获取到了吗？")
        console.log(response.data.data.id)
        console.log(this.pyfa_id)

        //1.想让查询时，将培养方案的id保存到vuex，让所有的界面都能用这个培养方案的id对其进行操作
        //2.计算各类型科目的学分数展示在统计表里


        const classificationOrder = ['通识教育课程', '数理基础课', '学科基础', '以研代学', '主干课', '选修课', '创新创业', '实践环节'];
        const sortedCourses = response.data.data.courseList.sort((a, b) => {
          return classificationOrder.indexOf(a.classification) - classificationOrder.indexOf(b.classification);
        });
        this.pyfa = sortedCourses;
        // sortClassification();







        console.log("没有赋值之前的statistics为", this.statistics)
        //统计各类学分分数
        const courseList = response.data.data.courseList;
        this.statistics[0].general_education_courses_1 = courseList.reduce((acc, course) => {
          if (course.classification === '通识教育课程' && course.type === '必修') {
            return acc + parseFloat(course.crs);
          } else {
            return acc;
          }
        }, 0);
        this.statistics[0].general_education_courses_2 = courseList.reduce((acc, course) => {
          if (course.classification === '通识教育课程' && course.type === '选修') {
            return acc + parseFloat(course.crs);
          } else {
            return acc;
          }
        }, 0);
        this.statistics[0].mathematical_basis_1 = courseList.reduce((acc, course) => {
          if (course.classification === '数理基础课' && course.type === '必修') {
            return acc + parseFloat(course.crs);
          } else {
            return acc;
          }
        }, 0);
        this.statistics[0].mathematical_basis_2 = courseList.reduce((acc, course) => {
          if (course.classification === '数理基础课' && course.type === '限修') {
            return acc + parseFloat(course.crs);
          } else {
            return acc;
          }
        }, 0);
        this.statistics[0].subject_basis = courseList.reduce((acc, course) => {
          if (course.classification === '学科基础') {
            return acc + parseFloat(course.crs);
          } else {
            return acc;
          }
        }, 0);
        this.statistics[0].main_course = courseList.reduce((acc, course) => {
          if (course.classification === '主干课') {
            return acc + parseFloat(course.crs);
          } else {
            return acc;
          }
        }, 0);
        this.statistics[0].elective_course = courseList.reduce((acc, course) => {
          if (course.classification === '选修课') {
            return acc + parseFloat(course.crs);
          } else {
            return acc;
          }
        }, 0);
        this.statistics[0].innovation_entrepreneurship = courseList.reduce((acc, course) => {
          if (course.classification === '创新创业') {
            return acc + parseFloat(course.crs);
          } else {
            return acc;
          }
        }, 0);
        this.statistics[0].total = courseList.reduce((acc, course) => {
          return acc + parseFloat(course.crs);
        }, 0).toFixed(2);
        // console.log("赋值之后的", this.statistics)//this.statistics变成了一个奇怪的对象，表格并不能显示他的数据
        this.$refs.staTable.$forceUpdate()

        // 触发 Vuex 中的 setPyfaList 方法
        this.$store.commit('setPyfaList', this.pyfa)
        //把stu_info也发过去、
        this.$store.commit('setStuInfo', this.stu_info)
        //把统计数据也发过去
        this.$store.commit('setStatistics', this.statistics)

      }).catch(error => {
        console.log(error);
      });


    },
    //根据姓名查询学生
    searchStudent() {
      this.$http.get('/api/student/list', {
        params: {
          name: this.input_student,
        }
      }).then(response => {
        console.log(response.data)
        this.studentList = response.data.data;
      }).catch(error => {
        console.log(error);
      });
    }
  }

}
</script>

<style>
.pro_area_1 {
  display: flex;
  /*justify-content: space-between;*/
  align-items: center;
  padding-top: 10px;
}

.pro_input {
  display: flex;
  align-items: center;

  padding-left: 300px;
  padding-right: 10px;
}

.pro_input_search_button {
  display: flex;
  align-items: center;
  /* padding-top: 20px; */
  /*  为什么对于搜索按钮来说padding是边缘延申多远，而不是远离多远？*/
}

.pro_area_2 {
  align-items: center;
  padding-top: 30px;
  padding-left: 100px;
}

.pro_area_3 {
  align-items: center;
  padding-left: 100px;
}

.pro_area_4 {
  align-items: center;
  padding-top: 20px;
  padding-left: 600px;
}

.pro_area_5 {
  align-items: center;
  padding-top: 10px;
  padding-left: 100px;
  padding-bottom: 30px;
}
.input_search_button2{
  padding-left: 10px;
}
</style>