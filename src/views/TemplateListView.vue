<script setup lang="ts">
import { computed, ref } from "vue";
import { RouterLink } from "vue-router";
import { templates } from "../data/homeMock";
import type { TemplateCategory } from "../types/home";

const selectedCategory = ref<TemplateCategory>("all");

const tabs: Array<{ label: string; value: TemplateCategory }> = [
  { label: "全部", value: "all" },
  { label: "企业站", value: "enterprise" },
  { label: "售卖页", value: "commerce" },
  { label: "博客", value: "blog" },
  { label: "服务器", value: "server" },
  { label: "系统前台", value: "auth" },
];

const filteredTemplates = computed(() => {
  if (selectedCategory.value === "all") {
    return templates;
  }

  return templates.filter((template) => template.category === selectedCategory.value);
});
</script>

<template>
  <main class="page">
    <section class="page-hero compact">
      <p class="eyebrow">Templates</p>
      <h1>模板货架</h1>
      <p>这里展示现成模板。购买、授权和更多参数进入详情页处理。</p>
    </section>

    <section class="section">
      <div class="tabs">
        <button
          v-for="tab in tabs"
          :key="tab.value"
          type="button"
          :class="{ active: selectedCategory === tab.value }"
          @click="selectedCategory = tab.value"
        >
          {{ tab.label }}
        </button>
      </div>

      <div class="template-grid">
        <article v-for="template in filteredTemplates" :key="template.id" class="template-card">
          <div class="template-cover" :style="{ '--accent': template.accent }">
            <span>{{ template.tone }}</span>
          </div>
          <div>
            <p>{{ template.badge }} · #{{ template.id }}</p>
            <h2>{{ template.title }}</h2>
            <strong>¥{{ template.price }}</strong>
            <p>{{ template.summary }}</p>
            <RouterLink :to="`/templates/${template.slug}`">查看详情</RouterLink>
          </div>
        </article>
      </div>
    </section>
  </main>
</template>
