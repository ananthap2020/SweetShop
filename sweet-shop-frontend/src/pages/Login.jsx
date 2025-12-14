import { login } from "../api/api";

export default function Login() {
  async function handleSubmit(e) {
    e.preventDefault();
    const token = await login(
      e.target.email.value,
      e.target.password.value
    );
    localStorage.setItem("token", token);
    window.location = "/dashboard";
  }

  return (
    <form onSubmit={handleSubmit}>
      <h2>Login</h2>
      <input name="email" placeholder="Email" />
      <input name="password" type="password" placeholder="Password" />
      <button>Login</button>
    </form>
  );
}