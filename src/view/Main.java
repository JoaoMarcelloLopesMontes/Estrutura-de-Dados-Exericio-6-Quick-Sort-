package view;
import controller.Controller;
public class Main {

	public static void main(String args[]) {
		Controller c = new Controller();
		
		
		
		int[] vet = new int[1500];
		int[] vet2 = new int[1500];
		int[] vet3 = new int[1500];
		
		for(int i = 0; i < vet.length; i++) {
		    vet[i] = (int)(Math.random() * 3001);
		}
		
		vet2 = vet.clone();
		vet3 = vet.clone();
		
		c.BubbleS(vet, vet.length-1);
		c.MergeS(vet2, 0, vet2.length-1);
		c.QuickS(vet3, 0, vet3.length-1);
	}
	
}
