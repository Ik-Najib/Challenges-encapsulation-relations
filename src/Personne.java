
public class Personne {
    private String nom;
    private int age;
    private Passport passport;


    public Personne(String nom, int age){
        this.nom = nom;
        this.age = age;
    }
public String getNom(){return nom;};
    public int getAge(){return age;};
    public Passport getPassport() {return passport;}

    public void setNom(String nom) {this.nom = nom;}
    public void setAge(int age) {this.age = age;}


    public void assignerpassport(Passport p){this.passport = p;}

public void displayinfo(){
        System.out.println("Nom: "+ nom + " Age: "+ age);
        if (passport != null){
            System.out.println(passport.displaypass());
        }else{
            System.out.println("aucun passport");
        }
}

}
