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
public class Personagem {

    private String nome;
    private int nivel;
    private int vida;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getNivel() { return nivel; }
    public void setNivel(int n) { this.nivel = n; }

    public int getVida() { return vida; }
    public void setVida(int v) { this.vida = v; }

    public void atacar() {
        System.out.println("Personagem atacando");
    }
}