import { templates } from "../data/homeMock";

export function findTemplateBySlug(slug: string | string[] | undefined) {
  const normalized = Array.isArray(slug) ? slug[0] : slug;
  return templates.find((template) => template.slug === normalized) ?? templates[0];
}
