package minhasMusicas;

public class audio {
    private String titulo;
    private int totalDeReproducao;
    private int totalDeCurtidas;
    private int classificacao;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getTotalDeCurtidas() {
        return totalDeCurtidas;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public int getTotalDeReproducao() {
        return totalDeReproducao;
    }

    public void curtir(){
        this.totalDeCurtidas ++;
    }
    public void vizualiza(){
        this.totalDeReproducao ++;
    }
}


