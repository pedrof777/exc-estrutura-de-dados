package br.com.pferreira;

import br.com.pferreira.estruturas.DesafioHashMapSimples;
import br.com.pferreira.estruturas.Fila;
import br.com.pferreira.estruturas.ListaEncadeada;
import br.com.pferreira.estruturas.Pilha;

/**
 * @author Pedro Ferreira
 */

public class App {
  public static void main(String[] args){

    //PILHA
    Pilha pilha = new Pilha(5);
    pilha.push(10);
    pilha.push(20);
    pilha.push(50);
    pilha.push(40);
    pilha.push(50);

    System.out.println("##### PILHA #####");
    System.out.println("Topo:" + pilha.top());
    System.out.println("Tamanho: " + pilha.size());
    System.out.println();

    System.out.println("Pop:" + pilha.pop());
    System.out.println("Topo:" + pilha.top());
    System.out.println("Tamanho:" + pilha.size());
    System.out.println();

    System.out.println("Está vazia: " + pilha.isEmpty());
    System.out.println();


    //FILA FIFO(First In First Out Primeiro a entrar primeiro a sair)
    Fila fila = new Fila(5);
    fila.enqueue(10);
    fila.enqueue(20);
    fila.enqueue(30);
    fila.enqueue(40);
    fila.enqueue(50);

    System.out.println("##### FILA FIFO #####");
    System.out.println("Front: " + fila.front());
    System.out.println("Rear: " + fila.rear());
    System.out.println("Tamanho: " + fila.size());
    System.out.println();

    System.out.println("Dequeue: " + fila.dequeue());
    System.out.println("Front: " + fila.front());
    System.out.println("Tamanho: " + fila.size());
    System.out.println();

    //LISTA ENCADEADA
    ListaEncadeada listaEncadeada = new ListaEncadeada();
    listaEncadeada.push(new ListaEncadeada.Node(10));
    listaEncadeada.push(new ListaEncadeada.Node(20));
    listaEncadeada.push(new ListaEncadeada.Node(30));

    System.out.println("##### LISTA ENCADEADA #####");
    listaEncadeada.printList();
    System.out.println();

    listaEncadeada.insert(1, new ListaEncadeada.Node(40));
    listaEncadeada.printList();
    System.out.println();

    listaEncadeada.remove(2);
    listaEncadeada.printList();
    System.out.println();

    ListaEncadeada.Node no = listaEncadeada.elementAt(1);
    System.out.println("Elemento no índice 1: " + no.valor);
    System.out.println();

    ListaEncadeada.Node removido = listaEncadeada.pop();
    System.out.println("Pop removido: " + removido.valor);
    System.out.println();

    listaEncadeada.printList();
    System.out.println("Tamanho: " + listaEncadeada.size());
    System.out.println();


    //Desafio Hash Map simples
    DesafioHashMapSimples mapa = new DesafioHashMapSimples();
    mapa.put(1, 100);
    mapa.put(11, 200);
    mapa.put(2, 300);

    System.out.println("##### HASH MAP SIMPLES #####");
    System.out.println(mapa.get(1));
    System.out.println(mapa.get(12));
    System.out.println(mapa.get(2));
    System.out.println();

    mapa.delete(11);
    System.out.println("DELETE: " + mapa.get(11));
    System.out.println();

    mapa.clear();
    System.out.println("CLEAR: " + mapa.get(1));
  }

//  #####PILHA (array)#####
//  push(valor) Tempo: O(1)
//  Espaço: O(1)
//  Porque só incrementa topo e coloca o valor no array.
//  Não cria estruturas novas, só usa variáveis locais.

//  pop()
//  Tempo: O(1)
//  Espaço: O(1)
//  Só pega o valor do topo e decrementa o índice.

//  Pilha (estrutura completa)
//  Espaço total: O(n) (array com capacidade n)


//  #####FILA (array circular)#####
//  enqueue(valor)
//  Tempo: O(1)
//  Espaço: O(1)
//  Atualiza fim com módulo e insere no array.

//  dequeue()
//  Tempo: O(1)
//  Espaço: O(1)
//  Remove do índice inicio e move inicio com módulo.

//  rear()
//  Tempo: O(1)
//  Espaço: O(1)
//  Só retorna elementos[fim].

//  front()
//  Tempo: O(1)
//  Espaço: O(1)
//  Só retorna elementos[inicio].

//  Fila (estrutura completa)
//  Espaço total: O(n) (array fixo)

//  #####LISTA ENCADEADA (simples, com head)#####
//
// Importante: na implementação, a lista não tem ponteiro para o último (tail),
// então para chegar no fim precisamos percorrer tudo.

//  push(node) (adiciona no final)
//  Tempo: O(n)
//  Espaço: O(1)
//  Porque percorre a lista inteira até achar o último nó.
//  Só usa variáveis auxiliares.

//  pop() (remove do final)
//  Tempo: O(n)
//  Espaço: O(1)
//  Precisa percorrer até o penúltimo nó.

//  insert(index, node)
//  Tempo: O(n)
//  Espaço: O(1)
//  Porque precisa percorrer até index-1.

//  remove(index)
//  Tempo: O(n)
//  Espaço: O(1)
//  Porque precisa percorrer até index-1.

//  elementAt(index)
//  Tempo: O(n)
//  Espaço: O(1)
//  Porque percorre nó por nó até chegar no índice.

//  Lista Encadeada (estrutura completa)
//  Espaço total: O(n)
//  pois cada nó ocupa memória e existem n nós.
}
