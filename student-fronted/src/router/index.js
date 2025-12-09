import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: '/',
            redirect: '/login' // 默认跳登录页
        },
        {
            path: '/login',
            name: 'Login',
            component: () => import('../views/Login.vue')
        },
        {
            path: '/student',
            name: 'Student',
            component: () => import('../views/Student.vue')
        },
        {
            path:'/register',
            name: 'Register',
            component: () => import('../views/Register.vue')
        }
    ]
})

export default router