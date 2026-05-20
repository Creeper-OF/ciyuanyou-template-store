<script setup lang="ts">
import { onMounted, ref } from "vue";
import { fetchPricingPlans } from "../api/home";
import { pricingPlans as mockPricingPlans } from "../data/homeMock";
import type { PricingPlan } from "../types/home";

defineProps<{ page: "pricing" | "api" }>();

const pricingPlans = ref<PricingPlan[]>(mockPricingPlans);

onMounted(async () => {
  try {
    const items = await fetchPricingPlans();
    pricingPlans.value = items.length > 0 ? items : mockPricingPlans;
  } catch {
    pricingPlans.value = mockPricingPlans;
  }
});
</script>

<template>
  <main class="page">
    <section v-if="page === 'pricing'" class="section">
      <p class="eyebrow">Pricing</p>
      <h1>价格档位</h1>
      <div class="pricing-grid">
        <article v-for="plan in pricingPlans" :key="plan.id" class="price-card">
          <p>{{ plan.name }}</p>
          <h2>{{ plan.price }}</h2>
          <span>{{ plan.subtitle }}</span>
          <ul>
            <li v-for="feature in plan.features" :key="feature">{{ feature }}</li>
          </ul>
        </article>
      </div>
    </section>

    <section v-else class="section">
      <p class="eyebrow">API</p>
      <h1>接口边界</h1>
      <div class="api-list">
        <article>
          <strong>GET /templates</strong>
          <p>模板列表、分类、价格、色板和演示地址。</p>
        </article>
        <article>
          <strong>GET /templates/:id</strong>
          <p>模板详情、页面清单、功能点和购买参数。</p>
        </article>
        <article>
          <strong>POST /orders</strong>
          <p>创建订单草稿，后续可接支付和下载授权。</p>
        </article>
      </div>
    </section>
  </main>
</template>
