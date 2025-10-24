package main;

import minhasMusicas.minhaspreferencias;
import minhasMusicas.musica;
import minhasMusicas.podcast;

public class main {
    public static void main(String[] args) {
        musica musica = new musica();
        musica.setCantor("ana banana");
        musica.setCantor("bananada");
        musica.setGenero("funk");
        musica.setTitulo("anaaa");

        for (int i = 0; i < 1000; i++) {
            musica.vizualiza();
        }
        for (int i = 0; i < 100; i++) {
            musica.curtir();
        }
        podcast meuPodcast = new podcast();
        meuPodcast.setTitulo("BolhaDev");
        meuPodcast.setApresentador("Marcos Mendes");


        for (int i = 0; i < 5000; i++) {
            meuPodcast.vizualiza();
        }

        for (int i = 0; i < 1000; i++) {
            meuPodcast.curtir();
        }
        minhaspreferencias preferencias = new minhaspreferencias();
      preferencias.incluir(meuPodcast);
        preferencias.incluir(musica);
    }

}
