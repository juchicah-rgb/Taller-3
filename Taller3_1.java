package com.mycompany.taller3_1;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

class Notas {

    double[] listaNotas;

    public Notas() {
        listaNotas = new double[5];
    }

    // Calcular promedio
    double calcularPromedio() {

        double suma = 0;

        for (int i = 0; i < listaNotas.length; i++) {
            suma += listaNotas[i];
        }

        return suma / listaNotas.length;
    }

    // Calcular desviación estándar
    double calcularDesviacion() {

        double promedio = calcularPromedio();
        double suma = 0;

        for (int i = 0; i < listaNotas.length; i++) {

            suma += Math.pow(listaNotas[i] - promedio, 2);
        }

        return Math.sqrt(suma / listaNotas.length);
    }

    // Calcular nota mayor
    double calcularMayor() {

        double mayor = listaNotas[0];

        for (int i = 0; i < listaNotas.length; i++) {

            if (listaNotas[i] > mayor) {
                mayor = listaNotas[i];
            }
        }

        return mayor;
    }

    // Calcular nota menor
    double calcularMenor() {

        double menor = listaNotas[0];

        for (int i = 0; i < listaNotas.length; i++) {

            if (listaNotas[i] < menor) {
                menor = listaNotas[i];
            }
        }

        return menor;
    }
}

class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;

    private JLabel nota1, nota2, nota3, nota4, nota5;
    private JLabel promedio, desviacion, mayor, menor;

    private JTextField campoNota1, campoNota2,
            campoNota3, campoNota4, campoNota5;

    private JButton calcular, limpiar;

    public VentanaPrincipal() {

        iniciarComponentes();

        setTitle("Sistema de Notas");
        setSize(400, 600); // VENTANA MÁS GRANDE
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void iniciarComponentes() {

        contenedor = getContentPane();
        contenedor.setLayout(null);

        // NOTA 1
        nota1 = new JLabel("Nota 1:");
        nota1.setBounds(40, 40, 100, 30);

        campoNota1 = new JTextField();
        campoNota1.setBounds(150, 40, 180, 30);

        // NOTA 2
        nota2 = new JLabel("Nota 2:");
        nota2.setBounds(40, 90, 100, 30);

        campoNota2 = new JTextField();
        campoNota2.setBounds(150, 90, 180, 30);

        // NOTA 3
        nota3 = new JLabel("Nota 3:");
        nota3.setBounds(40, 140, 100, 30);

        campoNota3 = new JTextField();
        campoNota3.setBounds(150, 140, 180, 30);

        // NOTA 4
        nota4 = new JLabel("Nota 4:");
        nota4.setBounds(40, 190, 100, 30);

        campoNota4 = new JTextField();
        campoNota4.setBounds(150, 190, 180, 30);

        // NOTA 5
        nota5 = new JLabel("Nota 5:");
        nota5.setBounds(40, 240, 100, 30);

        campoNota5 = new JTextField();
        campoNota5.setBounds(150, 240, 180, 30);

        // BOTÓN CALCULAR
        calcular = new JButton("Calcular");
        calcular.setBounds(50, 320, 120, 40);
        calcular.addActionListener(this);

        // BOTÓN LIMPIAR
        limpiar = new JButton("Limpiar");
        limpiar.setBounds(200, 320, 120, 40);
        limpiar.addActionListener(this);

        // RESULTADOS
        promedio = new JLabel("Promedio:");
        promedio.setBounds(40, 400, 300, 30);

        desviacion = new JLabel("Desviación:");
        desviacion.setBounds(40, 440, 300, 30);

        mayor = new JLabel("Nota mayor:");
        mayor.setBounds(40, 480, 300, 30);

        menor = new JLabel("Nota menor:");
        menor.setBounds(40, 520, 300, 30);

        // AGREGAR COMPONENTES
        contenedor.add(nota1);
        contenedor.add(campoNota1);

        contenedor.add(nota2);
        contenedor.add(campoNota2);

        contenedor.add(nota3);
        contenedor.add(campoNota3);

        contenedor.add(nota4);
        contenedor.add(campoNota4);

        contenedor.add(nota5);
        contenedor.add(campoNota5);

        contenedor.add(calcular);
        contenedor.add(limpiar);

        contenedor.add(promedio);
        contenedor.add(desviacion);

        contenedor.add(mayor);
        contenedor.add(menor);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // BOTÓN CALCULAR
        if (e.getSource() == calcular) {

            try {

                // VALIDAR CAMPOS VACÍOS
                if (campoNota1.getText().isEmpty()
                        || campoNota2.getText().isEmpty()
                        || campoNota3.getText().isEmpty()
                        || campoNota4.getText().isEmpty()
                        || campoNota5.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Debe ingresar las 5 notas.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                Notas notas = new Notas();

                notas.listaNotas[0] = Double.parseDouble(campoNota1.getText());
                notas.listaNotas[1] = Double.parseDouble(campoNota2.getText());
                notas.listaNotas[2] = Double.parseDouble(campoNota3.getText());
                notas.listaNotas[3] = Double.parseDouble(campoNota4.getText());
                notas.listaNotas[4] = Double.parseDouble(campoNota5.getText());

                promedio.setText(
                        "Promedio: "
                        + String.format("%.2f",
                                notas.calcularPromedio())
                );

                desviacion.setText(
                        "Desviación: "
                        + String.format("%.2f",
                                notas.calcularDesviacion())
                );

                mayor.setText(
                        "Nota mayor: "
                        + notas.calcularMayor()
                );

                menor.setText(
                        "Nota menor: "
                        + notas.calcularMenor()
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Solo se permiten números.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        // BOTÓN LIMPIAR
        if (e.getSource() == limpiar) {

            campoNota1.setText("");
            campoNota2.setText("");
            campoNota3.setText("");
            campoNota4.setText("");
            campoNota5.setText("");

            promedio.setText("Promedio:");
            desviacion.setText("Desviación:");
            mayor.setText("Nota mayor:");
            menor.setText("Nota menor:");
        }
    }
}

public class Taller3_1 {

    public static void main(String[] args) {

        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}