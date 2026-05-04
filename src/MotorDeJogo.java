public class MotorDeJogo {
    private InterfaceGrafica ui;
    private BancoDeMoedas bm;

    public MotorDeJogo(){
        ui = new InterfaceGrafica();
        bm = new BancoDeMoedas();
    }

    public void notificarAtaque(){
        ui.atualizarPlacar(10);;
        bm.depositar(5);
    }
}
