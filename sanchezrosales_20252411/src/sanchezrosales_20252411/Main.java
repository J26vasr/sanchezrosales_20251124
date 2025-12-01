/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sanchezrosales_20252411;
public class Main {

    public static void main(String[] args) {

        GrafoRecursivo grafo = new GrafoRecursivo();

        String[] etiquetas = {"A", "B", "C", "D"};
        boolean[] visitados = {false, false, false, false};

        System.out.println("Recorrido DFS desde nodo A:");
        grafo.DFS(grafo.A, visitados, etiquetas);
    }
}
