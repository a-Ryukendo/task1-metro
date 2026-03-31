import { useState } from "react";

const API_BASE = "http://localhost:8080/api/tickets";

const STATIONS = [
  "A","B","C","D","E","F","G","H","I","J",
  "K","L","M","N","O","P","Q","R","S","T",
];

function App() {
  const [source, setSource] = useState("A");
  const [destination, setDestination] = useState("B");
  const [ticketId, setTicketId] = useState("");
  const [ticketInfo, setTicketInfo] = useState(null);
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");

  async function callApi(path, body) {
    setError("");
    try {
      const res = await fetch(`${API_BASE}${path}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body),
      });
      const data = await res.json();
      if (!res.ok) {
        setError(data.message || "Request failed");
        return null;
      }
      setTicketInfo(data);
      setMessage(data.message || "");
      if (data.ticketId) setTicketId(data.ticketId);
      return data;
    } catch (e) {
      setError("Network error", e);
      return null;
    }
  }

  const handleBuy = () => {
    callApi("/buy", { source, destination });
  };

  const handleEntry = () => {
    if (!ticketId) {
      setError("Enter ticket id first");
      return;
    }
    callApi("/entry", { ticketId });
  };

  const handleExit = () => {
    if (!ticketId) {
      setError("Enter ticket id first");
      return;
    }
    callApi("/exit", { ticketId });
  };

  return (
    <div style={{ maxWidth: 600, margin: "40px auto", fontFamily: "sans-serif" }}>
      <h1>Metro Ticket Booking</h1>

      <h2>Buy Ticket</h2>
      <div style={{ display: "flex", gap: 10, marginBottom: 10 }}>
        <select value={source} onChange={e => setSource(e.target.value)}>
          {STATIONS.map(s => <option key={s} value={s}>{s}</option>)}
        </select>
        <select value={destination} onChange={e => setDestination(e.target.value)}>
          {STATIONS.map(s => <option key={s} value={s}>{s}</option>)}
        </select>
        <button onClick={handleBuy}>Buy</button>
      </div>

      <h2>Use Ticket</h2>
      <div style={{ display: "flex", gap: 10, marginBottom: 10 }}>
        <input
          style={{ flex: 1 }}
          placeholder="Ticket ID"
          value={ticketId}
          onChange={e => setTicketId(e.target.value)}
        />
        <button onClick={handleEntry}>Validate Entry</button>
        <button onClick={handleExit}>Validate Exit</button>
      </div>

      {message && (
        <div style={{ marginTop: 10, color: "green" }}>
          {message}
        </div>
      )}
      {error && (
        <div style={{ marginTop: 10, color: "red" }}>
          {error}
        </div>
      )}

      {ticketInfo && (
        <div style={{ marginTop: 20, padding: 10, border: "1px solid #ccc" }}>
          <h3>Ticket Details</h3>
          <p><strong>ID:</strong> {ticketInfo.ticketId}</p>
          <p><strong>From:</strong> {ticketInfo.sourceStation}</p>
          <p><strong>To:</strong> {ticketInfo.destinationStation}</p>
          <p><strong>Fare:</strong> {ticketInfo.fare}</p>
          <p><strong>Status:</strong> {ticketInfo.status}</p>
          <p><strong>Created At:</strong> {ticketInfo.createdAt}</p>
          <p><strong>Expires At:</strong> {ticketInfo.expiresAt}</p>
          <p><strong>Entry Used At:</strong> {ticketInfo.entryUsedAt || "-"}</p>
          <p><strong>Exit Used At:</strong> {ticketInfo.exitUsedAt || "-"}</p>
        </div>
      )}
    </div>
  );
}

export default App;