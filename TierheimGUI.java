import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.border.TitledBorder;

/**
 *
 * Beschreibung
 *
 * @version 1.0 vom 11.05.2026
 * @author 
 */

public class TierheimGUI extends JFrame {
  // Anfang Attribute
  private TierheimVerwaltung verwaltung = new TierheimVerwaltung();
  
  private JSpinner zahl = new JSpinner();
  private SpinnerNumberModel zahlModel = new SpinnerNumberModel(0, 0, 40, 1);
  private JComboBox<String> AuswahlTiere = new JComboBox<>();
  private DefaultComboBoxModel<String> AuswahlTiereModel = new DefaultComboBoxModel<>();
  private JTextArea anzeige = new JTextArea();
  private JScrollPane anzeigeScrollPane = new JScrollPane(anzeige);
  private JLabel lTierheimverwaltung = new JLabel();
  private JButton tiereaufnehmen = new JButton();
  private JButton tiereverwalten = new JButton();
  private JLabel lName = new JLabel();
  private JTextField name = new JTextField();
  private JLabel lAlter = new JLabel();
  private JLabel lGeschlecht = new JLabel();
  private JLabel lFellart = new JLabel();
  private JTextField fellart = new JTextField();
  private JLabel lMaulkorb = new JLabel();
  private JCheckBox maulkorb = new JCheckBox();
  private JLabel lFellfarbe = new JLabel();
  private JTextField fellfarbe = new JTextField();
  private JLabel lLebensdauer = new JLabel();
  private JTextField lebensdauer = new JTextField();
  private JTextField alter = new JTextField();
  private JPanel geschlecht = new JPanel();
  private ButtonGroup geschlechtBG = new ButtonGroup();
  private JRadioButton geschlechtRB0 = new JRadioButton("m");
  private JRadioButton geschlechtRB1 = new JRadioButton("w");
  private JRadioButton geschlechtRB2 = new JRadioButton("d");
  private JLabel lHund = new JLabel();
  private JLabel lKatze = new JLabel();
  private JButton aufnehmen = new JButton();
  private JLabel lAnzeigedisplay = new JLabel();
  private JSpinner zahl1 = new JSpinner();
  private SpinnerNumberModel zahl1Model = new SpinnerNumberModel(0, 0, 40, 1);
  private JButton banzeigen = new JButton();
  private JButton bentlassen = new JButton();
  private JComboBox<String> auswahlTiere1 = new JComboBox<>();
  private DefaultComboBoxModel<String> auswahlTiere1Model = new DefaultComboBoxModel<>();
  private JButton balleanzeigen = new JButton();
  private JButton balleentlassen = new JButton();
  private JButton bAnzahlHunde = new JButton();
  private JButton bAnzahlKatzen = new JButton();
  private JNumberField alter = new JNumberField();
  // Ende Attribute
  
