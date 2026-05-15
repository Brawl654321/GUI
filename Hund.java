public class Hund extends Tier {
  private String fellart;
  private boolean maulkorb;
  
  public Hund(String a, int b, char c, String pFellart, boolean pMaulkorb) {
    super(a,b,c);
    this.fellart = pFellart;
    this.maulkorb = pMaulkorb;
  }
  
  public String getFellart() {
    return fellart;
  }
  
  public boolean getMaulkorb() {
    return maulkorb;
  }
  
  public void setMaulkorb(boolean pMaulkorb) {
    this.maulkorb = pMaulkorb;
  }
  
  
  
}