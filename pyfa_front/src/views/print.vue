<template>
  <div class="root">
    <div id="pdf" ref="myDiv">
      <div class="table_area">
        <div class="print_area_2" >
          <el-table :data="stu_info" border>
            <el-table-column prop="stu_name" label="学生姓名" width="150">
            </el-table-column>
            <el-table-column prop="team" label="所在团队" width="200">
            </el-table-column>
            <el-table-column prop="major" label="出口专业" width="215">
            </el-table-column>
            <el-table-column prop="supervisor" label="责任导师" width="150">
            </el-table-column>
          </el-table>
        </div>

        <div class="print_area_3">
          <el-table :data="pyfa" class="main" header-row-class-name="my-header-class" border :row-style="{ height: '0' }"
            :cell-style="{ padding: '0' }"> 设置行高的
            <!-- </el-table> style="width: 610px"> -->
            <el-table-column prop="classification" label="课程类型" width="90"></el-table-column>
            <el-table-column prop="type" label="课程性质" width="40"></el-table-column>
            <el-table-column prop="code" label="课程编号" width="90"></el-table-column>
            <el-table-column prop="courseName" label="课程名称" width="215"></el-table-column>
            <el-table-column prop="crs" label="学分" width="40"></el-table-column>

            <el-table-column label="学期学分分配" align="center">
              <el-table-column prop="crs1" label="1" width="30"></el-table-column>
              <el-table-column prop="crs2" label="2" width="30"></el-table-column>
              <el-table-column prop="crs3" label="3" width="30"></el-table-column>
              <el-table-column prop="crs4" label="4" width="30"></el-table-column>
              <el-table-column prop="crs5" label="5" width="30"></el-table-column>
              <el-table-column prop="crs6" label="6" width="30"></el-table-column>
              <el-table-column prop="crs7" label="7" width="30"></el-table-column>
              <el-table-column prop="crs8" label="8" width="30"></el-table-column>
            </el-table-column>


          </el-table>
        </div>
        <!-- 分模块展示什么的算了，不好搞-->
        <div class="print_area_4">
          教学计划表分类统计
        </div>
        <div class="print_area_5">
          <el-table ref="staTable" :data="statistics2" border >
            <el-table-column prop="sum_sort" label="统计" width="50">
            </el-table-column>
            <el-table-column prop="general_education_courses_1" label="通识教育（必修）" width="140">
            </el-table-column>
            <el-table-column prop="general_education_courses_2" label="通识教育（选修）" width="140">
            </el-table-column>
            <el-table-column prop="mathematical_basis_1" label="数理基础（必修）" width="140">
            </el-table-column>
            <el-table-column prop="mathematical_basis_2" label="数理基础（选修）" width="140">
            </el-table-column>
            <el-table-column prop="subject_basis" label="学科基础" width="105">
            </el-table-column>
          </el-table>
        </div>
        <div class="print_area_6">
          <el-table ref="staTable" :data="statistics2" border >
            <el-table-column prop="sum_sort" label="统计" width="50">
            </el-table-column>
            <el-table-column prop="main_course" label="主干课" width="115">
            </el-table-column>
            <el-table-column prop="elective_course" label="选修课" width="115">
            </el-table-column>
            <el-table-column prop="practice" label="实践环节" width="135">
            </el-table-column>

            <el-table-column prop="innovation_entrepreneurship" label="创新创业自主学分" width="205">
            </el-table-column>
            <el-table-column prop="total" label="学分总计" width="95">
            </el-table-column>
          </el-table>
        </div>
      </div>
      <div class="printButtonDiv">
        <el-button @click="printTable" class="printButton" v-show="showButton" type="primary">导出</el-button>
      </div>
      
    </div>

  </div>
</template>


<script>


import { mapState } from 'vuex';
import { mapGetters } from 'vuex'
export default {
  computed: {
    ...mapGetters(['pyfaList']),
    ...mapGetters(['stuInfo']),
    ...mapGetters(['statistics'])
  },
  created() {
    function initInfo() {
      // console.log("触发了吗")

      // this.pyfa=this.pyfaList;
      // console.log("获取到stuInfo了吗？",this.stuInfo)
      // this.stu_info=this.stuInfo;
      // this.statistics2=this.statistics;
      //这里会未定义，获取不到
      // console.log(this.pyfa)
    }
    initInfo();
  },
  // computed: {
  //   pyfa() {
  //     return this.pyfaList
  //   },
  //   ...mapState({
  //     pyfa: state => state.searchResult
  //   })
  // },
  data() {
    return {
      showButton: true,
      stu_info: [
        {
          stu_name: '',
          team: '',
          major: '',
          supervisor: ''
        }],
      student: {

      },
      pyfa: [],
      // pyfa: [{
      //   id: '测试',
      //   classification: '通识教育课程',
      //   code: '12007800',
      //   courseName: '马克思主义基本原理',
      //   crs: '测试',
      //   hrs: '测试',
      //   lec: '测试',
      //   lab: '测试',
      //   lab_res: '测试',
      //   dis: '测试',
      //   exp: '1',
      //   prerequisite_courses: '1',
      //   crs1: '1',
      //   crs2: '1',
      //   crs3: '1',
      //   crs4: '1',
      //   crs5: '1',
      //   crs6: '1',
      //   crs7: '1',
      //   crs8: '1',
      //   school: '1',
      //   type: '必修',
      //   campus: '1'
      // }],
      pyfa_id: '',
      statistics2: [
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
    printTable() {
      console.log(this.pyfaList)
      // 隐藏按钮
      // this.showButton = false;

      // 打开打印窗口
      window.print();

    },



  },
  mounted() {
    this.pyfa = this.pyfaList;
    console.log("pyfa", this.pyfa)
    this.stu_info = this.stuInfo;
    this.statistics2 = this.statistics;
    // // 监听打印前事件
    // window.onbeforeprint = () => {
    //   // 隐藏按钮
    //   this.showButton = false;
    //   console.log(this.showButton)
    // };

    // // 监听打印后事件
    // window.onafterprint = () => {
    //   // 显示按钮
    //   this.showButton = true;
    //   console.log(this.showButton)
    // };
  }
};


</script>

<!--控制样式-->
<style scoped>
@media print {
  .printButton {
    display: none;
  }
}
/* @media print {
  /* 设置页面尺寸 */
/* @page {
    size: A4; /* 设置页面大小，可以使用其他常用尺寸如A3、Letter等 */
/* margin: 0; /* 设置页面边距，可以根据需要调整 */
/* }

  /* 设置打印内容区域的边距 */
/* body {
    margin: 20mm; /* 设置内容区域边距，可以根据需要调整 */
/* }
} */
@media print {
  .print_area_2 {
    border-bottom: 1px solid #ebeef5 !important;
  }
  .print_area_3 {
    border-bottom: 1px solid #ebeef5 !important;
  }
  .print_area_5 {
    border-bottom: 1px solid #ebeef5 !important;
  }
  .print_area_6 {
    border-bottom: 1px solid #ebeef5 !important;
  }
}



.my-table {
  font-size: 20px;
}
printButtonDiv
.my-header-class th {
  font-size: 4px;
  color: #333;
}

.hide-header {
  display: none;
}
</style>