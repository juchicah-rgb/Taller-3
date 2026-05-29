package com.mycompany.taller3_2;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/* =========================
   CLASE FIGURA GEOMETRICA
========================= */

class FiguraGeometrica {

    private double volumen;
    private double superficie;

    public void setVolumen(double volumen) {
        this.volumen = volumen;
    }

    public void setSuperficie(double superficie) {
        this.superficie = superficie;
    }

    public double getVolumen() {
        return volumen;
    }

    public double getSuperficie() {
        return superficie;
    }
}

/* =========================
   CLASE CILINDRO
========================= */

class Cilindro extends FiguraGeometrica {

    private double radio;
    private double altura;

    public Cilindro(double radio, double altura) {
        this.radio = radio;
        this.altura = altura;

        setVolumen(calcularVolumen());
        setSuperficie(calcularSuperficie());
        }

    public double calcularVolumen() {
        return Math.PI * altura * Math.pow(radio, 2);
        }

    public double calcularSuperficie() {
        double lado = 2 * Math.PI * radio * altura;
        double tapas = 2 * Math.PI * Math.pow(radio, 2);

        return lado + tapas;
    }
}

/* =========================
   CLASE ESFERA
========================= */

class Esfera extends FiguraGeometrica {

    private double radio;

    public Esfera(double radio) {
        this.radio = radio;

        setVolumen(calcularVolumen());
        setSuperficie(calcularSuperficie());
    }

    public double calcularVolumen() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radio, 3);
    }

    public double calcularSuperficie() {
        return 4 * Math.PI * Math.pow(radio, 2);
    }
}

/* =========================
   CLASE PIRAMIDE
========================= */

class Piramide extends FiguraGeometrica {

    private double base;
    private double altura;
    private double apotema;

    public Piramide(double base, double altura, double apotema) {
        this.base = base;
        this.altura = altura;
        this.apotema = apotema;

        setVolumen(calcularVolumen());
        setSuperficie(calcularSuperficie());
    }

    public double calcularVolumen() {
        return (Math.pow(base, 2) * altura) / 3;
    }

    public double calcularSuperficie() {
        double areaBase = Math.pow(base, 2);
        double areaLados = 2 * base * apotema;

        return areaBase + areaLados;
    }
}

/* =========================
   VENTANA PRINCIPAL
========================= */

class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;

    private JButton botonCilindro;
    private JButton botonEsfera;
    private JButton botonPiramide;

    public VentanaPrincipal() {

        setTitle("Figuras Geometricas");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        inicio();
    }

    public void inicio() {

        contenedor = getContentPane();
        contenedor.setLayout(null);

        JLabel titulo = new JLabel("Seleccione una figura geometrica");
        titulo.setBounds(90, 20, 250, 30);

        botonCilindro = new JButton("Cilindro");
        botonCilindro.setBounds(40, 90, 100, 30);

        botonEsfera = new JButton("Esfera");
        botonEsfera.setBounds(145, 90, 100, 30);

        botonPiramide = new JButton("Piramide");
        botonPiramide.setBounds(250, 90, 100, 30);

        botonCilindro.addActionListener(this);
        botonEsfera.addActionListener(this);
        botonPiramide.addActionListener(this);

        contenedor.add(titulo);
        contenedor.add(botonCilindro);
        contenedor.add(botonEsfera);
        contenedor.add(botonPiramide);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == botonCilindro) {
            new VentanaCilindro().setVisible(true);
        }

        if (e.getSource() == botonEsfera) {
            new VentanaEsfera().setVisible(true);
        }

        if (e.getSource() == botonPiramide) {
            new VentanaPiramide().setVisible(true);
        }
    }
}

/* =========================
   VENTANA CILINDRO
========================= */

class VentanaCilindro extends JFrame implements ActionListener {

    private Container contenedor;

    private JLabel labelRadio;
    private JLabel labelAltura;
    private JLabel resultadoVolumen;
    private JLabel resultadoSuperficie;

    private JTextField campoRadio;
    private JTextField campoAltura;

    private JButton calcular;

    public VentanaCilindro() {

        setTitle("Cilindro");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        inicio();
    }

