public class personnepass {
    public static void main(String[] args){
        Personne p1 = new Personne("najib", 13);
        Passport pass = new Passport(4567, ",Japanese", "31-02-2026");

        p1.assignerpassport(pass);
        p1.displayinfo();
    }

}
