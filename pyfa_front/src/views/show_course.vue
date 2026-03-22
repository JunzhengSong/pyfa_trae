
<template>
    <div class="root">
        <div class="course_title">
            通识教育课程
        </div>
        <div class="generalEducation_area">
            <!-- 第一次总是有左padding：因为缓存了其他文件的同名.area_2css配置 -->
            <el-table :data="generalEducation" :header-align="'center'" border style="width: 100%" row-height="10px">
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
        <div class="course_title">
            数理基础课
        </div>
        <div class="area_4">
            <el-table :data="mathematicsBasis" border style="width: 100%">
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
        <div class="course_title">
            学科基础
        </div>
        <div class="area_6">
            <el-table :data="subjectBasis" border style="width: 100%">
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
        <div class="course_title">
            以研代学
        </div>
        <div class="area_8">
            <el-table :data="learnFromResearch" border style="width: 100%">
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
        <div class="course_title">
            主干课
        </div>
        <div class="area_main">
            <el-table :data="subjectMain" border style="width: 100%">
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
        <div class="sub_title">
            人工智能与信息技术模块
        </div>
        <div class="area_11">
            <el-table :data="moduleRGZN" border style="width: 100%">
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
        <div class="sub_title">
            资源演化智能分析模块
        </div>
        <div class="area_13">
            <el-table :data="moduleZYYH" border style="width: 100%">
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
        <div class="sub_title">
            深地深海勘探模块
        </div>
        <div class="area_15">
            <el-table :data="moduleSDSH" border style="width: 100%">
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
        <div class="sub_title">
            人居环境与宜居地球模块
        </div>
        <div class="area_17">
            <el-table :data="moduleRJHJ" border style="width: 100%">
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
        <div class="sub_title">
            学科交叉模块
        </div>
        <div class="area_19">
            <el-table :data="moduleXKJC" border style="width: 100%">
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
        <div class="course_title">
            选修课
        </div>
        <div class="area_21">
            <el-table :data="elective" border style="width: 100%">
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
        <div class="course_title">
            创新创业自主学习
        </div>
        <div class="chuangxinchuangye">
            <el-table :data="cxcy" border style="width: 100%">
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
        <div class="course_title">
            实践环节
        </div>
        <div class="sub_title">
            共有实践环节
        </div>
        <div class="area_24">
            <el-table :data="practiceCommon" border style="width: 100%">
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
        <div class="sub_title">
            人工智能与信息技术模块
        </div>
        <div class="area_26">
            <el-table :data="practiceRGZN" border style="width: 100%">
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
        <div class="sub_title">
            学科交叉模块
        </div>
        <div class="area_28">
            <el-table :data="practiceXKJC" border style="width: 100%">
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
  



import axios from 'axios';


<script>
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
            console.log("在课程展示页面通过选择添加课程");
            this.course = Object.assign({}, row);
            console.log('course是空的吗？')
            console.log(this.course)
            this.pyfaId = this.stuInfo[0].id;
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
            console.log("在课程展示页面通过选择取消课程");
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
        toggleHiddenColumns() {
            this.showHiddenColumns = !this.showHiddenColumns;
            console.log("点击展开/折叠按钮")
            console.log(this.showHiddenColumns)
        },
    },
    data() {
        return {
            input: '',
            pyfaId: '',
            showHiddenColumns: false,
            showSemesters: false,
            generalEducation: [],
            mathematicsBasis: [],
            subjectBasis: [],
            subjectMain: [],
            learnFromResearch: [],
            moduleRGZN: [],
            moduleZYYH: [],
            moduleSDSH: [],
            moduleRJHJ: [],
            moduleXKJC: [],
            elective: [],
            cxcy: [],
            practiceCommon: [],
            practiceRGZN: [],
            practiceXKJC: [],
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
        this.$http.get('/api/course/list/classification', {
            params: {
                classification: '通识教育'
            }
        }).then(response => {
            console.log(response.data)
            this.generalEducation = response.data.data; //因为返回的是result对象，应该把result.data传给他   Object.values(response.data);
            //这些表格的数组直接接收的reponse的courselist不好加状态，后面再搞
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/classification', {
            params: {
                classification: '数理基础'
            }
        }).then(response => {
            console.log(response.data)
            this.mathematicsBasis = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/classification', {
            params: {
                classification: '学科基础'
            }
        }).then(response => {
            console.log(response.data)
            this.subjectBasis = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/classification', {
            params: {
                classification: '以研代学'
            }
        }).then(response => {
            console.log(response.data)
            this.learnFromResearch = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/classification', {
            params: {
                classification: '创新创业'
            }
        }).then(response => {
            console.log(response.data)
            this.cxcy = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/classification2', {
            params: {
                classification: '主干课'
            }
        }).then(response => {
            console.log(response.data)
            this.subjectMain = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/module2', {
            params: {
                classification: '主干课',
                module: '人工智能与信息技术模块'
            }
        }).then(response => {
            console.log(response.data)
            this.moduleRGZN = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/module2', {
            params: {
                classification: '主干课',
                module: '资源演化智能分析模块'
            }
        }).then(response => {
            console.log(response.data)
            this.moduleZYYH = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/module2', {
            params: {
                classification: '主干课',
                module: '深地深海勘探模块'
            }
        }).then(response => {
            console.log(response.data)
            this.moduleSDSH = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/module2', {
            params: {
                classification: '主干课',
                module: '人居环境与宜居地球模块'
            }
        }).then(response => {
            console.log(response.data)
            this.moduleRJHJ = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/module2', {
            params: {
                classification: '主干课',
                module: '学科交叉模块'
            }
        }).then(response => {
            console.log(response.data)
            this.moduleXKJC = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/classification', {
            params: {
                classification: '选修课'
            }
        }).then(response => {
            console.log(response.data)
            this.elective = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/module2', {
            params: {
                classification: '实践环节',
                module: '共有实践环节'
            }
        }).then(response => {
            console.log(response.data)
            this.practiceCommon = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/module2', {
            params: {
                classification: '实践环节',
                module: '人工智能与信息技术模块'
            }
        }).then(response => {
            console.log(response.data)
            this.practiceRGZN = response.data.data;
        }).catch(error => {
            console.log(error);
        });
        this.$http.get('/api/course/list/module2', {
            params: {
                classification: '实践环节',
                module: '学科交叉模块'
            }
        }).then(response => {
            console.log(response.data)
            this.practiceXKJC = response.data.data;
        }).catch(error => {
            console.log(error);
        });
    }
}
</script>
  
<style>
.area_1 {
    display: flex;
    /*justify-content: space-between;*/
    align-items: center;
}

.input {
    display: flex;
    align-items: center;
    padding-top: 20px;
    padding-left: 300px;
    padding-right: 10px;
}

.input_search_button {
    display: flex;
    align-items: center;
    padding-top: 20px;
    /*  为什么对于搜索按钮来说padding是边缘延申多远，而不是远离多远？*/
}



.checkbox1 {
    padding-left: 20px;
}



.checkbox2 {
    padding-left: 20px;
}



.course_title {
    text-align: center;
    font-size: 24px;
    font-weight: bold;
    padding-top: 30px;
    padding-bottom: 10px;
}

.sub_title {
    font-size: 16px;
    padding-left: 5px;
    padding-top: 20px;
    padding-bottom: 10px;
}

.hidden-column {
    width: 0 !important;
    padding: 0 !important;
    border: none !important;
    overflow: hidden !important;
}

.expand-column {
    cursor: pointer;
    font-size: 14px;
    color: #409eff;
    text-align: center;
}
</style>