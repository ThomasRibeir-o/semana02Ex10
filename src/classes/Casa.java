
package classes;

import java.util.Scanner;


public class Casa {
    //atributos
    private String endereco;
    private double area;
    private int numQuartos;
    private double preco;
    
    //construtores
    public Casa(){
        this.endereco = "";
        this.area = 0.0;
        this.numQuartos = 0;
        this.preco = 0.0;
    }
    
    public Casa(String endereco, double area, int numQuartos, double preco){
        this.endereco = endereco;
        this.area = area;
        this.numQuartos = numQuartos;
        this.preco = preco;
    }

    
    //toString
    @Override
    public String toString() {
        return "Casa{" + "endereco=" + endereco + ", area=" + area + ", numQuartos=" + numQuartos + ", preco=" + preco + '}';
    }

    //preencher
    public void preencher(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("informe os dados da casa");
        
        System.out.println("informe o endereco");
        this.endereco = leitor.nextLine();
        System.out.println("informe a area da casa");
        this.area = leitor.nextDouble();
        System.out.println("informe o numero de quartos da casa");
        this.numQuartos = leitor.nextInt();
        System.out.println("informe o preco");
        this.preco = leitor.nextDouble();
    }
    
    //copiar
    public void copiar(Casa outro){
        this.endereco = outro.getEndereco();
        this.area = outro.getArea();
        this.numQuartos = outro.getNumQuartos();
        this.preco = outro.getPreco();
    }
    
    //calcula preco por metro quadrado
    public double calculaPrecoPorM2(){
        return getPreco()/getArea();
    }
    
    //exibir resumo
    public String exibirResumo(){
        String aux;
        aux = this.toString();
        aux = aux + "preco por m^2" + calculaPrecoPorM2();
        return aux;
    }
    
    //getters e setters
    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public int getNumQuartos() {
        return numQuartos;
    }

    public void setNumQuartos(int numQuartos) {
        this.numQuartos = numQuartos;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
    
    
    
}
