export default function SweetCard({ sweet }) {
  return (
    <div className="card">
      <h3>{sweet.name}</h3>
      <p>₹{sweet.price}</p>
      <p>Quantity: {sweet.quantity}</p>
      <button disabled={sweet.quantity === 0}>
        {sweet.quantity === 0 ? "Out of Stock" : "Purchase"}
      </button>
    </div>
  );
}