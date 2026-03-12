/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication23;

/**
 *
 * @author aluno.saolucas
 */
public class Main {

    public static void main(String[] args) {

        Animal a1 = new Cachorro();
        Animal a2 = new Gato();
        Animal a3 = new Vaca();
        Animal a4 = new Cavalo();
        Animal a5 = new Leao();

        a1.emitirSom();
        a2.emitirSom();
        a3.emitirSom();
        a4.emitirSom();
        a5.emitirSom();
    }
}