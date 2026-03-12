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
public class Quadrado extends Forma {

    @Override
    public double calcularArea() {
        double lado = getDimensaoPrincipal();
        return lado * lado;
    }
}