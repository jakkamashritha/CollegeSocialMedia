package com.collegesocialmedia.gui;

import java.awt.*;
import java.awt.event.*;

public class TextInputDialog extends Dialog {

    private String input = null;

    public TextInputDialog(Frame parent, String message) {
        super(parent, "Input", true);
        setLayout(new FlowLayout());
        add(new Label(message));

        TextField tf = new TextField(20);
        add(tf);

        Button ok = new Button("OK");
        ok.addActionListener(e -> {
            input = tf.getText();
            dispose();
        });
        add(ok);

        setSize(300, 150);
        setVisible(true);
    }

    public String getInput() {
        return input;
    }
}
