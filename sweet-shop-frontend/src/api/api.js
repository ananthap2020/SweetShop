const API = "http://localhost:8080/api";

export function getToken() {
  return localStorage.getItem("token");
}


export async function login(email, password) {
  const res = await fetch(`${API}/auth/login`, {
    method: "POST",
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
    },
    body: `email=${email}&password=${password}`,
  });

  if (!res.ok) {
    throw new Error("Invalid credentials");
  }


  const token = await res.text();


  localStorage.setItem("token", token);

  // Optional: store role
  if (token.includes("ADMIN")) {
    localStorage.setItem("role", "ADMIN");
  } else {
    localStorage.setItem("role", "USER");
  }

  return token;
}

/* ================= REGISTER ================= */
export async function register(email, password) {
  const res = await fetch(`${API}/auth/register`, {
    method: "POST",
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
    },
    body: `email=${email}&password=${password}`,
  });

  if (!res.ok) {
    throw new Error("Registration failed");
  }
}

/* ================= SWEETS ================= */
export async function getSweets() {
  const token = getToken();

  if (!token) {
    throw new Error("Not logged in");
  }

  const res = await fetch(`${API}/sweets`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!res.ok) {
    throw new Error("Unauthorized");
  }

  return res.json();
}

/* ================= ADMIN ================= */
export async function addSweet(sweet) {
  const res = await fetch(`${API}/sweets/admin`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      Authorization: `Bearer ${getToken()}`,
    },
    body: JSON.stringify(sweet),
  });

  if (!res.ok) {
    throw new Error("Admin access required");
  }
}