import { createRouter, createWebHistory } from "vue-router";
import HomeView from "./views/HomeView.vue";
import TemplateListView from "./views/TemplateListView.vue";
import TemplateDetailView from "./views/TemplateDetailView.vue";
import CheckoutView from "./views/CheckoutView.vue";
import StaticInfoView from "./views/StaticInfoView.vue";

const router = createRouter({
  history: createWebHistory(),
  scrollBehavior() {
    return { top: 0 };
  },
  routes: [
    { path: "/", name: "home", component: HomeView },
    { path: "/templates", name: "templates", component: TemplateListView },
    { path: "/templates/:slug", name: "template-detail", component: TemplateDetailView },
    { path: "/checkout/:slug", name: "checkout", component: CheckoutView },
    { path: "/pricing", name: "pricing", component: StaticInfoView, props: { page: "pricing" } },
    { path: "/api", name: "api", component: StaticInfoView, props: { page: "api" } },
  ],
});

export default router;
