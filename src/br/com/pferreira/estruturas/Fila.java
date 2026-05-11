package br.com.pferreira.estruturas;

/**
 * @author Pedro Ferreira
 */

public class Fila {

  private int[] elementos;
  private int inicio;
  private int fim;
  private int tamanho;

  public Fila(int capacidade){
    elementos = new int[capacidade];
    inicio = 0;
    fim = -1;
    tamanho = 0;
  }

  public void enqueue(int valor){
    if(tamanho == elementos.length){
      System.out.println("ERRO: Fila cheia!");
      return;
    }
    fim = (fim + 1) %elementos.length;
    elementos[fim] = valor;
    tamanho++;
  }

  public int dequeue(){
    if (isEmpty()){
      System.out.println("ERRO: Fila vazia!");
      return -1;
    }
    int valorRemovido = elementos[inicio];
    inicio = (inicio + 1) % elementos.length;
    tamanho--;
    return valorRemovido;
  }

  public int rear(){
    if(isEmpty()){
      System.out.println("ERRO: Fila vazia!");
      return -1;
    }
    return elementos[fim];
  }

  public int front(){
    if (isEmpty()){
      System.out.println("ERRO: Fila vazia!");
      return -1;
    }
    return elementos[inicio];
  }

  public int size(){
    return tamanho;

  }

  public boolean  isEmpty(){
    return  tamanho == 0;
  }
}
