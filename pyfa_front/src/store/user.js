import { defineStore } from 'pinia'

export const useUserStore = defineStore('user', {
  state: () => ({
    userId: localStorage.getItem('userId') || null,
    userInfo: null,
    isLoading: false
  }),
  getters: {
    isLoggedIn: (state) => state.userId !== null
  },
  actions: {
    setUserId(id) {
      this.userId = id
      if (id) {
        localStorage.setItem('userId', id)
      } else {
        localStorage.removeItem('userId')
      }
    },
    setUserInfo(info) {
      this.userInfo = info
    },
    setLoading(loading) {
      this.isLoading = loading
    },
    logout() {
      this.setUserId(null)
      this.setUserInfo(null)
    }
  }
})