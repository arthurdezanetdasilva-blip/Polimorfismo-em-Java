/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package instrumentos.musicais;

/**
 *
 * @author aluno.saolucas
 */
public class Piano extends Instrumento {

    @Override
    public void tocar() {
        System.out.println("O piano está tocando notas suaves");
    }
}