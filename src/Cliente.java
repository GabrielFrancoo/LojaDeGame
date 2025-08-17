package src;
import java.util.List;
import java.util.ArrayList;

//CLASSE CLIENTE
public class Cliente{
    private String nome;
    private String email;
    private double saldo;
   
    

    //Associação 1 para N.
    private List <Game> gamesComprados;

    //CONSTRUTOR CLIENTE
    public Cliente(String nome, String email, double saldo){
        this.nome = nome;
        this.email = email;
        this.saldo = saldo;
        this.gamesComprados = new ArrayList<>();
    }
    //LOGICA BOLEANA PARA COMPRAR JOGO
        public boolean comprarGame(Game game) {
        if (saldo >= game.getPreco()) {
            gamesComprados.add(game);
            saldo -= game.getPreco();
            return true;
        } else {
            return false;
        }
    }
    //MÉTODO GET
    public void exibirGamesComprados(){
        System.out.println("\nJogos comprados por " + nome + ":");
        if (gamesComprados.isEmpty()) {
            System.out.println("Nenhum jogo comprado ainda.");
        } else {
            for (Game g : gamesComprados) {
                System.out.println("- " + g.getNome() + " (R$" + g.getPreco() + ")");
            }
            System.out.println("Total gasto: R$" + getTotalGasto());
        }
        System.out.println("Saldo restante: R$" + saldo);
    }
    public double getTotalGasto(){
        double total = 0;
        for(Game g : gamesComprados){
            total += g.getPreco();
        }
        return total;
    }
    public double getAtual() {
        return saldo; // já reflete o saldo restante do usuário
    }
    public String getNome(){
        return nome;
    }
    public String getEmail(){
        return email;
    }
    public double getSaldo(){
        return saldo; 
    }
    public void depositar(double valor){
        if(valor > 0){
            this.saldo += valor;
        }
    }
    //LISTA GAMESCOMPRADOS
    public List <Game> getGamesComprados(){
        return new ArrayList<>(gamesComprados);
    }
}
