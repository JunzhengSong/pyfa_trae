<template>
  <div class="root">

    <div class="area_1">
      <el-input class="input2" style="width: 800px" placeholder="课程管理" v-model="input" clearable></el-input>
      <el-button type="primary" @click="search" class="input_search_button2">搜索</el-button>
      <el-button type="primary" @click="addCourse" class="input_search_button2">添加课程</el-button>
    </div>

    <!-- 很多课程没有开设信息数据，所有课程都有的筛选条件只有课程类型了 -->
    <div class="area_3">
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
    <div class="area_4">
      <el-table ref="courseTable" :data="courseList" :key="certainKey" border style="width: 100%">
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

        <el-table-column label="操作" align="center" width="200">
          <template slot-scope="scope">
            　<el-button type="success" @click="updateCourse(scope.row)">修改</el-button>
            　<el-button type="danger" @click="deleteCourse(scope.row)">删除</el-button>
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
    <div class="area_5">
      <el-dialog :visible.sync="centerDialogVisible" title="更新课程" width="30%" align-center>


        <el-form ref="course" :model="course">
          <el-form-item label="课程类别" prop="classification" :rules="[{ required: true, message: '请输入课程类别' }]">
            <el-input style="width:16em" v-model.classification="course.classification"></el-input>
          </el-form-item>
          <el-form-item label="课程编号" prop="code" :rules="[{ required: true, message: '请输入课程编号' }]">
            <el-input style="width:16em" v-model.code="course.code"></el-input>
          </el-form-item>
          <el-form-item label="课程名称" prop="courseName" :rules="[{ required: true, message: '请输入课程名称' }]">
            <el-input style="width:16em" v-model="course.courseName"></el-input>
          </el-form-item>
          <el-form-item label="学分" prop="crs" :rules="[{ required: true, message: '请输入学分' }, { type: 'number', message: '学分必须是数字' }]">
            <el-input style="width:16em" v-model.number="course.crs"></el-input>
          </el-form-item>
          <el-form-item label="课内总学时" prop="hrs" :rules="[{ required: true, message: '请输入课内总学时' }, { type: 'number', message: '课内总学时必须是数字' }]">
            <el-input style="width:16em" v-model.number="course.hrs"></el-input>
          </el-form-item>
          <el-form-item label="讲课" prop="lec">
            <el-input style="width:16em" v-model.number="course.lec"></el-input>
          </el-form-item>
          <el-form-item label="课内实验" prop="lab">
            <el-input style="width:16em" v-model.number="course.lab"></el-input>
          </el-form-item>
          <el-form-item label="实践/科研实践" prop="lab_res">
            <el-input style="width:16em" v-model="course.lab_res"></el-input>
          </el-form-item>
          <el-form-item label="研讨" prop="dis">
            <el-input style="width:16em" v-model.number="course.dis"></el-input>
          </el-form-item>
          <el-form-item label="素质拓展" prop="exp">
            <el-input style="width:16em" v-model.number="course.exp"></el-input>
          </el-form-item>
          <el-form-item label="先修课程" prop="prerequisite_courses">
            <el-input style="width:16em" v-model="course.prerequisite_courses"></el-input>
          </el-form-item>
          <el-form-item label="课程开设院系" prop="school">
            <el-input style="width:16em" v-model="course.school"></el-input>
          </el-form-item>
          <el-form-item label="所属模块" prop="module">
            <el-input style="width:16em" v-model="course.module"></el-input>
          </el-form-item>
          <el-form-item label="课程性质" prop="type">
            <el-input style="width:16em" v-model="course.type"></el-input>
          </el-form-item>
          <el-form-item label="上课校区" prop="campus">
            <el-input style="width:16em" v-model="course.campus"></el-input>
          </el-form-item>
          <el-form-item label="第一学期学分" prop="crs1">
            <el-input style="width:16em" v-model="course.crs1"></el-input>
          </el-form-item>
          <el-form-item label="第二学期学分" prop="crs2">
            <el-input style="width:16em" v-model="course.crs2"></el-input>
          </el-form-item>
          <el-form-item label="第三学期学分" prop="crs3">
            <el-input style="width:16em" v-model="course.crs3"></el-input>
          </el-form-item>
          <el-form-item label="第四学期学分" prop="crs4">
            <el-input style="width:16em" v-model="course.crs4"></el-input>
          </el-form-item>
          <el-form-item label="第五学期学分" prop="crs5">
            <el-input style="width:16em" v-model="course.crs5"></el-input>
          </el-form-item>
          <el-form-item label="第六学期学分" prop="crs6">
            <el-input style="width:16em" v-model="course.crs5"></el-input>
          </el-form-item>
          <el-form-item label="第七学期学分" prop="crs7">
            <el-input style="width:16em" v-model="course.crs5"></el-input>
          </el-form-item>
          <el-form-item label="第八学期学分" prop="crs8">
            <el-input style="width:16em" v-model="course.crs5"></el-input>
          </el-form-item>
        </el-form>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="cancelUpdate()">Cancel</el-button>
            <el-button type="primary" @click="confirmUpdate()">Confirm</el-button>
          </span>
        </template>
      </el-dialog>
    </div>

    <div class="area_6">
      <el-dialog :visible.sync="centerDialogVisible2" title="添加课程" width="30%" align-center>
        <el-form ref="course" :model="course">
          <el-form-item label="课程类别" prop="classification" :rules="[{ required: true, message: '请输入课程类别' }]">
            <el-input style="width:16em" v-model.classification="course.classification"></el-input>
          </el-form-item>
          <el-form-item label="课程编号" prop="code" :rules="[{ required: true, message: '请输入课程编号' }]">
            <el-input style="width:16em" v-model.code="course.code"></el-input>
          </el-form-item>
          <el-form-item label="课程名称" prop="courseName" :rules="[{ required: true, message: '请输入课程名称' }]">
            <el-input style="width:16em" v-model="course.courseName"></el-input>
          </el-form-item>
          <el-form-item label="学分" prop="crs" :rules="[{ required: true, message: '请输入学分' }, { type: 'number', message: '学分必须是数字' }]">
            <el-input style="width:16em" v-model.number="course.crs"></el-input>
          </el-form-item>
          <el-form-item label="课内总学时" prop="hrs" :rules="[{ required: true, message: '请输入课内总学时' }, { type: 'number', message: '课内总学时必须是数字' }]">
            <el-input style="width:16em" v-model.number="course.hrs"></el-input>
          </el-form-item>
          <el-form-item label="讲课" prop="lec">
            <el-input style="width:16em" v-model.number="course.lec"></el-input>
          </el-form-item>
          <el-form-item label="课内实验" prop="lab">
            <el-input style="width:16em" v-model.number="course.lab"></el-input>
          </el-form-item>
          <el-form-item label="实践/科研实践" prop="lab_res">
            <el-input style="width:16em" v-model="course.lab_res"></el-input>
          </el-form-item>
          <el-form-item label="研讨" prop="dis">
            <el-input style="width:16em" v-model.number="course.dis"></el-input>
          </el-form-item>
          <el-form-item label="素质拓展" prop="exp">
            <el-input style="width:16em" v-model.number="course.exp"></el-input>
          </el-form-item>
          <el-form-item label="先修课程" prop="prerequisite_courses">
            <el-input style="width:16em" v-model="course.prerequisite_courses"></el-input>
          </el-form-item>
          <el-form-item label="课程开设院系" prop="school">
            <el-input style="width:16em" v-model="course.school"></el-input>
          </el-form-item>
          <el-form-item label="所属模块" prop="module">
            <el-input style="width:16em" v-model="course.module"></el-input>
          </el-form-item>
          <el-form-item label="课程性质" prop="type">
            <el-input style="width:16em" v-model="course.type"></el-input>
          </el-form-item>
          <el-form-item label="上课校区" prop="campus">
            <el-input style="width:16em" v-model="course.campus"></el-input>
          </el-form-item>
          <el-form-item label="第一学期学分" prop="crs1">
            <el-input style="width:16em" v-model="course.crs1"></el-input>
          </el-form-item>
          <el-form-item label="第二学期学分" prop="crs2">
            <el-input style="width:16em" v-model="course.crs2"></el-input>
          </el-form-item>
          <el-form-item label="第三学期学分" prop="crs3">
            <el-input style="width:16em" v-model="course.crs3"></el-input>
          </el-form-item>
          <el-form-item label="第四学期学分" prop="crs4">
            <el-input style="width:16em" v-model="course.crs4"></el-input>
          </el-form-item>
          <el-form-item label="第五学期学分" prop="crs5">
            <el-input style="width:16em" v-model="course.crs5"></el-input>
          </el-form-item>
          <el-form-item label="第六学期学分" prop="crs6">
            <el-input style="width:16em" v-model="course.crs6"></el-input>
          </el-form-item>
          <el-form-item label="第七学期学分" prop="crs7">
            <el-input style="width:16em" v-model="course.crs7"></el-input>
          </el-form-item>
          <el-form-item label="第八学期学分" prop="crs8">
            <el-input style="width:16em" v-model="course.crs8"></el-input>
          </el-form-item>
        </el-form>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="cancelAdd()">Cancel</el-button>
            <el-button type="primary" @click="validateForm">Confirm</el-button>
          </span>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import { Row } from 'element-ui';
