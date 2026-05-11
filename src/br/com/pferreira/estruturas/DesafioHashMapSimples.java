package br.com.pferreira.estruturas;

/**
 * @author Pedro Ferreira
 */

public class DesafioHashMapSimples {

  private static class Node{
    int key;
    int value;
    Node next;

    public Node(int key, int value){
      this.key = key;
      this.value = value;
      this.next = null;
    }
  }

  private Node[] tabela;

  public DesafioHashMapSimples(){
    tabela = new Node[10];
  }

  private int hash(int key){
    return Math.abs(key) % 10;
  }

  public void put(int key, int value){
    int index = hash(key);
    Node atual = tabela[index];

    if (atual == null){
      tabela[index] = new Node(key, value);
      return;
    }

    while (atual != null){
      if(atual.key == key){
        atual.value = value;
        return;
      }

      if (atual.next == null){
        break;
      }

      atual = atual.next;
    }
    atual.next = new Node(key, value);
  }

  public int get(int key){
    int index = hash(key);

    Node atual = tabela[index];

    while (atual != null){
      if (atual.key == key){
        return atual.value;
      }
      atual = atual.next;
    }

    return -1;
  }

  public void delete(int key){
    int index = hash(key);

    Node atual = tabela[index];
    Node anterior = null;

    while (atual != null){
      if (atual.key == key){
        if (anterior.key == key){
          tabela[index] = atual.next;
        }else {
          anterior.next = atual.next;
        }
        return;
      }

      anterior = atual;
      atual = atual.next;
    }
  }

  public void clear(){
    for (int  i = 0; i < tabela.length; i++){
      tabela[i] = null;
    }

  }
}
