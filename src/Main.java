import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TOWER DEFENSE ===\n");

        MotorDeJogo motor = new MotorDeJogo();
        BancoDeMoedas banco = new BancoDeMoedas();
        SistemaConstrucao construtor = new SistemaConstrucao();

        ComponenteTorre torre = new Torre(new AtaqueGelo(), motor);
        ComponenteTorre torreUpgrade = new MiraDuplaDecorator(torre);
        
        Comando construirTorreSimples = new ConstruirTorre(torre, 10, 20, banco);
        Comando construirTorreUpgrade = new ConstruirTorre(torreUpgrade, 10, 20, banco);

        construtor.processar(construirTorreSimples);
        construirTorreSimples.desfazer();
        construtor.processar(construirTorreUpgrade);

        torreUpgrade.atacar();

        System.out.println("\nGerando Horda de Inimigos...");
        TexturaInimigo texturaMonstro = GerenciadorTexturas.getTextura(("Textura Orc"));

        List<Inimigo> horda = new ArrayList<>();

        for (int i = 0; i < 10000; i++) {
            horda.add(new Inimigo(i, i, texturaMonstro ));
        }
        System.out.println("10.000 Inimigos gerados.");
    }
}