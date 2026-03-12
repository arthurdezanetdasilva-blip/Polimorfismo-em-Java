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
public class Alimento extends Produto {
    @Override
    public double calcularPrecoFinal(){ return getPreco()*1.02; }
}