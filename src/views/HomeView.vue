<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from "vue";
import { RouterLink } from "vue-router";
import brandLogoUrl from "../../img/次元游大染坊.png";
import { fetchTemplates } from "../api/home";
import { templates as mockTemplates, siteStats } from "../data/homeMock";

const activeIndex = ref(0);
const isPaused = ref(false);
const mobileNavOpen = ref(false);
const textDirection = ref<"up" | "down">("up");
const dragStartX = ref<number | null>(null);
const dragDeltaX = ref(0);
const suppressPanelClick = ref(false);
const templates = ref(mockTemplates);
const activeTemplate = computed(() => templates.value[activeIndex.value] ?? mockTemplates[0]);
const showcaseTemplates = computed(() => templates.value.slice(0, 5));
let carouselTimer: number | undefined;

const bubbleLinks = computed(() => [
  { label: "模板", to: "/templates", color: "#7fc8ff", className: "bubble-a" },
  { label: "价格", to: "/pricing", color: "#ffd66e", className: "bubble-b" },
  { label: "接口", to: "/api", color: "#bfa7ff", className: "bubble-c" },
  { label: "购买", to: `/checkout/${activeTemplate.value.slug}`, color: "#8fe6c8", className: "bubble-d" },
]);

function activate(index: number) {
  if (suppressPanelClick.value) {
    suppressPanelClick.value = false;
    return;
  }

  if (index === activeIndex.value) {
    return;
  }

  textDirection.value = index > activeIndex.value ? "down" : "up";
  activeIndex.value = index;
}

function goToIndex(index: number) {
  const total = showcaseTemplates.value.length;
  const nextIndex = (index + total) % total;

  if (nextIndex === activeIndex.value) {
    return;
  }

  textDirection.value = nextIndex > activeIndex.value ? "down" : "up";
  activeIndex.value = nextIndex;
}

function nextTemplate() {
  if (isPaused.value) {
    return;
  }

  const nextIndex = (activeIndex.value + 1) % showcaseTemplates.value.length;
  textDirection.value = "down";
  activeIndex.value = nextIndex;
}

function pauseCarousel() {
  isPaused.value = true;
}

function resumeCarousel() {
  isPaused.value = false;
}

function toggleMobileNav() {
  mobileNavOpen.value = !mobileNavOpen.value;
}

function closeMobileNav() {
  mobileNavOpen.value = false;
}

function startDrag(event: PointerEvent) {
  dragStartX.value = event.clientX;
  dragDeltaX.value = 0;
  pauseCarousel();
}

function moveDrag(event: PointerEvent) {
  if (dragStartX.value === null) {
    return;
  }

  dragDeltaX.value = event.clientX - dragStartX.value;
}

function endDrag() {
  if (dragStartX.value === null) {
    return;
  }

  const threshold = 42;

  if (Math.abs(dragDeltaX.value) > threshold) {
    suppressPanelClick.value = true;
    goToIndex(activeIndex.value + (dragDeltaX.value < 0 ? 1 : -1));
  }

  dragStartX.value = null;
  dragDeltaX.value = 0;
  resumeCarousel();
}

function panelStyle(index: number, accent: string) {
  const active = activeIndex.value;
  const distance = index - active;

  if (index === active) {
    return {
      "--panel-color": accent,
      "--mobile-stack": 0,
      "--mobile-z": 10,
    };
  }

  return {
    "--panel-color": accent,
    "--mobile-stack": index < active ? active - index - 1 : index - active - 1,
    "--mobile-z": 6 - Math.abs(distance),
  };
}

onMounted(() => {
  fetchTemplates()
    .then((items) => {
      if (items.length > 0) {
        templates.value = items;
        activeIndex.value = 0;
      }
    })
    .catch(() => {
      templates.value = mockTemplates;
    });

  carouselTimer = window.setInterval(nextTemplate, 3600);
});

onBeforeUnmount(() => {
  if (carouselTimer) {
    window.clearInterval(carouselTimer);
  }
});
</script>

