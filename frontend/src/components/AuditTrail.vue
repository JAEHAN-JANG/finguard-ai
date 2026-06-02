<script setup lang="ts">
import type { AuditEvent } from "../types/review";

defineProps<{
  events: AuditEvent[];
}>();
</script>

<template>
  <section class="panel">
    <div class="panel-header">
      <div>
        <p class="eyebrow">Traceability</p>
        <h2>Audit trail</h2>
      </div>
    </div>
    <ol class="audit-list">
      <li v-for="event in events" :key="event.id">
        <time>{{ new Date(event.occurredAt).toLocaleString() }}</time>
        <strong>{{ event.action.replaceAll("_", " ") }}</strong>
        <p>{{ event.detail }}</p>
      </li>
    </ol>
  </section>
</template>

