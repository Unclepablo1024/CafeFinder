import axios from 'axios'

// Configure axios defaults - use environment variable or fallback to proxy
// In production, VITE_API_URL must be set to your backend URL
const API_URL = import.meta.env.VITE_API_URL || (import.meta.env.DEV ? '' : '')
axios.defaults.baseURL = API_URL
axios.defaults.headers.common['Content-Type'] = 'application/json'

// Add response interceptor to handle errors globally
axios.interceptors.response.use(
  (response) => response,
  async (error) => {
    const originalRequest = error.config
    
    if (error.response?.status === 401 && !originalRequest._retry) {
      originalRequest._retry = true
      
      // Token expired or invalid - redirect to login
      // Note: Refresh endpoint not implemented, so we just redirect on 401
      localStorage.removeItem('token')
      localStorage.removeItem('user')
      delete axios.defaults.headers.common['Authorization']
      window.location.href = '/login'
    }
    
    return Promise.reject(error)
  }
)

export default axios
