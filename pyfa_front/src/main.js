import Vue from 'vue'
import VueResource from 'vue-resource'
import App from './App.vue'
import router from './router'
import store from './store'
import './plugins/element.js'
import htmlToPdf from '@/utils/htmlToPdf';
import axios from 'axios'
import jsPDF from 'jspdf';
import html2canvas from 'html2canvas';



Vue.config.productionTip = false
Vue.use(htmlToPdf);
// Vue.use(VueResource)
Vue.prototype.$http = axios

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')
