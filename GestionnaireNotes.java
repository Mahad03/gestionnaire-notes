import java.util.ArrayList;
import java.util.Scanner;

/**
 * Gestionnaire de Notes - Application simple pour gérer les notes des étudiants
 * Auteur: Mahad Mouhoumed
 * Numéro étudiant: 2708767
 * Collège La Cité
 */
public class GestionnaireNotes {
    
    // Liste pour stocker les notes
    private static ArrayList<Etudiant> listeEtudiants = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        boolean continuer = true;
        
        System.out.println("=== Gestionnaire de Notes ===");
        System.out.println("Bienvenue!");
        
        while (continuer) {
            afficherMenu();
            int choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la ligne
            
            switch (choix) {
                case 1:
                    ajouterEtudiant();
                    break;
                case 2:
                    afficherTousLesEtudiants();
                    break;
                case 3:
                    rechercherEtudiant();
                    break;
                case 4:
                    modifierNote();
                    break;
                case 5:
                    supprimerEtudiant();
                    break;
                case 6:
                    afficherStatistiques();
                    break;
                case 7:
                    continuer = false;
                    System.out.println("Au revoir!");
                    break;
                default:
                    System.out.println("Choix invalide!");
            }
        }
    }
    
    private static void afficherMenu() {
        System.out.println("\n--- Menu Principal ---");
        System.out.println("1. Ajouter un étudiant");
        System.out.println("2. Afficher tous les étudiants");
        System.out.println("3. Rechercher un étudiant");
        System.out.println("4. Modifier une note");
        System.out.println("5. Supprimer un étudiant");
        System.out.println("6. Afficher les statistiques");
        System.out.println("7. Quitter");
        System.out.print("Votre choix: ");
    }
    
    private static void ajouterEtudiant() {
        System.out.print("Nom de l'étudiant: ");
        String nom = scanner.nextLine();
        
        System.out.print("Prénom de l'étudiant: ");
        String prenom = scanner.nextLine();
        
        System.out.print("Numéro étudiant: ");
        String numeroEtudiant = scanner.nextLine();
        
        System.out.print("Note (0-100): ");
        double note = scanner.nextDouble();
        scanner.nextLine();
        
        Etudiant etudiant = new Etudiant(nom, prenom, numeroEtudiant, note);
        listeEtudiants.add(etudiant);
        
        System.out.println("Étudiant ajouté avec succès!");
    }
    
    private static void afficherTousLesEtudiants() {
        if (listeEtudiants.isEmpty()) {
            System.out.println("Aucun étudiant dans la liste.");
            return;
        }
        
        System.out.println("\n=== Liste des Étudiants ===");
        for (int i = 0; i < listeEtudiants.size(); i++) {
            Etudiant e = listeEtudiants.get(i);
            System.out.println((i + 1) + ". " + e);
        }
    }
    
    private static void rechercherEtudiant() {
        System.out.print("Entrez le numéro étudiant: ");
        String numero = scanner.nextLine();
        
        for (Etudiant e : listeEtudiants) {
            if (e.getNumeroEtudiant().equals(numero)) {
                System.out.println("Étudiant trouvé: " + e);
                return;
            }
        }
        System.out.println("Étudiant non trouvé.");
    }
    
    private static void modifierNote() {
        System.out.print("Entrez le numéro étudiant: ");
        String numero = scanner.nextLine();
        
        for (Etudiant e : listeEtudiants) {
            if (e.getNumeroEtudiant().equals(numero)) {
                System.out.print("Nouvelle note (0-100): ");
                double nouvelleNote = scanner.nextDouble();
                scanner.nextLine();
                e.setNote(nouvelleNote);
                System.out.println("Note modifiée avec succès!");
                return;
            }
        }
        System.out.println("Étudiant non trouvé.");
    }
    
    private static void supprimerEtudiant() {
        System.out.print("Entrez le numéro étudiant: ");
        String numero = scanner.nextLine();
        
        for (int i = 0; i < listeEtudiants.size(); i++) {
            if (listeEtudiants.get(i).getNumeroEtudiant().equals(numero)) {
                listeEtudiants.remove(i);
                System.out.println("Étudiant supprimé avec succès!");
                return;
            }
        }
        System.out.println("Étudiant non trouvé.");
    }
    
    private static void afficherStatistiques() {
        if (listeEtudiants.isEmpty()) {
            System.out.println("Aucun étudiant dans la liste.");
            return;
        }
        
        double total = 0;
        double max = listeEtudiants.get(0).getNote();
        double min = listeEtudiants.get(0).getNote();
        
        for (Etudiant e : listeEtudiants) {
            double note = e.getNote();
            total += note;
            if (note > max) max = note;
            if (note < min) min = note;
        }
        
        double moyenne = total / listeEtudiants.size();
        
        System.out.println("\n=== Statistiques ===");
        System.out.println("Nombre d'étudiants: " + listeEtudiants.size());
        System.out.println("Note moyenne: " + String.format("%.2f", moyenne));
        System.out.println("Note maximale: " + max);
        System.out.println("Note minimale: " + min);
    }
}

/**
 * Classe représentant un étudiant
 */
class Etudiant {
    private String nom;
    private String prenom;
    private String numeroEtudiant;
    private double note;
    
    public Etudiant(String nom, String prenom, String numeroEtudiant, double note) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroEtudiant = numeroEtudiant;
        this.note = note;
    }
    
    public String getNom() {
        return nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public String getNumeroEtudiant() {
        return numeroEtudiant;
    }
    
    public double getNote() {
        return note;
    }
    
    public void setNote(double note) {
        this.note = note;
    }
    
    @Override
    public String toString() {
        return prenom + " " + nom + " (" + numeroEtudiant + ") - Note: " + note + "/100";
    }
}
