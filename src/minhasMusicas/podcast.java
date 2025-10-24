package minhasMusicas;

public class podcast extends audio {
        private String apresentador;
        private String descricao;

    public String getApresentador() {
        return apresentador;
    }

    public void setApresentador(String apresentador) {
        this.apresentador = apresentador;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public int getClassificacao() {
        if (getTotalDeCurtidas() <= getTotalDeReproducao()/2)
            return 10;
        else if (getTotalDeCurtidas() <= getTotalDeReproducao()/3){
            return 6;
        }
        else {
            return 3;
        }
    }
}
