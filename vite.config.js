import { defineConfig } from 'vite';
import { resolve } from 'path';

export default defineConfig({
  base: '/',
  server: {
    port: 3000,
    strictPort: true,
    open: false,
    host: true
  },
  build: {
    outDir: 'dist',
    sourcemap: true,
    rollupOptions: {
      input: {
        main: resolve(__dirname, 'index.html'),
        'bestgym/index': resolve(__dirname, 'bestgym/index.html'),
        'best-gym/index': resolve(__dirname, 'best-gym/index.html'),
        'diribitor/index': resolve(__dirname, 'diribitor/index.html'),
        'smas/index': resolve(__dirname, 'smas/index.html'),
        'tugazenship/index': resolve(__dirname, 'tugazenship/index.html'),
        'privacy/index': resolve(__dirname, 'privacy/index.html')
      }
    }
  }
});
