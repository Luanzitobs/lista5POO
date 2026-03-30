package lista05.conteudo;

public class Midia {
    String tipo;
    int duracaoSegundos;
    String resolucao;

    public Midia(String tipo, int duracaoSegundos, String resolucao) {
        this.tipo = tipo;
        this.duracaoSegundos = duracaoSegundos;
        this.resolucao = resolucao;
    }

    public String descricao() {
        switch (tipo.toLowerCase()) {
            case "video":
                return "Vídeo " + resolucao + " | " + duracaoSegundos + "s";
            case "imagem":
                return "Imagem " + resolucao;
            case "audio":
                return "Áudio | " + duracaoSegundos + "s";
            default:
                return "Mídia";
        }
    }
}