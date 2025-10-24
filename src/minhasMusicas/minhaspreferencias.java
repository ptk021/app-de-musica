package minhasMusicas;

public class minhaspreferencias {
    public void incluir(audio audio){
        if (audio.getClassificacao() >=9){
            System.out.println(audio.getTitulo() + " melhor do momento");
        } else {
            System.out.println(audio.getTitulo() + " otima opçao ");
        }
    }
}
