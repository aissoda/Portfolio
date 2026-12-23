import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  build: {
    outDir: '../src/main/resources/static/app',
    emptyOutDir: true,
    rollupOptions: {
      input: 'src/entries/sidebar.tsx',
      output: {
        entryFileNames: 'sidebar.js',
        assetFileNames:'[name][extname]',
      },
    },
  },
})
