public class Inimigo {
    private int x, y;
    private int hp = 100;

    private TexturaInimigo textura;

    public Inimigo(int x, int y, TexturaInimigo textura) {
        this.x = x;
        this.y = y;
        this.textura = textura;
    }
}