import java.text.DecimalFormat;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.###");
        int choix = 0;
        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("3 : Exercice 3");
                System.out.println("4 : Exercice 4");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();
            }while(choix < 0 || choix > 4);

            switch(choix)
            {
                case 1 :
                    double forfaitBase = 50.0;
                    double montantParKilo = 1.0;
                    double volumeMaxColis = 1.0;
                    double seuilleTaille = 20.0;
                    double distanceMax = 100.0;
                    double tauxParKm = 0.5;

                    double poids;

                    double volume;
                    int nbKilometre;

                    do {
                        System.out.println("Nombre de kilomètres : ");
                        nbKilometre = input.nextInt();

                    }while(nbKilometre < 0);

                    do {
                        System.out.println("Volume en m3: ");
                        volume = input.nextDouble();
                    }while(volume < 0);

                    do {
                        System.out.println("Poids ");
                        poids = input.nextDouble();
                    }while(poids < 0);

                    double fraisDePort = 0.0;
                    if (poids > 60) {
                        fraisDePort += (poids - 60) * montantParKilo;
                    }
                    if (volume >= volumeMaxColis) {
                        fraisDePort += (volumeMaxColis - 1) * seuilleTaille;
                    }
                    if (nbKilometre > distanceMax) {
                        fraisDePort += (nbKilometre - distanceMax) * tauxParKm;
                    }
                    fraisDePort += montantParKilo;

                    System.out.println("Les frais de port sont de " + fraisDePort);


                    break;
                case 2 :
                   int investissementStade = 150000000;
                   float annee = 0.2f;

                    for (int i = 1 ; i <= 17; i++)
                    {
                        int premiereAnne = 31;
                        float recette = ( premiereAnne * annee);
                        float investissementAnne = (150 - recette);
                        System.out.println("Année\t\t"+i+"\t\t"+i);
                        System.out.println("Recette\t\t" + recette + "\t\t" + recette);
                        System.out.println("Investissement\t\t" + i + "\t\t" + investissementAnne);

                    }
                    System.out.print("Rentable au bout de 17 ans ");
                    break;
                case 3 :

                case 4 :
                    int hauteur;
                    do {
                        System.out.print("Nombre de lignes  : ");
                        hauteur = input.nextInt();
                    }while(hauteur < 1 || hauteur > 9);

                    for (int i = hauteur; i > 0; i--)
                    {


                        for (int j = 0; j < i; j++) {
                            System.out.print(i + " ");
                        }

                        // Afficher les numéros
                        for (int j = 0; j < hauteur - i; j++) {
                            System.out.print("  ");
                        }

                        System.out.println();
                    }
                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}