package br.com.vetmais.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_pessoa")
public class Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_pessoa;

    @Column(length = 100)
    private String nm_pessoa;

    private Date dt_nasc_pessoa;

    @Column(length = 14)
    private String rg_pessoa;

    @Column(length = 14)
    private String cpf_pessoa;

    private String tel_pessoa;

    @Column(name = "email_pessoa")
    private String emailPessoa;

    @Column(name = "senha_pessoa")
    private String senhaPessoa;
}
