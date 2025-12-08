/*
 * POO: Hierarquia de herança para animais com pacotes
 * Animais (base) → Terrestres/Aquáticos (intermediárias) → Espécies (concretas)
 * Demonstra encapsulamento, herança, polimorfismo e organização por pacotes
 * Classes intermediárias compartilham comportamentos comuns (andar/nadar)
 */


package app;

import animais.Cachorro;
import animais.Gato;
import animais.Peixe;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro("Preto");
        System.out.println("Cachorro:\n");
        System.out.println(cachorro1.falar());
        cachorro1.andar();
        System.out.println(cachorro1.getCor());

        Gato gato1 = new Gato("Branco");
        System.out.println("Gato:\n");
        System.out.println(gato1.falar());
        gato1.andar();
        System.out.println(gato1.getCor());

        Peixe peixe1 = new Peixe("Dourado");
        System.out.println("Peixe:\n");
        peixe1.nadar();
        System.out.println(peixe1.getCor());
    }
}