    public void inicio() {

        contenedor = getContentPane();
        contenedor.setLayout(null);

        labelRadio = new JLabel("Radio:");
        labelRadio.setBounds(30, 30, 100, 30);

        campoRadio = new JTextField();
        campoRadio.setBounds(140, 30, 180, 30);

        labelAltura = new JLabel("Altura:");
        labelAltura.setBounds(30, 80, 100, 30);

        campoAltura = new JTextField();
        campoAltura.setBounds(140, 80, 180, 30);

        calcular = new JButton("Calcular");
        calcular.setBounds(140, 130, 120, 35);

        resultadoVolumen = new JLabel("Volumen:");
        resultadoVolumen.setBounds(30, 190, 320, 30);

        resultadoSuperficie = new JLabel("Superficie:");
        resultadoSuperficie.setBounds(30, 220, 320, 30);

        calcular.addActionListener(this);

        contenedor.add(labelRadio);
        contenedor.add(campoRadio);
        contenedor.add(labelAltura);
        contenedor.add(campoAltura);
        contenedor.add(calcular);
        contenedor.add(resultadoVolumen);
        contenedor.add(resultadoSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            double radio = Double.parseDouble(campoRadio.getText());
            double altura = Double.parseDouble(campoAltura.getText());

            Cilindro c = new Cilindro(radio, altura);

            resultadoVolumen.setText(
                    "Volumen: " + String.format("%.2f", c.calcularVolumen())
            );

            resultadoSuperficie.setText(
                    "Superficie: " + String.format("%.2f", c.calcularSuperficie())
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Ingrese solo numeros",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

/* =========================
   VENTANA ESFERA
========================= */

class VentanaEsfera extends JFrame implements ActionListener {

    private Container contenedor;

    private JLabel labelRadio;
    private JLabel resultadoVolumen;
    private JLabel resultadoSuperficie;

    private JTextField campoRadio;

    private JButton calcular;

    public VentanaEsfera() {

        setTitle("Esfera");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setResizable(false);

        inicio();
    }

    public void inicio() {

        contenedor = getContentPane();
        contenedor.setLayout(null);

        labelRadio = new JLabel("Radio:");
        labelRadio.setBounds(30, 30, 100, 30);

        campoRadio = new JTextField();
        campoRadio.setBounds(140, 30, 180, 30);

        calcular = new JButton("Calcular");
        calcular.setBounds(140, 90, 120, 35);

        resultadoVolumen = new JLabel("Volumen:");
        resultadoVolumen.setBounds(30, 150, 320, 30);

        resultadoSuperficie = new JLabel("Superficie:");
        resultadoSuperficie.setBounds(30, 180, 320, 30);

        calcular.addActionListener(this);

        contenedor.add(labelRadio);
        contenedor.add(campoRadio);
        contenedor.add(calcular);
        contenedor.add(resultadoVolumen);
        contenedor.add(resultadoSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            double radio = Double.parseDouble(campoRadio.getText());

            Esfera es = new Esfera(radio);

            resultadoVolumen.setText(
                    "Volumen: " + String.format("%.2f", es.calcularVolumen())
            );

            resultadoSuperficie.setText(
                    "Superficie: " + String.format("%.2f", es.calcularSuperficie())
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Ingrese solo numeros",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

/* =========================
   VENTANA PIRAMIDE
========================= */

class VentanaPiramide extends JFrame implements ActionListener {

    private Container contenedor;

    private JLabel labelBase;
    private JLabel labelAltura;
    private JLabel labelApotema;

    private JLabel resultadoVolumen;
    private JLabel resultadoSuperficie;

    private JTextField campoBase;
    private JTextField campoAltura;
    private JTextField campoApotema;

    private JButton calcular;

    public VentanaPiramide() {

        setTitle("Piramide");
        setSize(420, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        inicio();
    }

    public void inicio() {

        contenedor = getContentPane();
        contenedor.setLayout(null);

        labelBase = new JLabel("Base:");
        labelBase.setBounds(30, 30, 100, 30);

        campoBase = new JTextField();
        campoBase.setBounds(140, 30, 180, 30);

        labelAltura = new JLabel("Altura:");
        labelAltura.setBounds(30, 80, 100, 30);

        campoAltura = new JTextField();
        campoAltura.setBounds(140, 80, 180, 30);

        labelApotema = new JLabel("Apotema:");
        labelApotema.setBounds(30, 130, 100, 30);

        campoApotema = new JTextField();
        campoApotema.setBounds(140, 130, 180, 30);

        calcular = new JButton("Calcular");
        calcular.setBounds(140, 180, 120, 35);

        resultadoVolumen = new JLabel("Volumen:");
        resultadoVolumen.setBounds(30, 240, 320, 30);

        resultadoSuperficie = new JLabel("Superficie:");
        resultadoSuperficie.setBounds(30, 270, 320, 30);

        calcular.addActionListener(this);

        contenedor.add(labelBase);
        contenedor.add(campoBase);
        contenedor.add(labelAltura);
        contenedor.add(campoAltura);
        contenedor.add(labelApotema);
        contenedor.add(campoApotema);
        contenedor.add(calcular);
        contenedor.add(resultadoVolumen);
        contenedor.add(resultadoSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            double base = Double.parseDouble(campoBase.getText());
            double altura = Double.parseDouble(campoAltura.getText());
            double apotema = Double.parseDouble(campoApotema.getText());

            Piramide p = new Piramide(base, altura, apotema);

            resultadoVolumen.setText(
                    "Volumen: " + String.format("%.2f", p.calcularVolumen())
            );

            resultadoSuperficie.setText(
                    "Superficie: " + String.format("%.2f", p.calcularSuperficie())
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Ingrese solo numeros",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

/* =========================
   MAIN
========================= */

public class Taller3_2 {

    public static void main(String[] args) {

        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}