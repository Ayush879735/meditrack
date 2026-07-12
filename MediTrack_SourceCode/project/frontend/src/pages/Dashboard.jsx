import { useEffect, useState } from "react";
import { medicationAPI, healthMetricAPI } from "../services/api";
import { useAuth } from "../context/AuthContext";

export default function Dashboard() {
  const { user } = useAuth();
  const [medications, setMedications] = useState([]);
  const [metrics, setMetrics] = useState([]);

  useEffect(() => {
    medicationAPI.getAll().then((res) => setMedications(res.data));
    healthMetricAPI.getAll().then((res) => setMetrics(res.data.slice(0, 5)));
  }, []);

  const activeMeds = medications.filter((m) => m.active);

  return (
    <div className="dashboard">
      <h1>Hi {user?.fullName?.split(" ")[0]}, here's your day</h1>

      <div className="stat-cards">
        <div className="stat-card">
          <span className="stat-number">{activeMeds.length}</span>
          <span className="stat-label">Active Medications</span>
        </div>
        <div className="stat-card">
          <span className="stat-number">{metrics.length}</span>
          <span className="stat-label">Recent Health Logs</span>
        </div>
      </div>

      <section>
        <h2>Today's Medications</h2>
        <ul className="med-list">
          {activeMeds.map((med) => (
            <li key={med.id}>
              <strong>{med.medicineName}</strong> — {med.dosage} ({med.frequency})
            </li>
          ))}
          {activeMeds.length === 0 && <p>No active medications yet. Add one to get started.</p>}
        </ul>
      </section>
    </div>
  );
}
