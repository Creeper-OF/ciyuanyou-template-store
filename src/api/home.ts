import type { ContactPayload, PricingPlan, TemplateCategory, TemplateItem } from "../types/home";
import { request } from "./client";

export interface TemplateQuery {
  category?: TemplateCategory | "all";
}

export async function fetchTemplates(query: TemplateQuery = {}): Promise<TemplateItem[]> {
  const search = new URLSearchParams();

  if (query.category && query.category !== "all") {
    search.set("category", query.category);
  }

  const suffix = search.toString() ? `?${search.toString()}` : "";
  return request<TemplateItem[]>(`/templates${suffix}`);
}

export async function fetchTemplateBySlug(slug: string): Promise<TemplateItem> {
  return request<TemplateItem>(`/templates/${slug}`);
}

export async function fetchPricingPlans(): Promise<PricingPlan[]> {
  return request<PricingPlan[]>("/pricing-plans");
}

export interface CreateOrderPayload {
  templateSlug: string;
  templateId?: number;
  planId: string;
  projectName: string;
  contact: string;
  note?: string;
}

export interface CreateOrderResponse {
  id: string;
  status: string;
  message?: string;
}

export async function createOrder(payload: CreateOrderPayload): Promise<CreateOrderResponse> {
  return request<CreateOrderResponse>("/orders", {
    method: "POST",
    body: JSON.stringify(payload),
  });
}

export async function submitContact(payload: ContactPayload): Promise<{ id: string }> {
  return request<{ id: string }>("/contacts", {
    method: "POST",
    body: JSON.stringify(payload),
  });
}
