package ecole;

public class Main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Ben Ali", "Sara", "sara@mail.com", "E001");
        e1.ajouterNote(14);
        e1.ajouterNote(16);

        Etudiant e2 = new Etudiant("Trabelsi", "Yassine", "yassine@mail.com", "E002");
        e2.ajouterNote(12);
        e2.ajouterNote(10);

        Enseignant p1 = new Enseignant("Gharbi", "Mohamed", "mohamed@mail.com", "Java", 120);
        Enseignant p2 = new Enseignant("Jlassi", "Amel", "amel@mail.com", "Bases de données", 90);

        Personne[] personnes = { e1, e2, p1, p2 };

        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println();
        }
    }
}