import { useEffect, useState } from "react";
import { medicationAPI } from "../services/api";

export default function Medications() {
  const [medications, setMedications] = useState([]);
  const [form, setForm] = useState({ medicineName: "", dosage: "", frequency: "ONCE_DAILY", reminderTimes: ["08:00"] });

  const load = () => medicationAPI.getAll().then((res) => setMedications(res.data));
  useEffect(() => { load(); }, []);

  const handleAdd = async (e) => {
    e.preventDefault();
    await medicationAPI.add(form);
    setForm({ medicineName: "", dosage: "", frequency: "ONCE_DAILY", reminderTimes: ["08:00"] });
    load();
  };

  const handleRemove = async (id) => {
    await medicationAPI.remove(id);
    load();
  };

  return (
    <div className="medications-page">
      <h1>My Medications</h1>
      <form className="med-form" onSubmit={handleAdd}>
        <input placeholder="Medicine name" required value={form.medicineName}
          onChange={(e) => setForm({ ...form, medicineName: e.target.value })} />
        <input placeholder="Dosage (e.g. 500mg)" value={form.dosage}
          onChange={(e) => setForm({ ...form, dosage: e.target.value })} />
        <select value={form.frequency} onChange={(e) => setForm({ ...form, frequency: e.target.value })}>
          <option value="ONCE_DAILY">Once Daily</option>
          <option value="TWICE_DAILY">Twice Daily</option>
          <option value="THRICE_DAILY">Thrice Daily</option>
          <option value="WEEKLY">Weekly</option>
          <option value="AS_NEEDED">As Needed</option>
        </select>
        <button type="submit">Add Medication</button>
      </form>

      <table className="med-table">
        <thead><tr><th>Medicine</th><th>Dosage</th><th>Frequency</th><th>Status</th><th></th></tr></thead>
        <tbody>
          {medications.map((m) => (
            <tr key={m.id}>
              <td>{m.medicineName}</td>
              <td>{m.dosage}</td>
              <td>{m.frequency}</td>
              <td>{m.active ? "Active" : "Stopped"}</td>
              <td><button onClick={() => handleRemove(m.id)}>Remove</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
