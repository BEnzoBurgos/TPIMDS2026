<template>
  <div class="page">
    <h1>Kits</h1>

    <form class="form-card" @submit.prevent="crearKit">
      <h2>Nuevo Kit</h2>
      <div class="form-grid">
        <input v-model="form.nombre" placeholder="Nombre" required />
        <input v-model="form.descripcion" placeholder="Descripción" required />
        <input v-model.number="form.precio" type="number" step="0.01" placeholder="Precio" required />
      </div>
      <button type="submit">Crear kit</button>
    </form>

    <div v-if="error" class="error">{{ error }}</div>

    <div class="grid">
      <div v-for="kit in kits" :key="kit.id" class="card">
        <div class="card-header">
          <strong>{{ kit.nombre }}</strong>
          <span class="badge" :class="kit.activo ? 'activo' : 'inactivo'">
            {{ kit.activo ? 'Activo' : 'Inactivo' }}
          </span>
        </div>
        <p>{{ kit.descripcion }}</p>
        <p>Precio: ${{ kit.precio.toFixed(2) }}</p>

        <div class="productos-kit">
          <strong>Productos en el kit:</strong>
          <ul>
            <li v-for="p in kit.productos" :key="p.id">
              {{ p.nombre }} ({{ p.marca }})
              <button class="btn-danger-sm" @click="quitarProducto(kit.id, p.id)">Quitar</button>
            </li>
          </ul>
          <p v-if="kit.productos.length === 0">Sin productos</p>
        </div>

        <div class="kit-actions">
          <select v-model="productoSeleccionado[kit.id]">
            <option disabled value="">Agregar producto...</option>
            <option v-for="p in todosProductos" :key="p.id" :value="p.id">
              {{ p.nombre }} — {{ p.marca }}
            </option>
          </select>
          <button @click="agregarProducto(kit.id)">Agregar</button>
        </div>

        <button v-if="kit.activo" class="btn-danger" @click="darDeBaja(kit.id)">
          Dar de baja
        </button>
      </div>
    </div>

    <p v-if="kits.length === 0 && !error">No hay kits cargados.</p>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import api from '../api'

interface ProductoEnKit {
  id: number
  nombre: string
  marca: string
}

interface Kit {
  id: number
  nombre: string
  descripcion: string
  precio: number
  activo: boolean
  productos: ProductoEnKit[]
}

interface Producto {
  id: number
  nombre: string
  marca: string
}

const kits = ref<Kit[]>([])
const todosProductos = ref<Producto[]>([])
const productoSeleccionado = ref<Record<number, number | ''>>({})
const error = ref('')
const form = ref({ nombre: '', descripcion: '', precio: 0 })

async function cargarKits() {
  try {
    const res = await api.get('/kits')
    kits.value = res.data
  } catch {
    error.value = 'Error al cargar kits. ¿El backend está corriendo?'
  }
}

async function cargarProductos() {
  try {
    const res = await api.get('/productos')
    todosProductos.value = res.data
  } catch {}
}

async function crearKit() {
  try {
    await api.post('/kits', form.value)
    form.value = { nombre: '', descripcion: '', precio: 0 }
    await cargarKits()
  } catch {
    error.value = 'Error al crear el kit.'
  }
}

async function agregarProducto(kitId: number) {
  const productoId = productoSeleccionado.value[kitId]
  if (!productoId) return
  try {
    await api.post(`/kits/${kitId}/productos/${productoId}`)
    productoSeleccionado.value[kitId] = ''
    await cargarKits()
  } catch (e: any) {
    error.value = e?.response?.data?.message || 'Error al agregar producto.'
  }
}

async function quitarProducto(kitId: number, productoId: number) {
  try {
    await api.delete(`/kits/${kitId}/productos/${productoId}`)
    await cargarKits()
  } catch (e: any) {
    error.value = e?.response?.data?.message || 'El kit debe tener al menos un producto.'
  }
}

async function darDeBaja(kitId: number) {
  try {
    await api.patch(`/kits/${kitId}/baja`)
    await cargarKits()
  } catch {
    error.value = 'Error al dar de baja el kit.'
  }
}

onMounted(async () => {
  await cargarKits()
  await cargarProductos()
})
</script>
