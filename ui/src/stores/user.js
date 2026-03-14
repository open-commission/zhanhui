import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || 'null'))
  const menus = ref(JSON.parse(localStorage.getItem('menus') || '[]'))

  console.log('[UserStore] 初始化')
  console.log('[UserStore] token:', token.value ? '存在' : '不存在')
  console.log('[UserStore] userInfo:', userInfo.value)
  console.log('[UserStore] menus:', menus.value)

  function setToken(newToken) {
    token.value = newToken
    localStorage.setItem('token', newToken)
    console.log('[UserStore] setToken:', newToken)
  }

  function setUserInfo(info) {
    userInfo.value = info
    localStorage.setItem('userInfo', JSON.stringify(info))
    console.log('[UserStore] setUserInfo:', info)
  }

  function setMenus(menuList) {
    menus.value = menuList
    localStorage.setItem('menus', JSON.stringify(menuList))
    console.log('[UserStore] setMenus:', menuList)
  }

  function logout() {
    token.value = ''
    userInfo.value = null
    menus.value = []
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
    localStorage.removeItem('menus')
    console.log('[UserStore] logout 完成')
  }

  return {
    token,
    userInfo,
    menus,
    setToken,
    setUserInfo,
    setMenus,
    logout
  }
})
