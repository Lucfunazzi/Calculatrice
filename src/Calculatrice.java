
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lucas
 */
public class Calculatrice {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        boolean continuer = true;
        
        System.out.println("  Calculatrice  ");
        
        while(continuer){
        System.out.println("Veuillez entrez une expression (ex: 5 + 2) ou 'q' pour quitter : " );
        String entree = sc.nextLine().trim(); //trim() va enlever les tabulations
        System.out.println(entree);
        
        if (entree.equals("q")){
            System.out.println("Au revoir ! ");
            break;
            
        }
        try {
            double resultat = calculer(entree);
            System.out.println("= " + resultat);
        }catch (Exception e){
            System.out.println("Erreur : " + e.getMessage());
        }
        
        
    } 
    }
     public static double calculer(String expression) throws Exception{ // méthode ou il peux avoir des erreurs donc on le note
            String[] separations = expression.split(" ");
            
            if (separations.length !=3){
                throw new Exception("Le format est invalide. Il faut utiliser : nombre operateur nombre");
                
            }
            
            double a,b;
            try{
                a = Double.parseDouble(separations[0]); // convertis un le String en Double
                b = Double.parseDouble(separations[2]);
            } catch (NumberFormatException e ){
                throw new Exception("Nombre invalide.");
            }
            
            String operateur = separations[1];
            switch (operateur){
                case "+" -> {
                    return a + b;
            }
                case "-" -> {
                    return a - b;
            }
                case "*" -> {
                    return a * b;
            }
                case "/" -> {
                    if (b==0) throw new Exception("La division par zero est impossible");
                    return a / b;
            }
                default -> throw new Exception("Opérateur inconnu : " + operateur);
            }
        }
    
}
