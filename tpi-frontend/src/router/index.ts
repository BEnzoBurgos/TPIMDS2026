import { createRouter, createWebHistory } from 'vue-router'
import ProductosView from '../views/ProductosView.vue'
import KitsView from '../views/KitsView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/productos' },
    { path: '/productos', component: ProductosView },
    { path: '/kits', component: KitsView },
  ],
})

export default router
