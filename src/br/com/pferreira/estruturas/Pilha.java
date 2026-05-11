package br.com.pferreira.estruturas;

/**
 * @author Pedro Ferreira
 */

public class Pilha {

  private int[] elementos;
  private int topo;

  public Pilha(int tamanho){
    elementos = new int[tamanho];
    topo = -1;
  }

  public void push(int valor){
    if(topo == elementos.length - 1 ){
      System.out.println("ERRO: Pilha cheia!");
      return;
    }
    topo++;
    elementos[topo] = valor;
  }

  public int pop(){
    if (isEmpty()){
      return -1;
    }
    int valorRemovido = elementos[topo];
    topo--;
    return valorRemovido;
  }

  public int top(){
    if(isEmpty()){
      System.out.println("Erro: Pilha vazia!");
      return -1;
    }
    return elementos[topo];
  }

  public boolean isEmpty(){
    return topo == -1;
  }

  public int size(){
    return topo + 1;
  }
}