  public TierheimGUI() { 
    // Frame init
    super();
    setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    int frameWidth = 1300; 
    int frameHeight = 1044;
    setSize(frameWidth, frameHeight);
    Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
    int x = (d.width - getSize().width) / 2;
    int y = (d.height - getSize().height) / 2;
    setLocation(x, y);
    setTitle("TierheimGUI");
    setResizable(false);
    Container cp = getContentPane();
    cp.setLayout(null);
    // Anfang Komponenten
    
    zahl.setValue(0);
    zahl.setModel(zahlModel);
    zahl.setBounds(176, 664, 56, 40);
    zahl.setFont(new Font("Dialog", Font.BOLD, 13));
    cp.add(zahl);
    AuswahlTiere.setModel(AuswahlTiereModel);
    AuswahlTiere.setFont(new Font("Dialog", Font.BOLD, 11));
    AuswahlTiere.setBounds(40, 216, 496, 32);
    AuswahlTiereModel.addElement("Hund");
    AuswahlTiereModel.addElement("Katze");
    AuswahlTiereModel.addElement("Kleintier");
    cp.add(AuswahlTiere);
    
    
    anzeigeScrollPane.setBounds(696, 336, 440, 272);
    anzeige.setFont(new Font("Dialog", Font.PLAIN, 11));
    cp.add(anzeigeScrollPane);
    lTierheimverwaltung.setBounds(40, 24, 953, 65);
    lTierheimverwaltung.setFont(new Font("Dialog", Font.BOLD, 11));
    lTierheimverwaltung.setText("Tierheimverwaltung");
    cp.add(lTierheimverwaltung);
    tiereaufnehmen.setBounds(40, 136, 289, 49);
    tiereaufnehmen.setFont(new Font("Dialog", Font.BOLD, 11));
    tiereaufnehmen.setText("Tiere aufnehmen");
    tiereaufnehmen.setMargin(new Insets(2, 2, 2, 2));
    tiereaufnehmen.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        tiereaufnehmen_ActionPerformed(evt);
      }
    });
    cp.add(tiereaufnehmen);
    tiereverwalten.setBounds(696, 136, 289, 49);
    tiereverwalten.setFont(new Font("Dialog", Font.BOLD, 11));
    tiereverwalten.setText("Tiere verwalten");
    tiereverwalten.setMargin(new Insets(2, 2, 2, 2));
    tiereverwalten.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        tiereverwalten_ActionPerformed(evt);
      }
    });
    cp.add(tiereverwalten);
    lName.setBounds(48, 296, 97, 33);
    lName.setFont(new Font("Dialog", Font.BOLD, 11));
    lName.setText("Name");
    cp.add(lName);
    name.setBounds(176, 296, 145, 41);
    lAlter.setBounds(48, 360, 97, 33);
    lGeschlecht.setBounds(48, 424, 97, 33);
    lFellart.setBounds(48, 520, 97, 33);
    fellart.setBounds(176, 520, 144, 41);
    lMaulkorb.setBounds(48, 584, 96, 32);
    maulkorb.setBounds(184, 600, 24, 24);
    lFellfarbe.setBounds(48, 520, 96, 32);
    fellfarbe.setBounds(176, 520, 144, 40);
    lLebensdauer.setBounds(48, 584, 96, 32);
    lebensdauer.setBounds(176, 584, 144, 40);
    geschlecht.setBounds(176, 416, 145, 73);
    geschlecht.setLayout(null);
    geschlechtRB0.setBounds(6, 17, 133, 18);
    geschlechtRB0.setFont(new Font("Dialog", Font.BOLD, 11));
    geschlechtBG.add(geschlechtRB0);
    geschlecht.add(geschlechtRB0);
    geschlechtRB1.setBounds(6, 35, 133, 18);
    geschlechtRB1.setFont(new Font("Dialog", Font.BOLD, 11));
    geschlechtBG.add(geschlechtRB1);
    geschlecht.add(geschlechtRB1);
    geschlechtRB2.setBounds(6, 52, 133, 17);
    geschlechtRB2.setFont(new Font("Dialog", Font.BOLD, 11));
    geschlechtBG.add(geschlechtRB2);
    geschlecht.add(geschlechtRB2);
    //geschlecht.setBackground(Color.WHITE);
    cp.add(geschlecht);
    name.setFont(new Font("Dialog", Font.PLAIN, 14));
    cp.add(name);
    lAlter.setFont(new Font("Dialog", Font.BOLD, 11));
    lAlter.setText("Alter");
    cp.add(lAlter);
    lGeschlecht.setFont(new Font("Dialog", Font.BOLD, 11));
    lGeschlecht.setText("Geschlecht");
    cp.add(lGeschlecht);
    lFellart.setFont(new Font("Dialog", Font.BOLD, 11));
    lFellart.setText("Fellart");
    cp.add(lFellart);
    fellart.setFont(new Font("Dialog", Font.PLAIN, 14));
    cp.add(fellart);
    lMaulkorb.setFont(new Font("Dialog", Font.BOLD, 11));
    lMaulkorb.setText("Maulkorb");
    cp.add(lMaulkorb);
    maulkorb.setText("");
    maulkorb.setOpaque(false);
    maulkorb.setFont(new Font("Dialog", Font.BOLD, 20));
    cp.add(maulkorb);
    lFellfarbe.setFont(new Font("Dialog", Font.BOLD, 11));
    lFellfarbe.setText("Fellfarbe");
    cp.add(lFellfarbe);
    fellfarbe.setFont(new Font("Dialog", Font.PLAIN, 14));
    cp.add(fellfarbe);
    lLebensdauer.setFont(new Font("Dialog", Font.BOLD, 11));
    lLebensdauer.setText("Lebensdauer");
    cp.add(lLebensdauer);
    lebensdauer.setFont(new Font("Dialog", Font.PLAIN, 14));
    cp.add(lebensdauer);
    lHund.setBounds(48, 664, 105, 40);
    lHund.setFont(new Font("Dialog", Font.BOLD, 11));
    lHund.setText("Hund");
    cp.add(lHund);
    lKatze.setBounds(48, 664, 105, 40);
    lKatze.setFont(new Font("Dialog", Font.BOLD, 11));
    lKatze.setText("Katze");
    cp.add(lKatze);
    aufnehmen.setBounds(256, 664, 169, 49);
    aufnehmen.setFont(new Font("Dialog", Font.BOLD, 11));
    aufnehmen.setText("aufnehmen");
    aufnehmen.setMargin(new Insets(2, 2, 2, 2));
    aufnehmen.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        aufnehmen_ActionPerformed(evt);
      }
    });
    cp.add(aufnehmen);
    lAnzeigedisplay.setBounds(704, 208, 305, 33);
    lAnzeigedisplay.setFont(new Font("Dialog", Font.BOLD, 11));
    lAnzeigedisplay.setText("Anzeigedisplay");
    cp.add(lAnzeigedisplay);
    zahl1.setValue(0);
    zahl1.setModel(zahl1Model);
    zahl1.setBounds(1080, 624, 56, 40);
    zahl1.setFont(new Font("Dialog", Font.BOLD, 13));
    cp.add(zahl1);
    banzeigen.setBounds(696, 680, 200, 49);
    banzeigen.setFont(new Font("Dialog", Font.BOLD, 11));
    banzeigen.setText("anzeigen");
    banzeigen.setMargin(new Insets(2, 2, 2, 2));
    banzeigen.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        banzeigen_ActionPerformed(evt);
      }
    });
    cp.add(banzeigen);
    bentlassen.setBounds(928, 680, 209, 49);
    bentlassen.setFont(new Font("Dialog", Font.BOLD, 11));
    bentlassen.setText("entlassen");
    bentlassen.setMargin(new Insets(2, 2, 2, 2));
    bentlassen.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        bentlassen_ActionPerformed(evt);
      }
    });
    cp.add(bentlassen);
    
    auswahlTiere1.setModel(auswahlTiere1Model);
    auswahlTiere1.setFont(new Font("Dialog", Font.BOLD, 11));
    auswahlTiere1.setBounds(696, 624, 360, 40);
    auswahlTiere1Model.addElement("Hund");
    auswahlTiere1Model.addElement("Katze");
    auswahlTiere1Model.addElement("Kleintier");
    cp.add(auswahlTiere1);
    balleanzeigen.setBounds(696, 752, 200, 49);
    balleanzeigen.setFont(new Font("Dialog", Font.BOLD, 11));
    balleanzeigen.setText("alle anzeigen");
    balleanzeigen.setMargin(new Insets(2, 2, 2, 2));
    balleanzeigen.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        balleanzeigen_ActionPerformed(evt);
      }
    });
    cp.add(balleanzeigen);
    balleentlassen.setBounds(928, 752, 209, 49);
    balleentlassen.setFont(new Font("Dialog", Font.BOLD, 11));
    balleentlassen.setText("alle entlassen");
    balleentlassen.setMargin(new Insets(2, 2, 2, 2));
    balleentlassen.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        balleentlassen_ActionPerformed(evt);
      }
    });
    cp.add(balleentlassen);
    bAnzahlHunde.setBounds(696, 264, 200, 49);
    bAnzahlHunde.setFont(new Font("Dialog", Font.BOLD, 11));
    bAnzahlHunde.setText("Anzahl Hunde");
    bAnzahlHunde.setMargin(new Insets(2, 2, 2, 2));
    bAnzahlHunde.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        bAnzahlHunde_ActionPerformed(evt);
      }
    });
    cp.add(bAnzahlHunde);
    bAnzahlKatzen.setBounds(928, 264, 209, 49);
    bAnzahlKatzen.setFont(new Font("Dialog", Font.BOLD, 11));
    bAnzahlKatzen.setText("Anzahl Katzen");
    bAnzahlKatzen.setMargin(new Insets(2, 2, 2, 2));
    bAnzahlKatzen.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent evt) { 
        bAnzahlKatzen_ActionPerformed(evt);
      }
    });
    cp.add(bAnzahlKatzen);
    alter.setBounds(176, 360, 144, 40);
    alter.setFont(new Font("Dialog", Font.PLAIN, 11));
    cp.add(alter);
    // Ende Komponenten
    setVisible(true);
    
    String tier1 = (String) AuswahlTiere.getSelectedItem();
    if (tier1.equals("Hund")) {
      anzeige.setText("Hund");
      lFellart.setVisible(true);
      lMaulkorb.setVisible(true);
      lFellfarbe.setVisible(false);
      lLebensdauer.setVisible(false);     
      fellart.setVisible(true);
      maulkorb.setVisible(true);
      fellfarbe.setVisible(false);
      lebensdauer.setVisible(false);
      lHund.setVisible(true);
      lKatze.setVisible(false);
    }
    else if (tier1.equals("Katze")){
      anzeige.setText("Katze");         
      lFellart.setVisible(false);
      lMaulkorb.setVisible(false);
      lFellfarbe.setVisible(true);
      lLebensdauer.setVisible(true);
      fellart.setVisible(false);
      maulkorb.setVisible(false);
      fellfarbe.setVisible(true);
      lebensdauer.setVisible(true);
      lHund.setVisible(false);
      lKatze.setVisible(true);      
    }
    
    AuswahlTiere.addItemListener(e -> {
      if (e.getStateChange() == ItemEvent.SELECTED) {
        String tier = (String) AuswahlTiere.getSelectedItem();
        if (tier.equals("Hund")) {
          anzeige.setText("Hund");
          lFellart.setVisible(true);
          lMaulkorb.setVisible(true);
          lFellfarbe.setVisible(false);
          lLebensdauer.setVisible(false);
          fellart.setVisible(true);
          maulkorb.setVisible(true);
          fellfarbe.setVisible(false);
          lebensdauer.setVisible(false);
          lHund.setVisible(true);
          lKatze.setVisible(false);      
        }
        else if (tier.equals("Katze")){
          anzeige.setText("Katze");         
          lFellart.setVisible(false);
          lMaulkorb.setVisible(false);
          lFellfarbe.setVisible(true);
          lLebensdauer.setVisible(true);
          fellart.setVisible(false);
          maulkorb.setVisible(false);
          fellfarbe.setVisible(true);
          lebensdauer.setVisible(true);
          lHund.setVisible(false);
          lKatze.setVisible(true);          
        }
      }
    });
    
    lAnzeigedisplay.setVisible(false);
    anzeigeScrollPane.setVisible(false);
    
    auswahlTiere1.setVisible(false);
    zahl1.setVisible(false);
    
    banzeigen.setVisible(false);
    bentlassen.setVisible(false);
    
    balleanzeigen.setVisible(false);
    balleentlassen.setVisible(false);
    
    bAnzahlHunde.setVisible(false);
    bAnzahlKatzen.setVisible(false);    
  } // end of public TierheimGUI
  
  // Anfang Methoden
  
  public static void main(String[] args) {
    new TierheimGUI();
  } // end of main


  public void tiereaufnehmen_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    String tier = (String) AuswahlTiere.getSelectedItem();
    AuswahlTiere.setVisible(true);
    lName.setVisible(true);
    lAlter.setVisible(true);
    lGeschlecht.setVisible(true);
    name.setVisible(true);
    alter.setVisible(true);
    geschlecht.setVisible(true);
    zahl.setVisible(true);
    aufnehmen.setVisible(true);
    
    lAnzeigedisplay.setVisible(false);
    anzeigeScrollPane.setVisible(false);
    
    auswahlTiere1.setVisible(false);
    zahl1.setVisible(false);
    
    banzeigen.setVisible(false);
    bentlassen.setVisible(false);
    
    balleanzeigen.setVisible(false);
    balleentlassen.setVisible(false);
    
    bAnzahlHunde.setVisible(false);
    bAnzahlKatzen.setVisible(false);     
    
    if (tier.equals("Hund")){
      lFellart.setVisible(true);
      lMaulkorb.setVisible(true);
      fellart.setVisible(true);
      maulkorb.setVisible(true);
      
      lFellfarbe.setVisible(false);
      lLebensdauer.setVisible(false);
      fellfarbe.setVisible(false);
      lebensdauer.setVisible(false);
      
      lHund.setVisible(true);
      lKatze.setVisible(false);      
      
    }
    else if (tier.equals("Katze")) {
      lFellart.setVisible(false);
      lMaulkorb.setVisible(false);
      fellart.setVisible(false);
      maulkorb.setVisible(false);
      
      lFellfarbe.setVisible(true);
      lLebensdauer.setVisible(true);
      fellfarbe.setVisible(true);
      lebensdauer.setVisible(true);
      
      lHund.setVisible(false);
      lKatze.setVisible(true);      
      
    } 
  } // end of tiereaufnehmen_ActionPerformed

  public void tiereverwalten_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    // linke Seite anzeigen
    AuswahlTiere.setVisible(false);
    lName.setVisible(false);
    lAlter.setVisible(false);
    lGeschlecht.setVisible(false);
    lFellart.setVisible(false);
    lLebensdauer.setVisible(false);
    lFellfarbe.setVisible(false);
    lMaulkorb.setVisible(false);
    name.setVisible(false);
    alter.setVisible(false);
    geschlecht.setVisible(false);
    fellart.setVisible(false);
    lebensdauer.setVisible(false);
    fellfarbe.setVisible(false);
    maulkorb.setVisible(false);
    lHund.setVisible(false);
    lKatze.setVisible(false);
    zahl.setVisible(false);
    aufnehmen.setVisible(false); 
    
    // rechte Seite anzeigen
    lAnzeigedisplay.setVisible(true);
    anzeigeScrollPane.setVisible(true);
    
    auswahlTiere1.setVisible(true);
    zahl1.setVisible(true);
    
    banzeigen.setVisible(true);
    bentlassen.setVisible(true);
    
    balleanzeigen.setVisible(true);
    balleentlassen.setVisible(true);
    
    bAnzahlHunde.setVisible(true);
    bAnzahlKatzen.setVisible(true);     
  } // end of tiereverwalten_ActionPerformed
  
  private char getGeschlecht() {
    if (geschlechtRB0.isSelected()) {
      return 'm';
    }
    else if (geschlechtRB1.isSelected()){
      return 'w';
    } 
    else {
      return 'd';
    } 
  }
  
  private void setGeschlecht() {
    geschlechtBG.clearSelection();
  }

  public String geschlechtBG_getSelectedButtonGroupLabel() {
    for (java.util.Enumeration<AbstractButton> e = geschlechtBG.getElements(); e.hasMoreElements();) {
      AbstractButton b = e.nextElement();
      if (b.isSelected()) return b.getText();
    }
    return "";
  }

  public void aufnehmen_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    if (name.getText().equals("") || alter.getText().equals("") || fellart.getText().equals("")){
      anzeige.setText("FÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Â ÃƒÂ¢Ã¢â€šÂ¬Ã¢â€žÂ¢ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬ÃƒÂ¢Ã¢â‚¬Å¾Ã‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€šÃ‚Â ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¾Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Â ÃƒÂ¢Ã¢â€šÂ¬Ã¢â€žÂ¢ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€¦Ã‚Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€¦Ã‚Â¾ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Â ÃƒÂ¢Ã¢â€šÂ¬Ã¢â€žÂ¢ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬ÃƒÂ¢Ã¢â‚¬Å¾Ã‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€¦Ã‚Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Â ÃƒÂ¢Ã¢â€šÂ¬Ã¢â€žÂ¢ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã¢â‚¬Â¦Ãƒâ€šÃ‚Â¡ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã¢â‚¬Â¦Ãƒâ€šÃ‚Â¾ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Â ÃƒÂ¢Ã¢â€šÂ¬Ã¢â€žÂ¢ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬ÃƒÂ¢Ã¢â‚¬Å¾Ã‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€šÃ‚Â ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¾Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Â ÃƒÂ¢Ã¢â€šÂ¬Ã¢â€žÂ¢ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã¢â‚¬Â¦Ãƒâ€šÃ‚Â¡ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€šÃ‚Â¦ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¡ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Â ÃƒÂ¢Ã¢â€šÂ¬Ã¢â€žÂ¢ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬ÃƒÂ¢Ã¢â‚¬Å¾Ã‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€¦Ã‚Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã‚Â¦ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¡ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Â ÃƒÂ¢Ã¢â€šÂ¬Ã¢â€žÂ¢ÃƒÆ’Ã†â€™Ãƒâ€šÃ‚Â¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡Ãƒâ€šÃ‚Â¬ÃƒÆ’Ã¢â‚¬Â¦Ãƒâ€šÃ‚Â¡ÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã‚Â¢ÃƒÂ¢Ã¢â‚¬Å¡Ã‚Â¬Ãƒâ€¦Ã‚Â¡ÃƒÆ’Ã†â€™ÃƒÂ¢Ã¢â€šÂ¬Ã…Â¡ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¼lle alle Felder aus.");
    }
    else if(verwaltung.getHund((int) zahl.getValue()) != null){
      anzeige.setText("Hund existiert schon.");
    } else {
      verwaltung.hundAufnehmen(name.getText(), alter.getInt(), getGeschlecht(), fellart.getText(), maulkorb.isSelected(), zahl.getValue());
      name.setText("");
      alter.setText("");
      setGeschlecht();
      fellart.setText("");
      maulkorb.setSelected(false);
      anzeige.setText("Hund erfolgreich aufgenommen.");
    }
  } // end of aufnehmen_ActionPerformed

  public void banzeigen_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    
  } // end of banzeigen_ActionPerformed

  public void bentlassen_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    
  } // end of bentlassen_ActionPerformed

  public void aufnehmen3_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    
  } // end of aufnehmen3_ActionPerformed

  public void balleanzeigen_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    
  } // end of balleanzeigen_ActionPerformed

  public void balleentlassen_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    
  } // end of balleentlassen_ActionPerformed

  public void bAnzahlHunde_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    
  } // end of bAnzahlHunde_ActionPerformed

  public void bAnzahlKatzen_ActionPerformed(ActionEvent evt) {
    // TODO hier Quelltext einfügen
    
  } // end of bAnzahlKatzen_ActionPerformed

  // Ende Methoden
} // end of class TierheimGUI