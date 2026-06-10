package copadomundo.treino.dto;


import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class SelecaoDTO {
    private Long id;
    private String nome;
    private String grupo;
    private String fase;
    private Integer jogadoresDisponiveis;
}