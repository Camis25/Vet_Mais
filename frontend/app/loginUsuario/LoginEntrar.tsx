"use client";

import { useState } from "react";
import { useRouter } from "next/navigation";
import axios from "axios";
import './LoginEntrar.css';

export default function LoginEntrar() {
  const router = useRouter();
  const [email, setEmail] = useState('');
  const [senha, setSenha] = useState('');

  const handleLogin = async (e: React.FormEvent) => {
    e.preventDefault();

    try {
      const response = await axios.post('http://localhost:8080/login', {
        email, // deve bater com o DTO do backend
        senha
      });

      const tutor = response.data; // backend retorna tutor com id
      console.log("Tutor logado:", tutor);

      // Navega para página de edição
      router.push(`/edtInfoPessoaisTutor?tutorId=${tutor.id}`);
    } catch (error) {
      console.error(error);
      alert('Usuário inválido!');
    }
  };

  return (
    <main>
      <div className="login-container">
        <div className="form-panel">
          <form onSubmit={handleLogin}>
            <h2>Entrar</h2>
            <label htmlFor="email">E-mail</label>
            <input 
              type="text" 
              id="email" 
              value={email} 
              onChange={(e) => setEmail(e.target.value)} 
            />

            <label htmlFor="senha">Senha</label>
            <input 
              type="password" 
              id="senha" 
              value={senha} 
              onChange={(e) => setSenha(e.target.value)} 
            />

            <button type="submit" className="btn-primary">Entrar</button>
          </form>
        </div>
      </div>
    </main>
  );
}
