/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication29;

/**
 *
 * @author aluno.saolucas
 */
public class Dispositivo {

    private String marca;
    private String modelo;
    private double consumoEnergia;

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getConsumoEnergia() { return consumoEnergia; }
    public void setConsumoEnergia(double c) { this.consumoEnergia = c; }

    public void ligar() {
        System.out.println("Dispositivo ligado");
    }
}