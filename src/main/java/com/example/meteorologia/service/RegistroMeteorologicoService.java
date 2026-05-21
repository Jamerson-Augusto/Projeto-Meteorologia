package com.example.meteorologia.service;

import com.example.meteorologia.dto.AtualizarTemperaturaRequest;
import com.example.meteorologia.dto.RegistroMeteorologicoRequest;
import com.example.meteorologia.dto.RegistroMeteorologicoResponse;
import com.example.meteorologia.exception.CidadeJaExisteException;
import com.example.meteorologia.exception.DescricaoInvalidaException;
import com.example.meteorologia.exception.LocalizacaoInvalidaException;
import com.example.meteorologia.exception.RegistroNaoEncontradoException;
import com.example.meteorologia.exception.TemperaturaInvalidaException;
import com.example.meteorologia.model.RegistroMeteorologico;
import com.example.meteorologia.repository.RegistroMeteorologicoRepository;
import com.example.meteorologia.validation.PaisesECidades;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class RegistroMeteorologicoService {

    private static final List<String> DESCRICOES_VALIDAS = List.of(
            "ceu limpo", "poucas nuvens", "nuvens dispersas", "nublado",
            "chuva fraca", "chuva moderada", "chuva forte", "chuva e trovoada",
            "trovoada", "neve", "nevisca", "granizo", "garoa", "neblina",
            "nevoeiro", "tempestade", "ventania", "chuva com granizo",
            "parcialmente nublado", "chuva passageira"
    );

    private static final List<String> CONDICOES_VALIDAS = List.of(
            "ensolarado", "nublado", "chuvoso", "nevando", "tempestuoso",
            "nebuloso", "ventoso", "garoa", "granizo", "parcialmente nublado"
    );

    @Autowired
    private RegistroMeteorologicoRepository repository;

    public void criarRegistro(RegistroMeteorologicoRequest request) {
        log.info("Criando registro...");

        validarLocalizacao(request.cidade(), request.pais());
        validarDescricao(request.descricao());
        validarCondicaoClima(request.condicaoClima());
        validarFaixaTemperatura(request.temperaturaMin(), request.temperaturaMax());

        if (repository.existsByCidadeIgnoreCaseAndPaisIgnoreCase(request.cidade(), request.pais())) {
            throw new CidadeJaExisteException("Ja existe um registro para a cidade " + request.cidade() + "!");
        }

        var registro = new RegistroMeteorologico(
                request.cidade(),
                request.pais(),
                request.temperatura(),
                request.temperaturaMin(),
                request.temperaturaMax(),
                request.sensacaoTermica(),
                request.umidade(),
                request.velocidadeVento(),
                request.direcaoVento(),
                request.descricao(),
                request.condicaoClima(),
                request.pressaoAtmosferica(),
                request.visibilidade(),
                LocalDateTime.now()
        );

        repository.save(registro);
    }

    public Page<RegistroMeteorologicoResponse> listarRegistros(Pageable pageable) {
        var registros = repository.findAll(pageable)
                .stream()
                .map(this::toResponse)
                .toList();
        return new PageImpl<>(registros);
    }

    public RegistroMeteorologicoResponse listarRegistro(Long id) {
        return toResponse(getRegistro(id));
    }

    public List<RegistroMeteorologicoResponse> listarPorCidade(String cidade) {
        return repository.findByCidadeIgnoreCase(cidade)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<RegistroMeteorologicoResponse> listarPorPais(String pais) {
        return repository.findByPaisIgnoreCase(pais)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<RegistroMeteorologicoResponse> listarPorFaixaTemperatura(Double min, Double max) {
        return repository.findByTemperaturaBetween(min, max)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<RegistroMeteorologicoResponse> listarPorCondicao(String condicaoClima) {
        validarCondicaoClima(condicaoClima);
        return repository.findByCondicaoClimaIgnoreCase(condicaoClima)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void atualizarRegistro(Long id, RegistroMeteorologicoRequest request) {
        var registro = getRegistro(id);

        validarLocalizacao(request.cidade(), request.pais());
        validarDescricao(request.descricao());
        validarCondicaoClima(request.condicaoClima());
        validarFaixaTemperatura(request.temperaturaMin(), request.temperaturaMax());

        registro.setCidade(request.cidade());
        registro.setPais(request.pais());
        registro.setTemperatura(request.temperatura());
        registro.setTemperaturaMin(request.temperaturaMin());
        registro.setTemperaturaMax(request.temperaturaMax());
        registro.setSensacaoTermica(request.sensacaoTermica());
        registro.setUmidade(request.umidade());
        registro.setVelocidadeVento(request.velocidadeVento());
        registro.setDirecaoVento(request.direcaoVento());
        registro.setDescricao(request.descricao());
        registro.setCondicaoClima(request.condicaoClima());
        registro.setPressaoAtmosferica(request.pressaoAtmosferica());
        registro.setVisibilidade(request.visibilidade());
        registro.setDataRegistro(LocalDateTime.now());

        repository.save(registro);
    }

    public void atualizarTemperatura(Long id, AtualizarTemperaturaRequest request) {
        var registro = getRegistro(id);
        registro.setTemperatura(request.temperatura());
        repository.save(registro);
    }

    public void removerRegistro(Long id) {
        var registro = getRegistro(id);
        repository.delete(registro);
    }

    private void validarLocalizacao(String cidade, String pais) {
        if (!PaisesECidades.paisExiste(pais)) {
            throw new LocalizacaoInvalidaException(
                "O pais '" + pais + "' nao existe no sistema! Paises disponiveis: Brasil, Estados Unidos, Canada, Argentina, Portugal, Espanha, Franca, Alemanha, Italia, Reino Unido, China, Japao, Australia, Russia, Mexico, India, Colombia, Chile, Africa do Sul, Egito."
            );
        }
        if (!PaisesECidades.cidadeExisteNoPais(cidade, pais)) {
            throw new LocalizacaoInvalidaException(
                "A cidade '" + cidade + "' nao existe ou nao pertence ao pais '" + pais + "'! Verifique o nome da cidade e tente novamente."
            );
        }
    }

    private void validarDescricao(String descricao) {
        if (descricao != null && !DESCRICOES_VALIDAS.contains(descricao.toLowerCase())) {
            throw new DescricaoInvalidaException(
                "Voce deve inserir uma descricao valida! Valores aceitos: ceu limpo, poucas nuvens, nuvens dispersas, nublado, parcialmente nublado, chuva fraca, chuva moderada, chuva forte, chuva passageira, chuva e trovoada, chuva com granizo, trovoada, neve, nevisca, granizo, garoa, neblina, nevoeiro, tempestade, ventania."
            );
        }
    }

    private void validarCondicaoClima(String condicaoClima) {
        if (condicaoClima != null && !CONDICOES_VALIDAS.contains(condicaoClima.toLowerCase())) {
            throw new DescricaoInvalidaException(
                "Voce deve inserir uma condicao de clima valida! Valores aceitos: ensolarado, nublado, chuvoso, nevando, tempestuoso, nebuloso, ventoso, garoa, granizo, parcialmente nublado."
            );
        }
    }

    private void validarFaixaTemperatura(Double min, Double max) {
        if (min != null && max != null && min > max) {
            throw new TemperaturaInvalidaException(
                "A temperatura minima (" + min + "C) nao pode ser maior que a temperatura maxima (" + max + "C)!"
            );
        }
    }

    private RegistroMeteorologico getRegistro(Long id) {
        log.debug("Buscando registro de id: " + id);
        return repository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontradoException(
                        "Registro de id " + id + " nao encontrado!"
                ));
    }

    private RegistroMeteorologicoResponse toResponse(RegistroMeteorologico r) {
        return new RegistroMeteorologicoResponse(
                r.getId(), r.getCidade(), r.getPais(),
                r.getTemperatura(), r.getTemperaturaMin(), r.getTemperaturaMax(),
                r.getSensacaoTermica(), r.getUmidade(), r.getVelocidadeVento(),
                r.getDirecaoVento(), r.getDescricao(), r.getCondicaoClima(),
                r.getPressaoAtmosferica(), r.getVisibilidade(), r.getDataRegistro()
        );
    }
}
