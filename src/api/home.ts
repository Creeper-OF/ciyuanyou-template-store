import type { ContactPayload, TemplateCategory, TemplateItem } from "../types/home";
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

export async function submitContact(payload: ContactPayload): Promise<{ id: string }> {
  return request<{ id: string }>("/contacts", {
    method: "POST",
    body: JSON.stringify(payload),
  });
}
