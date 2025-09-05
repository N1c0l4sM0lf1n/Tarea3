package org.example;

import javax.swing.*;
import java.awt.*;

public class VentanaSaludo extends JFrame {

    private JTextField campoTexto;
    private JLabel etiquetaSaludo;
    private JButton botonSaludar;
    private JButton botonLimpiar;

    public VentanaSaludo() {
        super("App de Saludo ICC490");
        configurarVentana();
        inicializarComponentes();
        agregarEventos();
    }

    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(230, 240, 255));
        setLayout(new BorderLayout());
    }

    private void inicializarComponentes() {
        JPanel topPanel = crearPanelSuperior();
        JPanel centerPanel = crearPanelCentral();

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

    private JPanel crearPanelSuperior() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.setBackground(new Color(220, 235, 250));

        campoTexto = new JTextField(15);
        campoTexto.setFont(new Font("Comic Sans MS", Font.PLAIN, 16));

        botonSaludar = new JButton("Saludar");
        botonSaludar.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        botonSaludar.setBackground(new Color(79, 108, 220));
        botonSaludar.setForeground(Color.BLACK);

        botonLimpiar = new JButton("Limpiar");
        botonLimpiar.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        botonLimpiar.setBackground(new Color(200, 80, 80));
        botonLimpiar.setForeground(Color.WHITE);

        topPanel.add(campoTexto);
        topPanel.add(botonSaludar);
        topPanel.add(botonLimpiar);

        return topPanel;
    }

    private JPanel crearPanelCentral() {
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        centerPanel.setBackground(new Color(230, 240, 255));

        etiquetaSaludo = new JLabel("");
        etiquetaSaludo.setFont(new Font("Comic Sans MS", Font.ITALIC, 20));
        etiquetaSaludo.setForeground(new Color(50, 50, 120));

        centerPanel.add(etiquetaSaludo);
        return centerPanel;
    }

    private void agregarEventos() {
        Runnable accionSaludar = () -> {
            String nombre = campoTexto.getText();
            if (nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa tu nombre.");
            } else {
                Usuario usuario = new Usuario(nombre.trim());
                etiquetaSaludo.setText(usuario.getSaludo());
            }
        };

        botonSaludar.addActionListener(e -> accionSaludar.run());
        campoTexto.addActionListener(e -> accionSaludar.run());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaSaludo ventana = new VentanaSaludo();
            ventana.setVisible(true);
        });
    }
}

class Usuario {
    private final String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getSaludo() {
        return "Hola: " + nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
