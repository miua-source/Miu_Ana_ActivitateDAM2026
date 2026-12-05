package com.example.laborator10;

public class Calculator {

    private int id;
    private String producator;
    private String procesor;
    private int memorieRAM;
    private double pret;

    public Calculator() {
    }

    public Calculator(int id, String producator, String procesor, int memorieRAM, double pret) {
        this.id = id;
        this.producator = producator;
        this.procesor = procesor;
        this.memorieRAM = memorieRAM;
        this.pret = pret;
    }

    public Calculator(String producator, String procesor, int memorieRAM, double pret) {
        this.producator = producator;
        this.procesor = procesor;
        this.memorieRAM = memorieRAM;
        this.pret = pret;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProducator() {
        return producator;
    }

    public void setProducator(String producator) {
        this.producator = producator;
    }

    public String getProcesor() {
        return procesor;
    }

    public void setProcesor(String procesor) {
        this.procesor = procesor;
    }

    public int getMemorieRAM() {
        return memorieRAM;
    }

    public void setMemorieRAM(int memorieRAM) {
        this.memorieRAM = memorieRAM;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }
}