package br.com.pferreira.estruturas;

/**
 * @author Pedro Ferreira
 */

public class ListaEncadeada {

  public static class Node{
    public int valor;
    public Node next;

    public Node (int valor){
      this.valor = valor;
      this.next = null;
    }
  }

  private Node head;
  private int tamanho;

  public ListaEncadeada(){
    head = null;
    tamanho = 0;
  }

  public void push(Node node){
    if (head == null){
      head = node;
    }else {
      Node atual = head;
      while (atual.next != null){
        atual = atual.next;
      }
      atual.next = node;
    }
    tamanho++;
  }

  public Node pop(){
    if (head == null){
      return null;
    }

    if (head.next == null){
      Node removido = head;
      head = null;
      tamanho--;
      return removido;
    }

    Node atual = head;
    while (atual.next.next != null){
      atual = atual.next;
    }
    Node removido = atual.next;
    atual.next = null;
    tamanho--;

    return removido;
  }

  public void insert(int index, Node node){
    if(index < 0 || index > tamanho ){
      System.out.println("Índice inválido!");
      return;
    }

    if (index == 0){
      node.next = head;
      head = node;
    }else {
      Node atual = head;
      for (int i = 0; i < index - 1; i++){
        atual = atual.next;
      }
      node.next = atual.next;
      atual.next = node;
    }
    tamanho++;
  }

  public void remove(int index){
    if(index < 0 || index >= tamanho){
      System.out.println("Índice inválido!");
      return;
    }

    if (index == 0){
      head = head.next;
    }else {
      Node atual = head;
      for (int i = 0; i < index - 1; i++){
        atual = atual.next;
      }
      atual.next = atual.next.next;
    }
    tamanho--;
  }

  public Node elementAt(int index){
    if (index < 0 || index >= tamanho){
      System.out.println("Índice inválido!");
      return null;
    }

    Node atual = head;
    for (int i = 0; i < index; i++){
      atual = atual.next;
    }
    return atual;
  }

  public int size(){
    return tamanho;
  }

  public void printList(){
    if(head == null){
      System.out.println("Lista vazia!");
      return;
    }

    Node atual = head;
    while (atual != null){
      System.out.print(atual.valor);
      if (atual.next != null){
        System.out.print(" -> ");
      }
      atual = atual.next;
    }
    System.out.println();
  }
}
