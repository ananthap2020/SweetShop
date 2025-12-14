import { addSweet } from "../api/api";

export default function Admin() {
  async function handleSubmit(e) {
    e.preventDefault();
    await addSweet({
      name: e.target.name.value,
      price: e.target.price.value,
      quantity: e.target.quantity.value
    });
    alert("Sweet added");
  }

  return (
    <form onSubmit={handleSubmit}>
      <h2>Admin Panel</h2>
      <input name="name" placeholder="Sweet Name" />
      <input name="price" placeholder="Price" />
      <input name="quantity" placeholder="Quantity" />
      <button>Add Sweet</button>
    </form>
  );
}