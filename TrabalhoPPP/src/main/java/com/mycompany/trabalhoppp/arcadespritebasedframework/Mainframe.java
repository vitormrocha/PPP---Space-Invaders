package com.mycompany.trabalhoppp.arcadespritebasedframework;

import javax.swing.JFrame;

public abstract class Mainframe extends JFrame {
    protected abstract AbstractBoard createBoard();
    
    public Mainframe(String title) {
        setTitle(title);
        setSize(Commons.BOARD_WIDTH, Commons.BOARD_HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        
        add(createBoard());
        setVisible(true);
    }
}
