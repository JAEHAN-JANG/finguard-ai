<script setup lang="ts">
import type { Finding, FindingStatus } from "../types/review";

defineProps<{
  findings: Finding[];
  loading: boolean;
}>();

defineEmits<{
  statusChange: [findingId: string, status: FindingStatus];
}>();

const statuses: FindingStatus[] = ["ACCEPTED", "REJECTED", "RESOLVED"];
</script>

<template>
  <section class="panel">
    <div class="panel-header">
      <div>
        <p class="eyebrow">Human review queue</p>
        <h2>Findings</h2>
      </div>
      <strong>{{ findings.length }}</strong>
    </div>

    <article v-for="finding in findings" :key="finding.id" class="finding">
      <div class="finding-meta">
        <span :class="['severity', finding.severity.toLowerCase()]">{{ finding.severity }}</span>
        <span>{{ finding.category.replaceAll("_", " ") }}</span>
        <span>{{ finding.status.replaceAll("_", " ") }}</span>
      </div>
      <blockquote>{{ finding.sourceText }}</blockquote>
      <p>{{ finding.reason }}</p>
      <div class="fix">
        <span>Suggested remediation</span>
        <p>{{ finding.suggestedFix }}</p>
      </div>
      <div class="actions">
        <button
          v-for="status in statuses"
          :key="status"
          :disabled="loading || finding.status === status"
          type="button"
          @click="$emit('statusChange', finding.id, status)"
        >
          {{ status.replaceAll("_", " ") }}
        </button>
      </div>
    </article>
  </section>
</template>

