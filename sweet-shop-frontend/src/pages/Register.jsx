import { register } from "../api/api";

export default function Register() {
  async function handleSubmit(e) {
    e.preventDefault();
    await register(
      e.target.email.value,
      e.target.password.value
    );
    alert("Registered successfully");
    window.location = "/";
  }

  return (
    <form onSubmit={handleSubmit}>
      <h2>Register</h2>
      <input name="email" placeholder="Email" />
      <input name="password" type="password" placeholder="Password" />
      <button>Register</button>
    </form>
  );
}