package com.example.test.controller;
import com.example.test.entity.Cheque;
import com.example.test.repository.ChequeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cheques")
public class ChequeController {

    private final ChequeRepository repository;

    public ChequeController(ChequeRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Cheque create(@RequestBody Cheque cheque) {
        return repository.save(cheque);
    }

    @GetMapping
    public List<Cheque> getAllRequests() {
        return repository.findAll();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Cheque> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return repository.findById(id)
                .map(c -> {
                    c.setStatus(Cheque.Status.valueOf(status));
                    return ResponseEntity.ok(repository.save(c));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
