package com.example.tracker.adapters.input.dto;

public class EquipamentoDTO {

    private String identificador;
    private double cpuUsage;
    private double memoryUsage;
    private double temperatura;
    private double latencia;

    public String getIdentificador() {
        return identificador;
    }

    public double getCpuUsage() {
        return cpuUsage;
    }

    public double getMemoryUsage() {
        return memoryUsage;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getLatencia() {
        return latencia;
    }



}
