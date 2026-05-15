public class Katze extends Tier{
  private String fellfarbe;
  private int lebenAnzahl;
  
  public Katze (String a, int b, char c, String pFellfarbe, int pLebenAnzahl) {
    super(a,b,c);
    this.fellfarbe = pFellfarbe;
    this.lebenAnzahl = pLebenAnzahl;
  }
  
  public String getFellfarbe() {
    return fellfarbe;
  }
  
  public int getLebenAnzahl() {
    return lebenAnzahl;
  }
  
  public void setLebenAnzahl(int pAnzahl) {
    this.lebenAnzahl = pAnzahl;
  }
  
}