import { ref } from 'vue'
import copyProperties from "../utils/functions.js";
import Vue from 'vue'
import { MessageBox } from 'element-ui';
import { mapState } from 'vuex';
import { mapGetters } from 'vuex'

export default {
  computed: {
    ...mapGetters(['pyfaList']),
    ...mapGetters(['stuInfo']),
    ...mapGetters(['statistics'])
  },
  data() {
    return {
      centerDialogVisible: false,
      centerDialogVisible2: false,
      showSemesters: false,
      radio: '',
      // radio要在data里定义才行
      input: '',
      currentCourseId: '',
      certainKey: false,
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
  methods: {
    addCourse() {//点击添加课程打开dialog
      for (let key in this.course) {//将this.course清空
  this.course[key] = '';
}

      this.centerDialogVisible2 = true;
    },
    confirmAdd() {
      this.$http.post('/api/course/add', this.course).then(response => {
        console.log(response.data)
        this.centerDialogVisible2=false;
        // 显示添加成功的提示消息
    this.$message({
      message: '添加成功',
      type: 'success',
      duration: 1000, // 持续时间为3秒
    });
      }).catch(error => {
        console.log(error);
      });
    },
    validateForm() {
    this.$refs.course.validate((valid) => {
      if (valid) {
        // 表单验证通过，执行添加逻辑
        this.confirmAdd();
      } else {
        // 表单验证不通过，显示错误信息
        this.$message.error('表单验证失败，请检查输入信息');
      }
    });
  },
    cancelAdd() {
      this.centerDialogVisible2 = false;
    },


    //点击修改，跳出dialog在dialog里点击确定才会发送put请求，点击取消则是将dialog隐藏
    updateCourse(row) { //点击修改按钮
      // this.course.classification=row.classification;
      // 记录当前编辑的课程唯一标识符
      this.currentCourseId = row.id;
      this.course = Object.assign({}, row);
      this.centerDialogVisible = true;
    },
    confirmUpdate() { //修改完课程的属性后，点击确定发送put请求
      console.log(this.course);
      //这里没法直接获取到row
      // console.log('这里能获取到row吗？')
      // console.log(row)
      this.$http.put('/api/course/update', this.course)
        .then(response => {
          console.log(response.data)
          const courseIndex = this.courseList.findIndex(
            course => course.id === this.currentCourseId
          )
          if (courseIndex >= 0) {
            // 利用Vue.set方法，更新课程列表中特定索引处的元素
            Vue.set(this.courseList, courseIndex, response.data.data)
          }

          // 显示更新成功的提示消息
    this.$message({
      message: '更新成功',
      type: 'success',
      duration: 1000, // 持续时间为3秒
    });
        }).catch(error => {
          console.log(error);
        });
      //发送完put请求，数据库成功后，页面上也该更新
      this.centerDialogVisible = false
    },
    cancelUpdate() {
      this.centerDialogVisible = false
    },
    clickTest() {
      this.centerDialogVisible = true
      console.log(this.centerDialogVisible)
    },
    clickTest2() {
      console.log('取消之前' + this.centerDialogVisible)
      this.centerDialogVisible = false
      console.log('取消之后' + this.centerDialogVisible)
    },

    deleteCourse(row) {
  this.currentCourseId = row.id;
  console.log("delete");
  this.$confirm('是否确认删除课程？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    this.confirmDelete();
  }).catch(() => {
    // 用户点击取消按钮，不进行删除操作
  });
},
confirmDelete() {
  this.$http.delete('/api/course/delete', {
    params: {
      id: this.currentCourseId
    }
  }).then(response => {
    console.log(response.data);
    // 在删除成功后进行相应操作，如刷新列表等
    console.log(response.data);
    // 显示删除成功的提示消息
    this.$message({
      message: '删除成功',
      type: 'success',
      duration: 1000, // 持续时间为3秒
    });
    //// 从courseList中删除对应的元素
    this.courseList = this.courseList.filter(course => course.id !== this.currentCourseId);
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

  created() {

  }
}
</script>

<style>

.area_1 {
  display: flex;
  /*justify-content: space-between;*/
  align-items: center;
  padding-top: 10px;
}

.input2 {
  display: flex;
  align-items: center;
 
  padding-left: 300px;
  padding-right: 10px;
}

.input_search_button2 {
  display: flex;
  align-items: center;

  /*  为什么对于搜索按钮来说padding是边缘延申多远，而不是远离多远？*/
}



.checkbox1 {
  padding-left: 20px;
}

.area_3 {
  display: flex;
  align-items: center;
  padding-top: 20px;
  padding-left: 200px;
}

.checkbox2 {
  padding-left: 20px;
}

.area_4 {
  padding-top: 20px;
}

.dialog-footer button:first-child {
  margin-right: 10px;
}
</style>