package src;
//CLASSE GAME
public class Game{
    private String nome;
    private double preco;
    private String categoria;
    private int classificacaoEtaria;
//CONSTRUTOR GAME
    public Game(String nome,double preco,String categoria,int classificacaoEtaria){
        this.nome = nome;
        this.preco = preco;
        this.categoria  = categoria;
        this.classificacaoEtaria = classificacaoEtaria;
    }
    //GETER
    public String getNome(){
        return nome;
    }
    
    public String getCategoria(){
        return categoria;
    }

    public double getPreco(){
        return preco;
    }

    public int getClassificacao(){
        return classificacaoEtaria;
    }

    //SETER 
    public void setNome(String nome){
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        }
    }
    public void SetCategoria(String categoria){
        if(categoria != null && !categoria.isEmpty()){
            this.categoria = categoria;
        }
    }
    public void setPreco(double preco){
        if(preco >= 0){
            this.preco = preco; 
        }
    }

    public void setClassificacaoEtaria(int idade){
        if(idade >= 0 && idade <= 18){
            this.classificacaoEtaria = idade;
        }
    }
}
