<script setup lang="ts">
const title = defineModel<string>("title", { required: true });
const text = defineModel<string>("text", { required: true });

defineProps<{
  loading: boolean;
}>();

defineEmits<{
  submit: [];
}>();
</script>

<template>
  <form class="intake" @submit.prevent="$emit('submit')">
    <div>
      <label for="title">Document title</label>
      <input id="title" v-model="title" required maxlength="160" placeholder="Q3 savings account campaign" />
    </div>

    <div>
      <label for="text">Document text</label>
      <textarea
        id="text"
        v-model="text"
        required
        rows="12"
        placeholder="Paste financial marketing copy, scripts, or policy draft text here."
      />
    </div>

    <button :disabled="loading" type="submit">
      {{ loading ? "Reviewing..." : "Run advisory review" }}
    </button>
  </form>
</template>

