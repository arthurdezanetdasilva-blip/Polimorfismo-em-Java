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
public class Main {

    public static void main(String[] args) {
        // TODO code application logic here

  


        Funcionario f = new Gerente();
        f.trabalhar();


        Pagamento p1 = new CartaoCredito();
        Pagamento p2 = new Pix();
        Pagamento p3 = new Dinheiro();
        Pagamento p4 = new Boleto();
       

        p1.processarPagamento();
        p2.processarPagamento();
        p3.processarPagamento();
        p4.processarPagamento();
      

        Forma forma = new Quadrado();
        forma.setDimensaoPrincipal(5);
        System.out.println("Área: " + forma.calcularArea());

        Dispositivo d = new Smartphone();
        d.ligar();

        Transporte t = new Uber();
        System.out.println("Tarifa: " + t.calcularTarifa());

        Personagem personagem = new Mago();
        personagem.atacar();

        Produto prod = new Livro();
        prod.setPreco(100);
        System.out.println("Preço final: " + prod.calcularPrecoFinal());

        Profissao prof = new Medico();
        prof.executarTrabalho();

        Notificacao n = new Email();
        n.enviar();
    }
}