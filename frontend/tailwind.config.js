/** @type {import('tailwindcss').Config} */
export default {
  content: ["./index.html", "./src/**/*.{vue,ts}"],
  theme: {
    extend: {
      colors: {
        ink: "#17202a",
        paper: "#f7f8fb",
        line: "#d8dee8",
        trust: "#2563eb",
        review: "#0f766e",
        warning: "#b45309"
      }
    }
  },
  plugins: []
};

