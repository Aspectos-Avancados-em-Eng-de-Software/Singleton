package padroescriacao.singleton;

public class ConfiguracaoJogo {

    private static ConfiguracaoJogo instance = new ConfiguracaoJogo();

    private String dificuldade;
    private String idioma;

    private ConfiguracaoJogo() {}

    public static ConfiguracaoJogo getInstance() {
        return instance;
    }

    // Getters e Setters para os atributos

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
}
