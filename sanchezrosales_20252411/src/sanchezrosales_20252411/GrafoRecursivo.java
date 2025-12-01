/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sanchezrosales_20252411;

public class GrafoRecursivo {

    Nodo A, B, C, D;

    public GrafoRecursivo() {
        crearGrafo();
    }

    private void crearGrafo() {
        // Crear nodos
        A = new Nodo("A");
        B = new Nodo("B");
        C = new Nodo("C");
        D = new Nodo("D");

        // Crear enlaces (grafo de la imagen)
        A.derecha = B;
        B.derecha = D;
        D.izquierda = C;
        C.izquierda = A;
    }

    public void DFS(Nodo nodo, boolean[] visitados, String[] etiquetas) {
        if (nodo == null) return;

        int index = getIndex(nodo.valor, etiquetas);

        if (visitados[index]) return; // Ya visitado

        visitados[index] = true;
        System.out.println("Visitando nodo: " + nodo.valor);

        // Recorrer posibles caminos
        DFS(nodo.derecha, visitados, etiquetas);
        DFS(nodo.izquierda, visitados, etiquetas);
        DFS(nodo.centro, visitados, etiquetas);
    }

    private int getIndex(String valor, String[] etiquetas) {
        for (int i = 0; i < etiquetas.length; i++) {
            if (etiquetas[i].equals(valor)) return i;
        }
        return -1;
    }
}
