public class ConstruirTorre implements Comando{
    private ComponenteTorre torre;
    private int x, y;
    private BancoDeMoedas banco;

    public ConstruirTorre(ComponenteTorre torre, int x, int y,
                          BancoDeMoedas banco){
        this.torre = torre;
        this.x = x;
        this.y = y;
        this.banco = banco;
    }

    @Override
    public void executar() {
        banco.sacar(100);
        System.out.println("Torre construida.");
    }

    @Override
    public void desfazer() {
        banco.depositar(100);
        System.out.println("Torre demolida (desfeita).");
    }
}
