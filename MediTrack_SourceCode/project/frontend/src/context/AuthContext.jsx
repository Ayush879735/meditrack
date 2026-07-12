import { createContext, useContext, useState } from "react";
import { authAPI } from "../services/api";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => {
    const stored = localStorage.getItem("meditrack_user");
    return stored ? JSON.parse(stored) : null;
  });

  const login = async (credentials) => {
    const { data } = await authAPI.login(credentials);
    persistSession(data);
    return data;
  };

  const register = async (details) => {
    const { data } = await authAPI.register(details);
    persistSession(data);
    return data;
  };

  const persistSession = (data) => {
    localStorage.setItem("meditrack_token", data.token);
    const userInfo = { userId: data.userId, fullName: data.fullName, email: data.email };
    localStorage.setItem("meditrack_user", JSON.stringify(userInfo));
    setUser(userInfo);
  };

  const logout = () => {
    localStorage.removeItem("meditrack_token");
    localStorage.removeItem("meditrack_user");
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  );
}

export const useAuth = () => useContext(AuthContext);
