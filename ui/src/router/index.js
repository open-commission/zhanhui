import {createRouter, createWebHistory} from 'vue-router'
import {useUserStore} from '@/stores/user'

console.log('[Router] 初始化路由配置...')

// 所有可能的路由配置
const allRoutes = [
    {
        path: '/mapTable',
        name: 'MapTable',
        component: () => import('@/views/MapTable.vue'),
        meta: {title: '地图展示', icon: 'Map'}
    },
    {
        path: '/dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: {title: '数据看板', icon: 'DataAnalysis'}
    },
    {
        path: '/exhibitions',
        name: 'Exhibitions',
        component: () => import('@/views/Exhibitions.vue'),
        meta: {title: '展会信息', icon: 'Calendar'}
    },
    {
        path: '/booths',
        name: 'Booths',
        component: () => import('@/views/Booths.vue'),
        meta: {title: '展位资源', icon: 'Grid'}
    },
    {
        path: '/applications',
        name: 'Applications',
        component: () => import('@/views/Applications.vue'),
        meta: {title: '入驻审批', icon: 'Document'}
    },
    {
        path: '/products',
        name: 'Products',
        component: () => import('@/views/Products.vue'),
        meta: {title: '展品管理', icon: 'Goods'}
    },
    {
        path: '/appointments',
        name: 'Appointments',
        component: () => import('@/views/Appointments.vue'),
        meta: {title: '预约管理', icon: 'Clock'}
    },
    {
        path: '/users',
        name: 'Users',
        component: () => import('@/views/Users.vue'),
        meta: {title: '用户管理', icon: 'User'}
    },
    {
        path: '/tickets',
        name: 'Tickets',
        component: () => import('@/views/Tickets.vue'),
        meta: {title: '票务管理', icon: 'Ticket'}
    },
    {
        path: '/feedbacks',
        name: 'Feedbacks',
        component: () => import('@/views/Feedbacks.vue'),
        meta: {title: '留言反馈', icon: 'ChatDotRound'}
    },
    {
        path: '/announcements',
        name: 'Announcements',
        component: () => import('@/views/Announcements.vue'),
        meta: {title: '公告管理', icon: 'Bell'}
    },
    {
        path: '/favorites',
        name: 'Favorites',
        component: () => import('@/views/Favorites.vue'),
        meta: {title: '我的收藏', icon: 'Star'}
    },
    {
        path: '/profile',
        name: 'Profile',
        component: () => import('@/views/Profile.vue'),
        meta: {title: '个人中心', icon: 'UserFilled'}
    }
]

// 初始路由
const routes = [
    {
        path: '/login',
        name: 'Login',
        component: () => import('@/views/Login.vue'),
        meta: {requiresAuth: false}
    }
]

console.log('[Router] 初始路由:', routes.map(r => r.path))

const router = createRouter({
    history: createWebHistory(),
    routes
})

console.log('[Router] Router 实例创建完成')

// 标记是否已添加动态路由
let hasAddedRoutes = false

/**
 * 添加动态路由
 * @param {Array} menus - 用户菜单列表
 */
function addDynamicRoutes(menus) {
    console.log('[Router] 开始添加动态路由，菜单列表:', menus)

    const allowedPaths = menus.map(m => m.path)
    console.log('[Router] 允许访问的路径:', allowedPaths)

    // 添加主页布局路由
    const mainLayoutRoute = {
        path: '/',
        name: 'MainLayout',
        component: () => import('@/layouts/MainLayout.vue'),
        redirect: '/dashboard',
        meta: {requiresAuth: true},
        children: []
    }

    // 添加用户有权访问的子路由
    allRoutes.forEach(route => {
        const routePath = route.path.substring(1) // 去掉开头的 /
        if (allowedPaths.includes(routePath)) {
            console.log('[Router] 添加路由:', route.path)
            mainLayoutRoute.children.push(route)
        } else {
            console.log('[Router] 跳过路由 (无权限):', route.path)
        }
    })

    // 添加 404 重定向
    mainLayoutRoute.children.push({
        path: '/:pathMatch(.*)*',
        name: 'NotFound',
        redirect: '/dashboard'
    })

    // 使用 addRoute 添加到 router
    router.addRoute(mainLayoutRoute)

    console.log('[Router] 动态路由添加完成，当前所有路由:', router.getRoutes().map(r => ({path: r.path, name: r.name})))

    hasAddedRoutes = true
}

router.beforeEach((to, from, next) => {
    console.log('[Router Guard] 导航守卫触发')
    console.log('[Router Guard] 从:', from.path, '-> 到:', to.path)

    const userStore = useUserStore()
    console.log('[Router Guard] 当前 token:', userStore.token ? '存在' : '不存在')
    console.log('[Router Guard] 当前菜单:', userStore.menus)
    console.log('[Router Guard] 是否已添加路由:', hasAddedRoutes)

    // 登录页面直接放行
    if (to.path === '/login') {
        console.log('[Router Guard] 访问登录页，直接放行')
        next()
        return
    }

    // 未登录跳转到登录页
    if (!userStore.token) {
        console.log('[Router Guard] 未登录，跳转到登录页')
        next('/login')
        return
    }

    // 已登录但还没有添加动态路由
    if (!hasAddedRoutes) {
        console.log('[Router Guard] 未添加动态路由，开始添加...')
        const userMenus = userStore.menus || []
        console.log('[Router Guard] 用户菜单:', userMenus)
        addDynamicRoutes(userMenus)

        console.log('[Router Guard] 重新导航到:', to.path)
        next({...to, replace: true})
        return
    }

    console.log('[Router Guard] 路由已添加，允许导航')
    next()
})

router.afterEach((to, from) => {
    console.log('[Router] 导航完成:', from.path, '->', to.path)
})

console.log('[Router] 路由配置完成，导出 router 实例')

export default router
