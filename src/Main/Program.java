package Main;

import entities.Iphone;

public class Program {

    public static void main(String[] args) {

        Iphone iphone = new Iphone();

        // Reprodutor musical
        iphone.selecionarMusica("Billie Jean");
        iphone.tocar();
        iphone.pausar();

        // Aparelho telefônico
        iphone.ligar("11999999999");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        // Navegador na internet
        iphone.exibirPagina("https://www.google.com");
        iphone.adicionarNovaAba();
        iphone.atualizarPagina();
    }
}
