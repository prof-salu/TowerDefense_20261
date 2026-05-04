public class Torre implements ComponenteTorre{
    private MotorDeJogo motorDeJogo;
    private EstrategiaAtaque estrategiaAtaque;

    public Torre(EstrategiaAtaque estrategiaAtaque, MotorDeJogo motorDeJogo) {
        this.motorDeJogo = motorDeJogo;
        this.estrategiaAtaque = estrategiaAtaque;
    }

    public void atacar() {
        estrategiaAtaque.executarAtaque();
        motorDeJogo.notificarAtaque();
    }
}