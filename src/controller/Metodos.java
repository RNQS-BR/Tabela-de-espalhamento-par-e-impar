
package controller;
import model.ListaEncadeada;

public class Metodos {
  ListaEncadeada[] tabela;
    
  public void tabela(){
      tabela = new ListaEncadeada[2];
      iniciarTabela();
  }
    
   public void iniciarTabela(){
      int tamanho = tabela.length;
      for(int i = 0; i < tamanho; i++){
          tabela[i] = new ListaEncadeada();
      }
  }
    
   public void adicionar(int num, int posicao){
     tabela[posicao].addFirst(num);
    }
    
    public void listar() throws Exception {
     for (int i = 0; i < tabela.length; i++) {
        System.out.print("Posicao " + i + ": ");

        int tamanhoLista = tabela[i].size();

        for (int j = 0; j < tamanhoLista; j++) {
            System.out.print(tabela[i].get(j) + " -> ");
        }

        System.out.println("null");
      }
   }    
    
    
    public int hashCode(int num){
     int posicao = 0;
     if(num % 2 == 0){
         posicao = 0;
     }else{
         posicao = 1;
     }
     return posicao;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Metodos other = (Metodos) obj;
        return true;
    }
}
