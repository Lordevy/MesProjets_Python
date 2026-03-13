import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import java.awt.geom.Line2D.Double;
import java.awt.geom.*;
import java.awt.event.*;

public class Dessin extends JPanel implements ActionListener, MouseListener
{
    private PilePixel pile;
    private boolean pointing;
    ArrayList<Polygone> lesPoly;
    private TestGraphique appli;
    private Color couleur;
    public Dessin(TestGraphique tg)
    {
        addMouseListener(this);
        appli = tg;
        lesPoly = new ArrayList<Polygone>();
        pile = new PilePixel(20);
        pointing = false;
        setBackground(new Color(255,255,255));
        couleur = new Color(0,0,0);
        repaint();
        
    }
    
    protected void paintComponent(Graphics g) 
    {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        super.repaint();
        for(Polygone p : lesPoly)
        {
            Pixel[] pix = p.getPixels();
            for(int i = 0; i<pix.length -1 ; i++)
            {
                
                g.drawLine(pix[i].getX(), pix[i]. getY(), pix[i+1].getX(), pix[i+1]. getY());
            }
            g.drawLine(pix[pix.length-1].getX(), pix[pix.length-1]. getY(), pix[0].getX(), pix[0]. getY());
        }
        
        for(Pixel px : pile.toPixelArray())
        {
            g.drawLine(px.getX()-2,px.getY(), px.getX()+2,px.getY());
            g.drawLine(px.getX(),px.getY()-2, px.getX(),px.getY()+2);
        }
        
        
    }
    
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == appli.getStart())
        {
            pointing = true;
        }
        
        if(e.getSource() == appli.getStop())
        {
            pointing = false;
           
            Polygone poly = new Polygone(pile);
            if(poly.getPixels().length>2)
            {
                
                lesPoly.add(poly);
            }
            pile = new PilePixel(20);
            repaint();
        }
        
        
    }
    
    public void mouseClicked(MouseEvent e){
        if(pointing)
        {
            Pixel p = new Pixel(e.getX(), e.getY());
            pile.empiler(p);
        }    
    }
    
    public void mousePressed(MouseEvent e){}
    
    public void mouseReleased(MouseEvent e){}
    
    public void mouseEntered(MouseEvent e){}
    
    public void mouseExited(MouseEvent e){}
    
    public void translater()
    {
        for(Polygone p : lesPoly)
        {
            p.translater(20,20);
        }
        repaint();
    }
    
    public void ajoutTranslation()
    {
        ArrayList<Polygone> res = new ArrayList<Polygone>();
        for(Polygone p : lesPoly)
        {
            res.add(p.resultatTranslation(20,20));
        }
        for(Polygone p : res)
        {
            lesPoly.add(p);
        }
        repaint();
           
    }
}