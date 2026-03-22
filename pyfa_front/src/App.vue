<template>
  <router-view></router-view>
</template>

<script>

import HelloWorld from './components/HelloWorld.vue'
// import axios from 'axios';


export default {
  name: 'app',
  components: {
    HelloWorld
  },
  methods:{
    searchClass(){
      this.$router.push("/class");
    }
  }
}
</script>

<style>
#app {
  font-family: 'Avenir', Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
  /*margin: -8px -8px auto;*/
  /*height: 100%;*/
}
html,body{
  height: 100%;
  width: 100%;
  margin: 0;
  padding: 0;
}
</style>
