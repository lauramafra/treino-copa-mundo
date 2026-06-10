package copadomundo.treino.service;
import copadomundo.treino.model.Convocacao;
import copadomundo.treino.model.Selecao;
import copadomundo.treino.repository.ConvocacaoRepository;
import copadomundo.treino.repository.SelecaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class ConvocacaoService {

    private final ConvocacaoRepository convocacaoRepository;
    private final SelecaoRepository selecaoRepository;

    public Convocacao registrar( Convocacao convocacao) {
        Selecao selecao = selecaoRepository.findById(convocacao.getSelecao().getId())
                .orElseThrow(() -> new RuntimeException("Seleção não encontrada"));

        Integer saldoAtual = selecao.getJogadoresDisponiveis();
        selecao.setJogadoresDisponiveis(saldoAtual + convocacao.getQuantidade());
        selecaoRepository.save(selecao);
        convocacao.setSelecao(selecao);

        return convocacaoRepository.save(convocacao);
    }
}