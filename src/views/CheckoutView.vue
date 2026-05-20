<script setup lang="ts">
import { computed, onMounted, ref, watch } from "vue";
import { useRoute } from "vue-router";
import { createOrder, fetchPricingPlans, fetchTemplateBySlug } from "../api/home";
import { pricingPlans as mockPricingPlans } from "../data/homeMock";
import type { PricingPlan, TemplateItem } from "../types/home";
import { findTemplateBySlug } from "../utils/templates";

const route = useRoute();
const slug = computed(() => (Array.isArray(route.params.slug) ? route.params.slug[0] : route.params.slug) ?? "");
const pricingPlans = ref<PricingPlan[]>(mockPricingPlans);
const template = ref<TemplateItem>(findTemplateBySlug(route.params.slug));
const result = ref("");
const form = ref({
  planId: "standard",
  name: "",
  contact: "",
  note: "",
});

async function loadCheckoutData() {
  template.value = findTemplateBySlug(route.params.slug);

  try {
    const [templateItem, plans] = await Promise.all([
      slug.value ? fetchTemplateBySlug(slug.value) : Promise.resolve(template.value),
      fetchPricingPlans(),
    ]);

    template.value = templateItem;
    pricingPlans.value = plans.length > 0 ? plans : mockPricingPlans;
  } catch {
    template.value = findTemplateBySlug(route.params.slug);
    pricingPlans.value = mockPricingPlans;
  }
}

async function submitOrder() {
  const plan = pricingPlans.value.find((item) => item.id === form.value.planId);

  try {
    const order = await createOrder({
      templateSlug: template.value.slug,
      templateId: template.value.id,
      planId: form.value.planId,
      projectName: form.value.name,
      contact: form.value.contact,
      note: form.value.note,
    });

    result.value = order.message ?? `订单已创建：${order.id}，状态 ${order.status}`;
  } catch {
    result.value = `订单草稿：${template.value.title}，${plan?.name ?? "标准成布"}，联系方式 ${form.value.contact || "待补充"}`;
  }
}

watch(slug, loadCheckoutData);
onMounted(loadCheckoutData);
</script>

<template>
  <main class="page">
    <section class="checkout-layout">
      <aside class="order-summary" :style="{ '--accent': template.accent }">
        <p class="eyebrow">Checkout</p>
        <h1>{{ template.title }}</h1>
        <strong>¥{{ template.price }}</strong>
        <p>{{ template.summary }}</p>
      </aside>

      <form class="order-form" @submit.prevent="submitOrder">
        <label>
          授权档位
          <select v-model="form.planId">
            <option v-for="plan in pricingPlans" :key="plan.id" :value="plan.id">
              {{ plan.name }} · {{ plan.price }}
            </option>
          </select>
        </label>
        <label>
          项目名称
          <input v-model="form.name" type="text" placeholder="例如：某某服务器官网" />
        </label>
        <label>
          联系方式
          <input v-model="form.contact" type="text" placeholder="QQ / 微信 / 邮箱" />
        </label>
        <label>
          备注
          <textarea v-model="form.note" placeholder="部署方式、是否后续接接口等"></textarea>
        </label>
        <button type="submit">生成订单草稿</button>
        <p>{{ result }}</p>
      </form>
    </section>
  </main>
</template>
