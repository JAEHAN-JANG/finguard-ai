<script setup lang="ts">
import { computed, ref } from "vue";
import AuditTrail from "./components/AuditTrail.vue";
import DocumentIntake from "./components/DocumentIntake.vue";
import FindingsPanel from "./components/FindingsPanel.vue";
import { createReview, generateReport, updateFindingStatus } from "./stores/reviewApi";
import type { FindingStatus, ReviewRun } from "./types/review";

const title = ref("Sample credit campaign");
const text = ref("Approval is guaranteed for a limited time. Account number should not appear in review copy.");
const review = ref<ReviewRun | null>(null);
const reportText = ref("");
const loading = ref(false);
const error = ref("");

const highPriorityCount = computed(() => review.value?.findings.filter((finding) => finding.severity === "HIGH").length ?? 0);

async function runReview() {
  loading.value = true;
  error.value = "";
  try {
    review.value = await createReview(title.value, text.value);
    reportText.value = "";
  } catch (cause) {
    error.value = cause instanceof Error ? cause.message : "Unable to create review.";
  } finally {
    loading.value = false;
  }
}

async function changeStatus(findingId: string, status: FindingStatus) {
  if (!review.value) return;
  loading.value = true;
  error.value = "";
  try {
    review.value = await updateFindingStatus(review.value.id, findingId, status);
  } catch (cause) {
    error.value = cause instanceof Error ? cause.message : "Unable to update finding.";
  } finally {
    loading.value = false;
  }
}

async function exportReport() {
  if (!review.value) return;
  loading.value = true;
  error.value = "";
  try {
    const report = await generateReport(review.value.id);
    review.value = report.review;
    reportText.value = report.reportText;
    downloadTextFile(`${report.review.documentTitle}-finguard-report.txt`, report.reportText);
  } catch (cause) {
    error.value = cause instanceof Error ? cause.message : "Unable to generate report.";
  } finally {
    loading.value = false;
  }
}

function downloadTextFile(fileName: string, content: string) {
  const blob = new Blob([content], { type: "text/plain;charset=utf-8" });
  const url = URL.createObjectURL(blob);
  const link = document.createElement("a");
  link.href = url;
  link.download = fileName.replace(/[^\w.-]+/g, "-").toLowerCase();
  link.click();
  URL.revokeObjectURL(url);
}
</script>

<template>
  <main>
    <header class="topbar">
      <div>
        <p class="eyebrow">FinGuard AI</p>
        <h1>Financial compliance review workspace</h1>
      </div>
      <p>Advisory AI findings with source text, suggested remediation, and human review status.</p>
    </header>

    <section class="summary">
      <div>
        <span>Review status</span>
        <strong>{{ review?.status.replaceAll("_", " ") ?? "Not started" }}</strong>
      </div>
      <div>
        <span>Findings</span>
        <strong>{{ review?.findings.length ?? 0 }}</strong>
      </div>
      <div>
        <span>High priority</span>
        <strong>{{ highPriorityCount }}</strong>
      </div>
    </section>

    <p v-if="error" class="error">{{ error }}</p>

    <div class="workspace">
      <DocumentIntake v-model:title="title" v-model:text="text" :loading="loading" @submit="runReview" />

      <div class="review-column">
        <FindingsPanel
          v-if="review"
          :findings="review.findings"
          :loading="loading"
          @status-change="changeStatus"
        />
        <section v-else class="panel empty">
          <h2>No review yet</h2>
          <p>Submit text to generate structured advisory findings. Final decisions remain with a human reviewer.</p>
        </section>

        <section v-if="review" class="panel report-panel">
          <div class="panel-header">
            <div>
              <p class="eyebrow">Report</p>
              <h2>Advisory export</h2>
            </div>
            <button :disabled="loading" type="button" @click="exportReport">
              {{ loading ? "Preparing..." : "Download report" }}
            </button>
          </div>
          <p>
            Export an advisory review report that includes findings, source text, severity, status, reasoning,
            suggested fixes, and a report-generation audit event.
          </p>
          <p class="sensitive-note">
            Reports may contain sensitive source text. Share exported files only with authorized reviewers.
          </p>
          <pre v-if="reportText">{{ reportText }}</pre>
        </section>

        <AuditTrail v-if="review" :events="review.auditEvents" />
      </div>
    </div>
  </main>
</template>
