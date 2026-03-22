import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    pyfaList: [],
    stuInfo:[{
      stu_name :'无',
      number :'无'
    }],
    statistics:[]
  },
  getters: {
    pyfaList: state => state.pyfaList,
    stuInfo: state => state.stuInfo,
    statistics: state => state.statistics
  },
  mutations: {
    setPyfaList(state, payload) {
      state.pyfaList = payload
      // console.log("ceshi",state.pyfaList)//可以正常保存到vuex，只是新标签页打开换了个vuex访问不到旧的数据
    },
    setStuInfo(state,payload){
      state.stuInfo=payload
    },
    setStatistics(state,payload){
      state.statistics=payload
    }

  },

  modules: {
  }
})
