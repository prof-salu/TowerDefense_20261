import java.util.Stack;

public class SistemaConstrucao {
    private Stack<Comando> historico = new Stack<>();

    public void processar(Comando comando){
        comando.executar();
        historico.push(comando);
    }

    public void desfazerUltimoComando(){
        if(!historico.isEmpty()){
            System.out.println("Desfazendo ação anterior...");
            Comando ultimo = historico.pop();
            ultimo.desfazer();
        }
    }
}