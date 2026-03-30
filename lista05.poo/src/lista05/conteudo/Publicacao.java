package lista05.conteudo;

public class Publicacao {
    Criador criador;
    Midia midia;
    int curtidas;
    int comentarios;
    int compartilhamentos;

    public Publicacao(Criador criador, Midia midia, int curtidas, int comentarios, int compartilhamentos) {
        this.criador = criador;
        this.midia = midia;
        this.curtidas = curtidas;
        this.comentarios = comentarios;
        this.compartilhamentos = compartilhamentos;
    }

    public double taxaEngajamento() {
        int total = curtidas + comentarios + compartilhamentos;
        return (total / (double) criador.seguidores) * 100;
    }

    public double taxaEngajamento(int visualizacoes) {
        int total = curtidas + comentarios + compartilhamentos;
        return (total / (double) visualizacoes) * 100;
    }

    public String resumo() {
        return resumo("pt");
    }

    public String resumo(String idioma) {
        boolean en = idioma.equalsIgnoreCase("en");

        String likes = en ? "Likes" : "Curtidas";
        String comments = en ? "Comments" : "Comentários";
        String shares = en ? "Shares" : "Compartilhamentos";
        String engagement = en ? "Engagement Rate" : "Taxa de Engajamento";
        String followers = en ? "Followers" : "Seguidores";

        StringBuilder sb = new StringBuilder();

        sb.append(criador.perfil()).append("\n");
        sb.append(midia.descricao()).append("\n");

        sb.append(likes).append(": ").append(curtidas).append("\n");
        sb.append(comments).append(": ").append(comentarios).append("\n");
        sb.append(shares).append(": ").append(compartilhamentos).append("\n");
        sb.append(followers).append(": ").append(criador.seguidores).append("\n");

        sb.append(engagement).append(": ")
                .append(String.format("%.2f", taxaEngajamento()))
                .append("%");

        return sb.toString();
    }

    public boolean ehViral() {
        double taxa = taxaEngajamento();

        if (taxa >= 10.0) return true;
        if (criador.verificado && taxa >= 5.0) return true;

        return false;
    }
}