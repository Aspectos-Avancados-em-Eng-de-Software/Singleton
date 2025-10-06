package padroescriacao.singleton;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConfiguracaoJogoTest {

    @Test
    public void deveRetornarDificuldade() {
        ConfiguracaoJogo.getInstance().setDificuldade("Difícil");
        assertEquals("Difícil", ConfiguracaoJogo.getInstance().getDificuldade());
    }

    @Test
    public void deveRetornarIdioma() {
        ConfiguracaoJogo.getInstance().setIdioma("Português (BR)");
        assertEquals("Português (BR)", ConfiguracaoJogo.getInstance().getIdioma());
    }
}
