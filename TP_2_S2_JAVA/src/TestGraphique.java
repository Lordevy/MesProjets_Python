 
import java.awt.Dimension;
import java.awt.Frame;

import java.awt.event.*;

import java.awt.Rectangle;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TestGraphique extends JDialog implements ActionListener {
    private Dessin jPanelDessin ;
    private JPanel jPanelBoutons = new JPanel();
    private JButton jBStart = new JButton();
    private JButton jBFinir = new JButton();
    private JButton testTranslation = new JButton();
    private JButton jBTestCopieTranslation = new JButton();
    

    public TestGraphique() {
        this(null, "", false);
                            
        setVisible(true);
    }

    public TestGraphique(Frame parent, String title, boolean modal) {
        super(parent, title, modal);
        try {
            jbInit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void jbInit() throws Exception {
        this.setSize(new Dimension(531, 462));
        this.getContentPane().setLayout( null );
        jPanelDessin = new Dessin(this);
        jPanelDessin.setBounds(new Rectangle(0, 0, 405, 430));
        jPanelBoutons.setBounds(new Rectangle(405, 0, 125, 430));
        jBStart.setText("Commencer");
        jBStart.addActionListener(this);
        jBStart.addActionListener(jPanelDessin);
        jBFinir.setText("Finir");
        jBFinir.setVisible(false);
        jBFinir.addActionListener(this);
        jBFinir.addActionListener(jPanelDessin);
        testTranslation.setText("test Translation");
        testTranslation.addActionListener(this);
        jBTestCopieTranslation.setText("Test copie translation");
        jBTestCopieTranslation.addActionListener(this);
        jPanelBoutons.add(jBStart, null);
        jPanelBoutons.add(jBFinir, null);
        jPanelBoutons.add(testTranslation, null);
        jPanelBoutons.add(jBTestCopieTranslation, null);
        this.getContentPane().add(jPanelBoutons, null);
        this.getContentPane().add(jPanelDessin, null);
        
    }
    
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==jBStart )
        {
            jBFinir.setVisible(true);
            jBStart.setVisible(false);
         
        }
        if(e.getSource()==jBFinir )
        {
            jBFinir.setVisible(false);
            jBStart.setVisible(true);
           
        }
        if(e.getSource()==testTranslation )
        {
            jPanelDessin.translater();
        }
        if(e.getSource()==jBTestCopieTranslation )
        {
            jPanelDessin.ajoutTranslation();
        }
    }
    
    public JButton getStart()
    {
        return jBStart;
    }
    public JButton getStop()
    {
        return jBFinir;
    }
    public static void main(String[] args){
        TestGraphique tg = new TestGraphique();
        
    }
}
