package ordenacaotopologica;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Grafo {
	private boolean[][] matriz = null;
	
	public Grafo(int tamanho) {
		matriz = new boolean[tamanho][tamanho];
	}
	
	// Métodos da classe
	public void construir(boolean aleatorio) {
		boolean adjacencia = false;
		BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in));
		
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz.length; j++) {
				// Evita que um vértice seja pré-requisito dele mesmo
				if (i == j) {
					matriz[i][j] = false;
					continue;
				}
				
				if (aleatorio) {
					adjacencia = ((int) (10 * Math.random()) == 0);
				} else {
					try {
						System.out.print("Digite <S> se " + j + " for pré-requisito de " + i + ": ");
						adjacencia = leitor.readLine().equalsIgnoreCase("s");
					} catch (Exception e) {
						adjacencia = false;
					}
				}
				matriz[i][j] = adjacencia;
			}
		}
	}
	
	private void ordenarTopologicoRecursivo(boolean[] visitado, int vertice) {
		visitado[vertice] = true;
		
		for (int i = 0; i < matriz.length; i++) {
			// Verifica se 'i' é pré-requisito de 'vertice' antes de visitar
			if (matriz[vertice][i] && !visitado[i]) {
				ordenarTopologicoRecursivo(visitado, i);	
			}
		}
		
		// Só imprime o vértice atual após imprimir todos os seus pré-requisitos
		System.out.print(vertice + ", ");
	}
	
	public void ordenarTopologico() {
		boolean[] visitado = new boolean[matriz.length];
		
		for (int vertice = 0; vertice < matriz.length; vertice++) {
			if (!visitado[vertice]) {
				ordenarTopologicoRecursivo(visitado, vertice);
			}
		}
		
		System.out.println();
	}
}