<template>
  <main>
    <section class="home-hero">
      <div class="hero-stage">
        <div
          class="hero-art"
          :style="{ '--accent': activeTemplate.accent }"
          @mouseenter="pauseCarousel"
          @mouseleave="resumeCarousel"
          @focusin="pauseCarousel"
          @focusout="resumeCarousel"
          @pointerdown="startDrag"
          @pointermove="moveDrag"
          @pointerup="endDrag"
          @pointercancel="endDrag"
        >
          <div
            v-for="(template, index) in showcaseTemplates"
            :key="template.id"
            class="slant-panel"
            :class="{
              active: activeIndex === index,
              before: index < activeIndex,
              after: index > activeIndex,
            }"
            :style="panelStyle(index, template.accent)"
            @click="activate(index)"
            @keydown.enter="activate(index)"
            @keydown.space.prevent="activate(index)"
            tabindex="0"
          >
            <div class="panel-inner">
              <span>{{ template.tone }}</span>
              <strong>{{ template.title }}</strong>
              <small>{{ template.badge }}</small>
            </div>
          </div>
        </div>

        <aside class="hero-copy" @mouseenter="pauseCarousel" @mouseleave="resumeCarousel">
          <RouterLink class="home-brand-bubble" to="/" aria-label="大染坊，次元游模板商店">
            <img :src="brandLogoUrl" alt="大染坊 次元游模板商店" />
          </RouterLink>
          <button
            class="mobile-nav-toggle"
            type="button"
            :aria-expanded="mobileNavOpen"
            aria-controls="home-bubble-nav"
            aria-label="展开首页导航"
            @click="toggleMobileNav"
          >
            <span>导航</span>
          </button>
          <nav
            id="home-bubble-nav"
            class="bubble-nav"
            :class="{ open: mobileNavOpen }"
            aria-label="首页导航"
          >
            <RouterLink
              v-for="link in bubbleLinks"
              :key="link.label"
              class="bubble-link"
              :class="link.className"
              :style="{ '--bubble-color': link.color }"
              :to="link.to"
              @click="closeMobileNav"
            >
              {{ link.label }}
            </RouterLink>
          </nav>
          <div class="hero-copy-roller">
            <Transition :name="textDirection === 'up' ? 'copy-roll-up' : 'copy-roll-down'">
              <div :key="activeTemplate.id" class="hero-copy-inner">
                <p class="eyebrow">Template Store</p>
                <h1>{{ activeTemplate.title }}</h1>
                <h2>{{ activeTemplate.tone }} · {{ activeTemplate.badge }}</h2>
                <p>{{ activeTemplate.description }}</p>
              </div>
            </Transition>
          </div>
          <div class="hero-actions">
            <RouterLink class="primary-button" :to="`/templates/${activeTemplate.slug}`">查看详情</RouterLink>
            <RouterLink class="secondary-button" to="/templates">全部模板</RouterLink>
          </div>
        </aside>
      </div>

      <div
        class="template-dots"
        aria-label="模板切换"
        @mouseenter="pauseCarousel"
        @mouseleave="resumeCarousel"
        @focusin="pauseCarousel"
        @focusout="resumeCarousel"
      >
        <button
          v-for="(template, index) in showcaseTemplates"
          :key="template.id"
          type="button"
          :class="{ active: activeIndex === index }"
          :style="{ '--dot-color': template.accent }"
          @mouseenter="activate(index)"
          @focus="activate(index)"
          @click="activate(index)"
        >
          <span>{{ template.title }}</span>
        </button>
      </div>
    </section>

    <section class="stats-row">
      <article v-for="stat in siteStats" :key="stat.label">
        <span>{{ stat.label }}</span>
        <strong>{{ stat.value }}</strong>
      </article>
    </section>

    <section class="section">
      <div class="section-heading">
        <p class="eyebrow">Featured</p>
        <h2>像游戏产品页一样展示模板，但购买留到详情页完成。</h2>
      </div>
      <div class="feature-list">
        <article>
          <span>01</span>
          <h3>首页只负责种草</h3>
          <p>大图展示、模板切换和简介引导用户进入详情页。</p>
        </article>
        <article>
          <span>02</span>
          <h3>模板页负责筛选</h3>
          <p>按企业站、售卖页、博客、服务器、系统前台分类浏览。</p>
        </article>
        <article>
          <span>03</span>
          <h3>购买页留给后端</h3>
          <p>订单、授权、联系方式和支付流程都预留接口边界。</p>
        </article>
      </div>
    </section>
  </main>
</template>
