<script setup lang="ts">
import { computed } from "vue";
import { RouterLink, useRoute } from "vue-router";
import { findTemplateBySlug } from "../utils/templates";

const route = useRoute();
const template = computed(() => findTemplateBySlug(route.params.slug));
</script>

<template>
  <main class="page">
    <section class="detail-hero" :style="{ '--accent': template.accent }">
      <div class="detail-preview">
        <span v-for="color in template.palette" :key="color" :style="{ background: color }"></span>
      </div>
      <div class="detail-copy">
        <p class="eyebrow">{{ template.badge }} · #{{ template.id }}</p>
        <h1>{{ template.title }}</h1>
        <p>{{ template.description }}</p>
        <div class="detail-actions">
          <RouterLink class="primary-button" :to="`/checkout/${template.slug}`">购买模板</RouterLink>
          <RouterLink class="secondary-button" to="/templates">返回列表</RouterLink>
        </div>
      </div>
    </section>

    <section class="section detail-meta">
      <article>
        <span>价格</span>
        <strong>¥{{ template.price }}</strong>
      </article>
      <article>
        <span>版本</span>
        <strong>{{ template.version }}</strong>
      </article>
      <article>
        <span>兼容性</span>
        <strong>{{ template.compatibility }}</strong>
      </article>
    </section>

    <section class="section two-column">
      <div>
        <p class="eyebrow">Pages</p>
        <h2>包含页面</h2>
        <ul class="tag-list">
          <li v-for="page in template.pages" :key="page">{{ page }}</li>
        </ul>
      </div>
      <div>
        <p class="eyebrow">Features</p>
        <h2>模板特性</h2>
        <ul class="tag-list">
          <li v-for="feature in template.features" :key="feature">{{ feature }}</li>
        </ul>
      </div>
    </section>
  </main>
</template>
