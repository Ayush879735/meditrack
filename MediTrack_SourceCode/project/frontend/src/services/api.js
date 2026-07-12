import axios from "axios";

const API_BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080/api";

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: { "Content-Type": "application/json" },
});

// Attach JWT token to every request automatically
api.interceptors.request.use((config) => {
  const token = localStorage.getItem("meditrack_token");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Auto logout on 401
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem("meditrack_token");
      window.location.href = "/login";
    }
    return Promise.reject(error);
  }
);

export const authAPI = {
  register: (data) => api.post("/auth/register", data),
  login: (data) => api.post("/auth/login", data),
};

export const medicationAPI = {
  getAll: () => api.get("/medications"),
  add: (data) => api.post("/medications", data),
  remove: (id) => api.delete(`/medications/${id}`),
  markDose: (doseLogId, status) =>
    api.patch(`/medications/dose-logs/${doseLogId}?status=${status}`),
};

export const healthMetricAPI = {
  getAll: () => api.get("/health-metrics"),
  add: (data) => api.post("/health-metrics", data),
  getByType: (type) => api.get(`/health-metrics/type/${type}`),
};

export default api;
