public class Employe {
  private String nom, prenom;
    private double salaire;
    
    public Employe() {
    }
    
    public Employe(String n, String p) {
        nom = n;
        prenom = p;
    }
    
    public Employe(String n, String p, double s) {
        nom = n;
        prenom = p;
        salaire = s;
    }
    
    public void afficher() {
        System.out.println("Nom : " + nom);
        System.out.println("Prénom : " + prenom);
        System.out.println("Salaire : " + salaire);
        System.out.println("---");
    }
    
    public static void main(String[] args) {
        Employe Em1 = new Employe("Dupond", "Pascal");
        Employe Em2 = new Employe("Durand", "Jacques", 12000);
        
        System.out.println("Employé 1 :");
        Em1.afficher();
        
        System.out.println("Employé 2 :");
        Em2.afficher();
    }
}
