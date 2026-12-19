package br.com.der1.frota.model;

import java.time.LocalDateTime;

public class Movimentacao {

    private int id;
    private int colaboradorId;
    private int veiculoId;
    private Integer autorizadoPorId;
    private String finalidade;
    private String status;
    private LocalDateTime dataSaida;
    private LocalDateTime dataRetorno;
    private int kmSaida;
    private Integer kmRetorno;
    private String observacao;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getColaboradorId() {
        return colaboradorId;
    }

    public void setColaboradorId(int colaboradorId) {
        this.colaboradorId = colaboradorId;
    }

    public int getVeiculoId() {
        return veiculoId;
    }

    public void setVeiculoId(int veiculoId) {
        this.veiculoId = veiculoId;
    }

    public Integer getAutorizadoPorId() {
        return autorizadoPorId;
    }

    public void setAutorizadoPorId(Integer autorizadoPorId) {
        this.autorizadoPorId = autorizadoPorId;
    }

    public String getFinalidade() {
        return finalidade;
    }

    public void setFinalidade(String finalidade) {
        this.finalidade = finalidade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDateTime dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalDateTime getDataRetorno() {
        return dataRetorno;
    }

    public void setDataRetorno(LocalDateTime dataRetorno) {
        this.dataRetorno = dataRetorno;
    }

    public int getKmSaida() {
        return kmSaida;
    }

    public void setKmSaida(int kmSaida) {
        this.kmSaida = kmSaida;
    }

    public Integer getKmRetorno() {
        return kmRetorno;
    }

    public void setKmRetorno(Integer kmRetorno) {
        this.kmRetorno = kmRetorno;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

	
	}