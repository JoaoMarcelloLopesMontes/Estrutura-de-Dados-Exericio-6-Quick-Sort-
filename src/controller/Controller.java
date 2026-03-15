package controller;

import br.Joao.Bubble.*;

import br.Joao.Merge.*;

import br.Joao.Quick.*;

public class Controller {

	public Controller() {
		
		super();
	}

	public void BubbleS(int[] vet, int tam) {
		
		BubbleSort b = new BubbleSort();
		
		System.out.println("BUBBLE SORT: ");
		
		long TempIB = System.nanoTime();
		
		b.Bubble(vet, tam);
		
		long TempFB = System.nanoTime();
		
		long TempoFinalBubble = TempFB - TempIB;
		
		double TempoSec = TempoFinalBubble / Math.pow(10, 9);
		
		System.out.println("TEMPO PARA ORDERNAR O VETOR COM BUBBLE: ");
		
		System.out.println("SEGUNDOS: " + TempoSec);
		
	}

	public void MergeS(int[] vet,int inicio,int fim) {
		
		MergeSort m = new MergeSort();
		
		System.out.println("MERGE SORT: ");
		
		long TempIM = System.nanoTime();
		
		m.Merge(vet,inicio,fim);
		
		long TempFM = System.nanoTime();
		
		long TempoFinalMerge = TempFM - TempIM;
		
		double TempoSecMerge = TempoFinalMerge / Math.pow(10,9);
		
		System.out.println("TEMPO PARA ORDENAR O VETOR COM MERGE: ");
		
		System.out.println("SEGUNDOS: " + TempoSecMerge);

	}
	
	
	public void QuickS(int[] vet,int inicio,int fim ) {
		
		QuickSort q = new QuickSort();
		
		System.out.println("QUICK SORT: ");
		
		long TempIQ = System.nanoTime();
		
		q.Quick(vet,inicio,fim);
		
		long TempFQ = System.nanoTime();
		
		long TempoFinalQuick = TempFQ - TempIQ;
		
		double TempoSecQuick = TempoFinalQuick / Math.pow(10,9);
		
		System.out.println("TEMPO PARA ORDENAR O VETOR COM QUICK: ");
		
		System.out.println("SEGUNDOS: " + TempoSecQuick);
	}
	
	
}
