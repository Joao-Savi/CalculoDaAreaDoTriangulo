package ui;

import javax.swing.*;
import java.awt.*;
import entities.Calculo;

class InterfaceGrafica extends JFrame {

    private JTextField ladoAx = new JTextField(6);
    private JTextField ladoBx = new JTextField(6);
    private JTextField ladoCx = new JTextField(6);

    private JTextField ladoAy = new JTextField(6);
    private JTextField ladoBy = new JTextField(6);
    private JTextField ladoCy = new JTextField(6);

    private JTextArea resultado = new JTextArea(10, 30);

    InterfaceGrafica() {
        super("Comparação de Triângulos - GUI");

        JPanel painelX = new JPanel();
        painelX.setBorder(BorderFactory.createTitledBorder("Triângulo X"));
        painelX.add(new JLabel("Lado A:")); painelX.add(ladoAx);
        painelX.add(new JLabel("Lado B:")); painelX.add(ladoBx);
        painelX.add(new JLabel("Lado C:")); painelX.add(ladoCx);

        JPanel painelY = new JPanel();
        painelY.setBorder(BorderFactory.createTitledBorder("Triângulo Y"));
        painelY.add(new JLabel("Lado A:")); painelY.add(ladoAy);
        painelY.add(new JLabel("Lado B:")); painelY.add(ladoBy);
        painelY.add(new JLabel("Lado C:")); painelY.add(ladoCy);

        JButton calcularBtn = new JButton("Calcular");
        calcularBtn.addActionListener(e -> calcularTriangulos());

        resultado.setEditable(false);

        setLayout(new BorderLayout());
        JPanel painelEntrada = new JPanel(new GridLayout(2, 1));
        painelEntrada.add(painelX);
        painelEntrada.add(painelY);

        add(painelEntrada, BorderLayout.NORTH);
        add(calcularBtn, BorderLayout.CENTER);
        add(new JScrollPane(resultado), BorderLayout.SOUTH);

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void calcularTriangulos() {
        try {
            double ax = Double.parseDouble(ladoAx.getText().trim());
            double bx = Double.parseDouble(ladoBx.getText().trim());
            double cx = Double.parseDouble(ladoCx.getText().trim());

            double ay = Double.parseDouble(ladoAy.getText().trim());
            double by = Double.parseDouble(ladoBy.getText().trim());
            double cy = Double.parseDouble(ladoCy.getText().trim());

            Calculo calcX = new Calculo();
            calcX.definirLados(ax, bx, cx); // pode lançar IllegalArgumentException

            Calculo calcY = new Calculo();
            calcY.definirLados(ay, by, cy);

            double areaX = calcX.getArea();
            double perimetroX = calcX.getPerimetro();
            double areaY = calcY.getArea();
            double perimetroY = calcY.getPerimetro();

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("Triângulo X → Área: %.4f | Perímetro: %.4f%n", areaX, perimetroX));
            sb.append(String.format("Triângulo Y → Área: %.4f | Perímetro: %.4f%n", areaY, perimetroY));

            if (areaX > areaY) sb.append("O triângulo X possui a maior área.\n");
            else if (areaY > areaX) sb.append("O triângulo Y possui a maior área.\n");
            else sb.append("Ambos os triângulos têm áreas iguais.\n");

            if (perimetroX > perimetroY) sb.append("O triângulo X possui o maior perímetro.\n");
            else if (perimetroY > perimetroX) sb.append("O triângulo Y possui o maior perímetro.\n");
            else sb.append("Ambos os triângulos têm perímetros iguais.\n");

            resultado.setText(sb.toString());

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this,
                    "Digite apenas números válidos (ex: 3.0).",
                    "Erro de entrada",
                    JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException iae) {
            // Mensagem clara gerada em Calculo.validarTriangulo(...)
            JOptionPane.showMessageDialog(this,
                    iae.getMessage(),
                    "Triângulo inválido",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
