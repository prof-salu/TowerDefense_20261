public abstract class MelhoriasTorreDecorator implements ComponenteTorre{
    protected ComponenteTorre componenteTorre;

    public MelhoriasTorreDecorator(ComponenteTorre componenteTorre){
        this.componenteTorre = componenteTorre;
    }

    public void atacar(){
        componenteTorre.atacar();
    }
}
