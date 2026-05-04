public class MiraDuplaDecorator extends MelhoriasTorreDecorator{

    public MiraDuplaDecorator(ComponenteTorre componenteTorre) {
        super(componenteTorre);
    }

    @Override
    public void atacar() {
        System.out.println("[UPGRADE] Mira dupla ativada. Alcance dobrado.");
        super.atacar();
    }
}
