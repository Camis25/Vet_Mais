"use client";

import { useState, useEffect } from "react";
import { useSearchParams, useRouter } from "next/navigation";
import axios from "axios";

interface Pessoa {
  nm_pessoa: string;
  cpf_pessoa: string;
  rg_pessoa: string;
  dt_nasc_pessoa: string;
  tel_pessoa: string;
  emailPessoa: string;
}

interface Tutor {
  id: number;
  pessoa: Pessoa;
}

export default function InfoPessoais() {
  const router = useRouter();
  const searchParams = useSearchParams();
  const tutorId = searchParams.get("tutorId");

  const [tutor, setTutor] = useState<Tutor | null>(null);

  useEffect(() => {
    if (!tutorId) return;

    axios.get<Tutor>(`http://localhost:8080/tutores/${tutorId}`)
      .then(res => setTutor(res.data))
      .catch(err => {
        console.error(err);
        alert("Erro ao carregar informações do tutor.");
      });
  }, [tutorId]);

  if (!tutor) return <p>Carregando informações...</p>;

  const handleEdit = () => {
    router.push(`/edtInfoPessoaisTutor?tutorId=${tutor.id}`);
  };

  return (
    <div>
      <h1>Informações do Tutor</h1>
      <p>Nome: {tutor.pessoa.nm_pessoa}</p>
      <p>E-mail: {tutor.pessoa.emailPessoa}</p>
      <button onClick={handleEdit}>Editar</button>
    </div>
  );
}
