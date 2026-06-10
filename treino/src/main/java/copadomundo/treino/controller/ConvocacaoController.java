package copadomundo.treino.controller;
import copadomundo.treino.model.Convocacao;
import copadomundo.treino.service.ConvocacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/convocacoes")
@RequiredArgsConstructor
public class ConvocacaoController {
    private final ConvocacaoService convocacaoService;

    @PostMapping
    public ResponseEntity<Convocacao> registrar(@Valid @RequestBody Convocacao convocacao) {
        return ResponseEntity.status(201).body(convocacaoService.registrar(convocacao));
    }
}
