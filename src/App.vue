<script setup lang="ts">
import { RouterLink, RouterView, useRoute } from "vue-router";
import brandLogoUrl from "../img/次元游大染坊.png";

const route = useRoute();
</script>

<template>
  <div class="app-shell">
    <header v-if="route.path !== '/'" class="page-header">
      <RouterLink class="brand compact" to="/" aria-label="大染坊，返回首页">
        <img class="page-brand-logo" :src="brandLogoUrl" alt="大染坊 次元游模板商店" />
      </RouterLink>
      <RouterLink class="page-header-link" to="/templates">模板列表</RouterLink>
    </header>

    <RouterView />

    <footer class="site-footer">
      <span>大染坊 by 次元游</span>
      <span>现成模板 · 多页面商店 · 后端接口预留</span>
    </footer>
  </div>
</template>
