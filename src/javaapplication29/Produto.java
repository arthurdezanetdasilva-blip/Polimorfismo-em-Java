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
public class Produto {

    private String nome;
    private double preco;
    private String categoria;

    public String getNome(){return nome;}
    public void setNome(String nome){this.nome=nome;}

    public double getPreco(){return preco;}
    public void setPreco(double preco){this.preco=preco;}

    public String getCategoria(){return categoria;}
    public void setCategoria(String categoria){this.categoria=categoria;}

    public double calcularPrecoFinal(){
        return preco;
    }
}
