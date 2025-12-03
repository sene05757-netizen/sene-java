package kkkk;//la classe apartient au package k
import java.util.Scanner;//importer une classe Scanner pour pouvoir saisir
import java.util.Arrays;
public class Trier {//declare une classe 

	public static void main(String[] args) {
		try (Scanner Scanner = new Scanner (System.in)) {
			System.out.print(" donner la taille du  tableau :");//afficher ce message donner la taille du taleau
			int taille =Scanner.nextInt();//demande a l'tilisateur d'entre la  taille du tableau
			int[]leTab =new int[taille];//cree un tableau
			int t=0;
			for(t=0;t<taille;t++) {//la boucle pour incremante  les elements du tableau 
			System.out.println(" l'element"+(t));//affichage des elemen<ts du tableau
			leTab[t]=Scanner.nextInt();//pour permettre de saisir les elements du tableau
			}
			for(t=0;t<taille;t++) {//pour l'affichage du tableau 
				System.out.print(leTab[t]);
			}
			System.out.println("entrer la valeur de k");//afficher la valeur de k
			int k= Scanner.nextInt();//pour saisir k 
			int lavp=leTab[0];//initiation pour la valeur le plus proche avec la premiere element du tableau
			int min=Math.abs(leTab[0]-k);//initiation de la diferrence entre k et la premiere valaur du tableau
		    for(t=0;t<leTab.length;t++) {//boucle qui parcours le tableau pour trouver l'element  le plus proche de k
			}
				int difact=Math.abs(leTab[0]-k);//de la difference absolue( avec le math.abs) entr le premier element e k
				if(difact<min){//cacul de la difference actuel
				min=difact;//met a jours la distance minimale
				lavp=leTab[t];//met a jour la la valeur la plus proche 
			}
				System.out.println("la valeur la plus proche de k est:"+lavp);//affiche la valeur la plus proche de k
				Arrays.sort(leTab);//trie le tableau en ordre decroissant
				System.out.println("le tableau trier en ordre croissant est :"+Arrays.toString(leTab));//affiche le tableau apres trie
			}
		}
	}
