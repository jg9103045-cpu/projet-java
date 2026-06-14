public class Produit {
    private int id;
    private String nom;
    private double prix;

    public Produit(int id, String nom, double prix) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (prix > 0) {
            this.prix = prix;
        }
    }

    public void afficher() {
        System.out.println("Produit :" + this.nom);
        System.out.println("ID :" + this.id);
        System.out.println("Prix :" + this.prix);
    }

    public String toString() {
        return "Produit : " + nom + ",ID : " + id + ", Prix : " + prix;
    }

}