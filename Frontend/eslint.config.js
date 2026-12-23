import react from 'eslint-plugin-react'
export default [{
  files: ['src/**/*.{js,jsx}'],
  plugins: { react },
  languageOptions: {
    parserOptions: { ecmaFeatures: { jsx: true } },
    globals: { document: 'readonly', fetch: 'readonly', AbortSignal: 'readonly' }
  },
  rules: { 'no-undef': 'error', 'no-unused-vars': 'error', 'react/jsx-uses-vars': 'error', 'react/jsx-no-undef': 'error' }
}]
