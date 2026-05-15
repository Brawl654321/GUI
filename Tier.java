public class Tier { 
  private String name;
  private int alter;
  private char geschlecht;
  
  public Tier(String pName, int pAlter, char pGeschlecht) {
    this.name = pName;
    this.alter = pAlter;
    this.geschlecht = pGeschlecht;
  }
  
  public String getName() {
    return name;
  }
  
  public int getAlter() {
    return alter;    
  }
  
  public char getGeschlecht() {
    return geschlecht;
  }
  
  public void setAlter(int pAlter) {
    this.alter = pAlter;
  }
  
  public void setName(String pName) {
    this.name = pName;
  }
  
  public void setGeschlecht(char pGeschlecht) {
    this.geschlecht = pGeschlecht;
  }
  
}