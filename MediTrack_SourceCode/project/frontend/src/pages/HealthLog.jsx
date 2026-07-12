import { useEffect, useState } from "react";
import { LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer } from "recharts";
import { healthMetricAPI } from "../services/api";

export default function HealthLog() {
  const [metrics, setMetrics] = useState([]);
  const [form, setForm] = useState({ type: "WEIGHT", primaryValue: "", secondaryValue: "", unit: "kg" });

  const load = () => healthMetricAPI.getAll().then((res) => setMetrics(res.data));
  useEffect(() => { load(); }, []);

  const handleAdd = async (e) => {
    e.preventDefault();
    await healthMetricAPI.add({ ...form, primaryValue: parseFloat(form.primaryValue) });
    setForm({ type: "WEIGHT", primaryValue: "", secondaryValue: "", unit: "kg" });
    load();
  };

  const chartData = metrics
    .filter((m) => m.type === "WEIGHT")
    .slice(0, 10)
    .reverse()
    .map((m) => ({ date: new Date(m.recordedAt).toLocaleDateString(), value: m.primaryValue }));

  return (
    <div className="health-log-page">
      <h1>Health Log</h1>
      <form className="health-form" onSubmit={handleAdd}>
        <select value={form.type} onChange={(e) => setForm({ ...form, type: e.target.value })}>
          <option value="WEIGHT">Weight</option>
          <option value="BLOOD_PRESSURE">Blood Pressure</option>
          <option value="BLOOD_SUGAR">Blood Sugar</option>
          <option value="HEART_RATE">Heart Rate</option>
        </select>
        <input placeholder="Value" required value={form.primaryValue}
          onChange={(e) => setForm({ ...form, primaryValue: e.target.value })} />
        <input placeholder="Unit" value={form.unit}
          onChange={(e) => setForm({ ...form, unit: e.target.value })} />
        <button type="submit">Log Entry</button>
      </form>

      <div className="chart-wrapper">
        <ResponsiveContainer width="100%" height={280}>
          <LineChart data={chartData}>
            <CartesianGrid strokeDasharray="3 3" />
            <XAxis dataKey="date" />
            <YAxis />
            <Tooltip />
            <Line type="monotone" dataKey="value" stroke="#2f6fed" strokeWidth={2} />
          </LineChart>
        </ResponsiveContainer>
      </div>
    </div>
  );
}
