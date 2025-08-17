package src;
class Main{
    public static void main(String[] args){
    //Instância de Game
     Game g1 = new Game("Zelda",50,"Ação",12);
     Game g2 = new Game("Resident Evil 3",10,"Terro",18);
     Game g3 = new Game("WWE",40,"Luta",18);
    
     System.out.println("Nome: " + g1.getNome() + ", Preco: R$" + g1.getPreco() + ", Categoria: " + g1.getCategoria() + ", Classificação: " + g1.getClassificacao());
     System.out.println("Nome: " + g2.getNome() + ", Preco: R$" + g2.getPreco() + ", Categoria: " + g2.getCategoria() + ", Classificação: " + g2.getClassificacao());
     System.out.println("Nome: " + g3.getNome() + ", Preco: R$" + g3.getPreco() + ", Categoria: " + g3.getCategoria() + ", Classificação: " + g3.getClassificacao());
     
     g1.setNome("GhostGeneration");
    
     //Instância de Cliente
     Cliente c1 = new Cliente("Gabriel", "Gabriel@gmail.com", 200);
     Cliente c2 = new Cliente("Amanda","Amanda@gmail.com", 200 );
     Cliente c3 = new Cliente("Luan", "Luan@gmail.com", 200 );
     
     System.out.println("\n----------------------------");
     c1.comprarGame(g1);
     c1.comprarGame(g2);
     c1.exibirGamesComprados();
     System.out.println("\n----------------------------");
     c2.comprarGame(g2);
     c2.comprarGame(g3);
     c2.exibirGamesComprados();
     System.out.println("\n----------------------------");
     c3.comprarGame(g3);
     c3.exibirGamesComprados();

    }
 }
