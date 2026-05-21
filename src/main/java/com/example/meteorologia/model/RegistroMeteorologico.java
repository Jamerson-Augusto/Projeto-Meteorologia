package com.example.meteorologia.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class RegistroMeteorologico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cidade;
    private String pais;
    private Double temperatura;
    private Double temperaturaMin;
    private Double temperaturaMax;
    private Double sensacaoTermica;
    private Integer umidade;
    private Double velocidadeVento;
    private Integer direcaoVento;
    private String descricao;
    private String condicaoClima;
    private Integer pressaoAtmosferica;
    private Integer visibilidade;
    private LocalDateTime dataRegistro;

    public RegistroMeteorologico() {
    }

    public RegistroMeteorologico(String cidade, String pais, Double temperatura,
                                  Double temperaturaMin, Double temperaturaMax,
                                  Double sensacaoTermica, Integer umidade,
                                  Double velocidadeVento, Integer direcaoVento,
                                  String descricao, String condicaoClima,
                                  Integer pressaoAtmosferica, Integer visibilidade,
                                  LocalDateTime dataRegistro) {
        this.cidade = cidade;
        this.pais = pais;
        this.temperatura = temperatura;
        this.temperaturaMin = temperaturaMin;
        this.temperaturaMax = temperaturaMax;
        this.sensacaoTermica = sensacaoTermica;
        this.umidade = umidade;
        this.velocidadeVento = velocidadeVento;
        this.direcaoVento = direcaoVento;
        this.descricao = descricao;
        this.condicaoClima = condicaoClima;
        this.pressaoAtmosferica = pressaoAtmosferica;
        this.visibilidade = visibilidade;
        this.dataRegistro = dataRegistro;
    }

    public Long getId() { return id; }
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public Double getTemperatura() { return temperatura; }
    public void setTemperatura(Double temperatura) { this.temperatura = temperatura; }
    public Double getTemperaturaMin() { return temperaturaMin; }
    public void setTemperaturaMin(Double temperaturaMin) { this.temperaturaMin = temperaturaMin; }
    public Double getTemperaturaMax() { return temperaturaMax; }
    public void setTemperaturaMax(Double temperaturaMax) { this.temperaturaMax = temperaturaMax; }
    public Double getSensacaoTermica() { return sensacaoTermica; }
    public void setSensacaoTermica(Double sensacaoTermica) { this.sensacaoTermica = sensacaoTermica; }
    public Integer getUmidade() { return umidade; }
    public void setUmidade(Integer umidade) { this.umidade = umidade; }
    public Double getVelocidadeVento() { return velocidadeVento; }
    public void setVelocidadeVento(Double velocidadeVento) { this.velocidadeVento = velocidadeVento; }
    public Integer getDirecaoVento() { return direcaoVento; }
    public void setDirecaoVento(Integer direcaoVento) { this.direcaoVento = direcaoVento; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getCondicaoClima() { return condicaoClima; }
    public void setCondicaoClima(String condicaoClima) { this.condicaoClima = condicaoClima; }
    public Integer getPressaoAtmosferica() { return pressaoAtmosferica; }
    public void setPressaoAtmosferica(Integer pressaoAtmosferica) { this.pressaoAtmosferica = pressaoAtmosferica; }
    public Integer getVisibilidade() { return visibilidade; }
    public void setVisibilidade(Integer visibilidade) { this.visibilidade = visibilidade; }
    public LocalDateTime getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(LocalDateTime dataRegistro) { this.dataRegistro = dataRegistro; }
}
