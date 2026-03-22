<template>
  <div class="root">

    <div class="search_area_1">
      <el-input class="input1" style="width: 800px" placeholder="课程信息查询" v-model="input" clearable>
      </el-input>
      <el-button type="primary" @click="search" class="input_search_button">搜索</el-button>
    </div>

    <!-- 很多课程没有开设信息数据，所有课程都有的筛选条件只有课程类型了 -->
    <div class="search_area_3">
      <el-tag>课程类型</el-tag>
      <el-radio-group v-model="radio" class="checkbox2">
        <el-radio :label="通识教育">通识教育课程</el-radio>
        <el-radio :label="数理基础">数理基础课</el-radio>
        <el-radio :label="学科基础">学科基础</el-radio>
        <el-radio :label="以研代学">以研代学</el-radio>
        <el-radio :label="主干课">主干课</el-radio>
        <el-radio :label="选修课">选修课</el-radio>
        <el-radio :label="实践环节">实践环节</el-radio>
        <el-radio :label=null>不限类型</el-radio>
      </el-radio-group>
    </div>
    <div class="search_area_4">
      <el-table :data="courseList" border style="width: 100%">
        <el-table-column prop="classification" label="课程类型" width="110"></el-table-column>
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

        <el-table-column prop="status" label="状态" width="110" :show-overflow-tooltip="true" class="hidden-column">
        </el-table-column>
        <!-- <el-table-column label="操作" align="center" width="200">
                    <template slot-scope="scope">
                        　<el-button type="success" @click="choose(scope.row)">选择</el-button>
                        　<el-button type="danger" @click="cancel(scope.row)">取消</el-button>
                    </template>
                </el-table-column> -->
        <el-table-column label="操作" align="center" width="200">
          <template slot-scope="scope">
            <el-button type="success" @click="handleChoose(scope.row)">选择</el-button>
            <el-button type="danger" @click="handleCancel(scope.row)">取消</el-button>
          </template>
        </el-table-column>

        <el-table-column>
          <template slot-scope="scope">
            <el-button @click="showSemesters = !showSemesters">
              {{ showSemesters ? '缩略' : '详细' }}
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script>
import { Row } from 'element-ui';
import { mapState } from 'vuex';
import { mapGetters } from 'vuex'
export default {
  computed: {
    ...mapGetters(['pyfaList']),
    ...mapGetters(['stuInfo']),
    ...mapGetters(['statistics'])
  },
  methods: {
    handleChoose(row) {
      if (!this.stuInfo[0].id) {
        this.$message.error('当前没有选择培养方案')
      } else {
        // 调用选择操作的方法
        this.choose(row)
      }
    },
    handleCancel(row) {
      if (!this.stuInfo[0].id) {
        this.$message.error('当前没有选择培养方案')
      } else {
        // 调用取消操作的方法
        this.cancel(row)
      }
    },
    choose(row) {
      console.log("通过查询课程往培养方案里面添加课程");
      this.course = Object.assign({}, row);
      console.log('course为')
      console.log(this.course)
      console.log("stduInfo", this.stuInfo)
      this.pyfaId = this.stuInfo[0].id;
      console.log("pyfaId为", this.pyfaId)
      this.$http.put('/api/program/add', this.course, {
        params: {
          id: this.pyfaId
        }
      }).then(response => {
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      });
    },
    cancel(row) {
      console.log("cancel");
      this.$http.delete('/api/program/remove', {
        params: {
          code: row.code,
          id: this.pyfaId,
          name: row.courseName
        }
      }).then(response => {
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      });
    },
    search() {
      console.log(this.radio);
      if (this.radio == null) {
        this.radio = ''
      }
      this.$http.get('/api/course/list', {
        params: {
          courseName: this.input,
          classification: this.radio
        }
      }).then(response => {
        console.log(response.data)
        this.courseList = response.data.data;
      }).catch(error => {
        console.log(error);
      });
    }
  },
  data() {
    return {
      showSemesters: false,
      radio: '',
      // radio要在data里定义才行
      pyfaId: '',
      input: '',
      courseList: [],
      "通识教育": "通识教育",
      "数理基础": "数理基础",
      "学科基础": "学科基础",
      "以研代学": "以研代学",
      "主干课": "主干课",
      "选修课": "选修课",
      "实践环节": "实践环节",
      "不限类型": "不限类型2",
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
      }
    }
  },
  created() {

  }
}
</script>

<style>
/*.stu_info_search{*/
/*  display: flex;*/
/*  !*justify-content: space-between;*!*/
/*  align-items: center;*/
/*}*/
/*.stu_info_table{*/
/*  align-items: center;*/
/*  padding-top: 30px;*/
/*  padding-left: 100px;*/
/*}*/
.search_area_1 {
  display: flex;
  /*justify-content: space-between;*/
  align-items: center;
  padding-top: 10px;
}

.input1 {
  display: flex;
  align-items: center;
  /* padding-top: 20px; */
  padding-left: 300px;
  padding-right: 10px;
}

.input_search_button {
  display: flex;
  align-items: center;
  /*  为什么对于搜索按钮来说padding是边缘延申多远，而不是远离多远？*/
}



.checkbox1 {
  padding-left: 20px;
}

.search_area_3 {
  display: flex;
  align-items: center;
  padding-top: 20px;
  padding-left: 200px;
}

.checkbox2 {
  padding-left: 20px;
}

.search_area_4 {
  padding-top: 20px;
}
</style>