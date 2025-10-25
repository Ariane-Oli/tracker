package com.example.tracker.domain;

public class Equipamento {

    private Identificador identificador;
    private String tipo;
    private String modelo;
    private Metrica metrica;
    private Status status;

//Construtor para criar um equipamento com um identificador novo
    public Equipamento(String tipo, String modelo, Metrica metrica, Status status) {
        this.identificador = new Identificador();
        this.tipo = tipo;
        this.modelo = modelo;
        this.metrica = metrica;
        this.status = status;


    }
//Construtor para criar um equipamento com um identificador existente
    public Equipamento(Identificador identificador, String tipo, String modelo, Metrica metrica, Status status){
        this.identificador = identificador;
        this.tipo = tipo;
        this.modelo = modelo;
        this.metrica = metrica;
        this.status = status;

    }

    public void atualizarMetricas(double cpuUsage, double memoryUsage, double temperatura, double latencia) {
        if (metrica == null){
            throw new IllegalStateException("Métrica não inicializada");
        }

        this.metrica.atualizarMetricas(cpuUsage, memoryUsage, temperatura, latencia);

    }

    public Identificador getIdentificador() {
        return identificador;
    }

    public String getTipo() {
        return tipo;
    }

    public String getModelo() {
        return modelo;
    }

    public Status getStatus() {
        return status;
    }
}
