package copadomundo.treino.dto;

import lombok.*;
import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class PartidaDTO {
    private Long id;
    private LocalDate dataPartida;
    private Integer quantidade;
    private String nomeSelecao; // Em vez de trazer o objeto Selecao inteiro, trazemos só o nome
    private String grupoSelecao;
}