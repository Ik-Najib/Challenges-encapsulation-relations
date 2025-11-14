public class Passport {
    private int number;
    private String nationality;
    private String expirationdate;


    public Passport(int number, String nationality, String expirationdate){
        this.number = number;
        this.nationality = nationality;
        this.expirationdate = expirationdate;
    }

    public int getNumber() {return number;}
    public String getNationality(){return nationality;}
    public String getExpirationdate(){return expirationdate;}

    public void setNumber(int number){this.number = number;}
    public void SetNationality(String nationality){this.nationality = nationality;}
    public void setExpirationdate(String expirationdate){this.expirationdate = expirationdate;}


    public String displaypass(){return "pass Number: "+ number + ", nationality: "+ nationality + ",  expirationdate : "+ expirationdate ;}


}
