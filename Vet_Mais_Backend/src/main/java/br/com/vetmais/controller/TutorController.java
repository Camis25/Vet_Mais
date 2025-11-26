

package br.com.vetmais.controller;

import br.com.vetmais.model.Tutor;
import br.com.vetmais.repository.TutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/tutores")
public class TutorController {

    @Autowired
    private TutorRepository tutorRepository;

    @GetMapping("/{id}")
    public Tutor getTutor(@PathVariable Long id) {
        Optional<Tutor> tutor = tutorRepository.findById(id);
        if (tutor.isEmpty()) throw new RuntimeException("Tutor não encontrado");
        tutor.get().getPessoa().setSenhaPessoa(null);
        return tutor.get();
    }

    @PutMapping("/{id}")
    public Tutor updateTutor(@PathVariable Long id, @RequestBody Tutor updatedTutor) {
        Tutor tutor = tutorRepository.findById(id).orElseThrow(() -> new RuntimeException("Tutor não encontrado"));
        tutor.setPessoa(updatedTutor.getPessoa());
        return tutorRepository.save(tutor);
    }

    @PostMapping
    public Tutor createTutor(@RequestBody Tutor tutor) {
        return tutorRepository.save(tutor);
    }
}
