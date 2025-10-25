package com.example.tracker.domain;

public class Metrica {

        private double cpuUsage;
        private double memoryUsage;
        private double temperatura;
        private double latencia;
        private double scoreSaude;


        public void calcularSaude(double cpuUsage, double memoryUsage, double temperatura,
                                  double latencia, double scoreSaude){
            this.cpuUsage = cpuUsage;
            this.memoryUsage = memoryUsage;
            this.temperatura = temperatura;
            this.latencia = latencia;
            this.scoreSaude = calcularSaude();
        }

        public void atualizarMetricas(double cpuUsage, double memoryUsage, double temperatura, double latencia){
            if(cpuUsage < 0 || memoryUsage < 0 || temperatura < 0 || latencia < 0){
                throw new IllegalArgumentException("Valores de métricas não podem ser negativos");
            }

            this.cpuUsage = cpuUsage;
            this.memoryUsage = memoryUsage;
            this.temperatura = temperatura;
            this.latencia = latencia;
            this.scoreSaude = calcularSaude();

        }

        public double calcularSaude(){
            double score = 100 -(cpuUsage * 0.2 + memoryUsage * 0.3 + temperatura + latencia * 0.2);
            return Math.max(score, 0);

        }

        public double getScoreSaude(){
            return scoreSaude;
        }

}
