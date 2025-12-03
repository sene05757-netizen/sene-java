package kkkk;
import java.util.Scanner;//importer la classe scanner pour lire les entrees de l'utilisateur
public class Mat {//nom de la classe
	public static void main(String[]args) {
		Scanner  scanner=new Scanner(System.in);//pour scanner
		int taille;//initilition de la taille du tableau 
		do {//utilisation de la boucle do while pour les condition :le taille du tableau doit pas etre = a 2 ou inferieur a 0 
			//la boucle s'excute tant que ces condition existe
			System.out.println("donner la taille de la matrice ");
			taille=scanner.nextInt();
			if(taille==2) {
				System.out.println("la taille n'est pas bonne");
			}else if (taille<0) {
				System.out.println("la taille doit etre possitive");
			}
		}while(taille==2 || taille<0);
		int[][]mat=new int[taille][taille];//on declare la matrice carree
		System.out.println("la matrice est"+taille+"x"+taille);//affichage de la taille du matrice
		int i; 
		int j;
		//declare les variable i et j qui serons utiliser pour parcourirs les boucle pour les lignes avec i et pour les colonnes avec y
		//ces deu boucles vont parcourirs la matrice pou sonr remplissage
		for(i=0;i<taille;i++) {
			for(j=0;j<taille;j++) {
				System.out.println("donner les element i et j["+i+"]["+j+"]");
				mat[i][j]=scanner.nextInt();//pour que l'utilsateur remplie la matrice
			}
		}
		for(i=0;i<taille;i++) {//les deux boucles vont parcorirs les elements de la matrice pour l'affichage
			for(j=0;j<taille;j++) {
				System.out.print("la matrice est"+mat[i][j]);//afficher la matrice apres la saisie
			}
		}
		for(i=0;i<taille;i++) {//les deux boucles vont parcorirs les elements de la matrice pour
			for(j=0;j<taille;j++) {
				System.out.println("lextremite superieur gauche est"+mat[0][0]);
				System.out.println("lextremite superieur droite est"+mat[0][taille-1]);
				System.out.println("lextremite inferieur gauche est"+mat[taille-1] [0]);
			System.out.println("lextremite inferieur droite"+mat[taille-1][taille]);
			}
		}
		}
		
			
		}
	


