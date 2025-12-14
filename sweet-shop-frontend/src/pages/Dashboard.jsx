import { useEffect, useState } from "react";
import { getSweets } from "../api/api";
import SweetCard from "../components/SweetCard";

export default function Dashboard() {
  const [sweets, setSweets] = useState([]);
  const [search, setSearch] = useState("");

  useEffect(() => {
    getSweets()
      .then(setSweets)
      .catch(err => console.error(err));
  }, []);

  const filtered = sweets.filter(s =>
    s.name.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div>
      <h2>Sweets</h2>

      <input
        placeholder="Search sweets"
        value={search}
        onChange={e => setSearch(e.target.value)}
      />

      {filtered.map(s => (
        <SweetCard key={s.id} sweet={s} />
      ))}
    </div>
  );
}