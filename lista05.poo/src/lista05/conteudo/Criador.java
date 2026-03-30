package lista05.conteudo;

public class Criador {
    String username;
    int seguidores;
    boolean verificado;

    public Criador(String username, int seguidores, boolean verificado) {
        this.username = username;
        this.seguidores = seguidores;
        this.verificado = verificado;
    }

    public String perfil() {
        String resultado = "@" + username + " (" + seguidores + " seguidores)";
        if (verificado) {
            resultado += " ✓";
        }
        return resultado;
    }
}