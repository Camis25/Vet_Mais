package br.com.vetmais.controller;

import br.com.vetmais.dto.LoginRequestDto;
import br.com.vetmais.model.Tutor;
import br.com.vetmais.repository.TutorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private TutorRepository tutorRepository;

    @PostMapping
    public Tutor login(@RequestBody LoginRequestDto loginRequestDto) {
        Tutor tutor = tutorRepository.findByPessoaEmailPessoa(loginRequestDto.getEmail());

        if (tutor == null || !tutor.getPessoa().getSenhaPessoa().equals(loginRequestDto.getSenha())) {
            throw new RuntimeException("Email ou senha inválidos");
        }

        tutor.getPessoa().setSenhaPessoa(null); // remove senha antes de enviar
        return tutor;
    }
}
