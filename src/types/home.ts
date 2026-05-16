export type TemplateCategory = "all" | "enterprise" | "commerce" | "blog" | "server" | "auth";

export interface SiteStats {
  label: string;
  value: string;
}

export interface TemplateItem {
  id: number;
  slug: string;
  title: string;
  category: Exclude<TemplateCategory, "all">;
  tone: string;
  summary: string;
  description: string;
  price: number;
  badge: string;
  version: string;
  compatibility: string;
  accent: string;
  palette: string[];
  pages: string[];
  features: string[];
  demoUrl?: string;
  purchaseUrl?: string;
}

export interface PricingPlan {
  id: string;
  name: string;
  price: string;
  subtitle: string;
  features: string[];
  featured?: boolean;
}

export interface ContactPayload {
  projectName: string;
  templateId?: number;
  planId: string;
  contact: string;
  message: string;
}
