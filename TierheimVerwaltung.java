public class TierheimVerwaltung {
  private Hund [] hund = new Hund[40];
  private Katze [] katze = new Katze[120];
  private int anzahlHunde;
  private int anzahlKatze;
  //private Kleintiere [] kleintiere = new Kleintiere[25];
  
  public TierheimVerwaltung() {
    anzahlHunde = 0;
  }
  
  //Hund aufnehmen
  public void hundAufnehmen(String pName, int pAlter, char pGeschlecht, String pFellart, boolean pMaulkorb, int pPlatz) {
    hund[pPlatz] = new Hund(pName, pAlter, pGeschlecht, pFellart, pMaulkorb);
    anzahlHunde++;
  
}
  
  //Katze aufnehmen
  public void katzeAufnehmen(String pName, int pAlter, char pGeschlecht, String pFellfarbe, int pLebenAnzahl, int pPlatz) {
    katze[pPlatz] = new Katze(pName, pAlter, pGeschlecht, pFellfarbe, pLebenAnzahl);
    anzahlKatze++;
  }
  
  //Hund anzeigen
  public String hundAnzeigen(int pPlatz) {
    if (hund[pPlatz] == null) {
      return "Hund nicht vorhanden.";
    } else {
      return ("Hund " + pPlatz +
      "\nName: " + hund[0].getName() + 
      "\nAlter: " + hund[0].getAlter() +
      "\nGeschlecht: " + hund[0].getGeschlecht() +
      "\nFellart: " + hund[0].getFellart() +
      "\nMaulkorb: " + hund[0].getMaulkorb());
    }
  } 
      
      //Katze anzeigen
  public String katze1Anzeigen(int pPlatz) {
    if (katze[pPlatz] == null) {
      return "Katze nicht vorhanden.";
    } else {
      return ("Katze " + pPlatz +
      "\nName: " + katze[0].getName() + 
      "\nAlter: " + katze[0].getAlter() +
      "\nGeschlecht: " + katze[0].getGeschlecht() +
      "\nFellfarbe: " + katze[0].getFellfarbe() +
      "\nLebensdauer: " + katze[0].getLebenAnzahl() + " Jahre");
    }
  }
      
    //Hund entlassen
  public void hund1Entlassen() {
    hund[0] = null;
  }
       
      //Katze entlassen
  public void katze1Entlassen() {
    katze[0] = null;
  }
  
  //Getter
  public Hund getHund(int pPlatz) {
    return hund[pPlatz];
  }

      
}