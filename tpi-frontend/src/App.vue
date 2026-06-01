<template>
  <div>
    <nav class="navbar">
      <span class="brand">Body Painting</span>
      <RouterLink to="/productos">Productos</RouterLink>
      <RouterLink to="/kits">Kits</RouterLink>
    </nav>
    <RouterView />
  </div>
</template>

<script setup lang="ts">
import { RouterLink, RouterView } from 'vue-router'
</script>
