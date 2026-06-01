<template>
  <div class="page">
    <h1>Productos</h1>

    <form class="form-card" @submit.prevent="crearProducto">
      <h2>Nuevo Producto</h2>
      <div class="form-grid">
        <input v-model="form.nombre" placeholder="Nombre" required />
        <input v-model="form.marca" placeholder="Marca" required />
        <input v-model.number="form.precio" type="number" step="0.01" placeholder="Precio" required />
        <input v-model.number="form.stock" type="number" placeholder="Stock" required />
        <input v-model.number="form.stockMinimo" type="number" placeholder="Stock mínimo" required />
      </div>
      <button type="submit">Agregar producto</button>
    </form>

    <div v-if="error" class="error">{{ error }}</div>

    <div class="grid">
      <div
        v-for="p in productos"
        :key="p.id"
        class="card"
        :class="{ 'stock-bajo': p.stockBajo }"
      >
        <div class="card-header">
          <strong>{{ p.nombre }}</strong>
          <span class="badge" :class="p.activo ? 'activo' : 'inactivo'">
            {{ p.activo ? 'Activo' : 'Inactivo' }}
          </span>
        </div>
        <p>Marca: {{ p.marca }}</p>
        <p>Precio: ${{ p.precio.toFixed(2) }}</p>
        <p>Stock: {{ p.stock }} <span v-if="p.stockBajo" class="alerta">⚠ Stock bajo</span></p>
        <p>Stock mínimo: {{ p.stockMinimo }}</p>
      </div>
    </div>

    <p v-if="productos.length === 0 && !error">No hay productos cargados.</p>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import api from '../api'

interface Producto {
  id: number
  nombre: string
  marca: string
  precio: number
  stock: number
  stockMinimo: number
  activo: boolean
  stockBajo: boolean
}

const productos = ref<Producto[]>([])
const error = ref('')
const form = ref({ nombre: '', marca: '', precio: 0, stock: 0, stockMinimo: 0 })

async function cargarProductos() {
  try {
    const res = await api.get('/productos')
    productos.value = res.data
  } catch {
    error.value = 'Error al cargar productos. ¿El backend está corriendo?'
  }
}

async function crearProducto() {
  try {
    await api.post('/productos', form.value)
    form.value = { nombre: '', marca: '', precio: 0, stock: 0, stockMinimo: 0 }
    await cargarProductos()
  } catch {
    error.value = 'Error al crear el producto.'
  }
}

onMounted(cargarProductos)
</script>
