<h1>Sistema de Comparação de Triângulos — Documentação e Passo a Passo</h1>

<h2>1️⃣ Pacotes e Arquivos</h2>
<p>O sistema está organizado em três pacotes:</p>

<table>
    <tr>
        <th>Pacote</th>
        <th>Conteúdo</th>
    </tr>
    <tr>
        <td>entities</td>
        <td>Classes relacionadas à lógica e regras de negócio: <code>FormaGeometrica</code>, <code>Triangulo</code>, <code>Calculo</code>.</td>
    </tr>
    <tr>
        <td>application</td>
        <td>Código do modo console: <code>Main</code>, <code>Aplicacao</code>.</td>
    </tr>
    <tr>
        <td>ui</td>
        <td>Código da interface gráfica: <code>InterfaceGrafica</code>, <code>UIRunner</code>.</td>
    </tr>
</table>

<hr>

<h2>2️⃣ Pacote entities</h2>

<h3>2.1 FormaGeometrica.java</h3>
<pre><code>abstract class FormaGeometrica {
    protected double area;
    protected double perimetro;

    public double getArea() { return area; }
    public double getPerimetro() { return perimetro; }
}</code></pre>

<p><strong>Explicação passo a passo:</strong></p>
<ul>
    <li>Classe abstrata que representa qualquer forma geométrica.</li>
    <li>Campos <code>area</code> e <code>perimetro</code> armazenam os resultados do cálculo.</li>
    <li>Métodos <code>getArea()</code> e <code>getPerimetro()</code> permitem leitura externa, mantendo o encapsulamento.</li>
</ul>

<h3>2.2 Triangulo.java</h3>
<pre><code>class Triangulo extends FormaGeometrica {
    private double a, b, c;

    Triangulo(double a, double b, double c) { ... }

    double getA() { return a; }
    double getB() { return b; }
    double getC() { return c; }

    void setArea(double area) { this.area = area; }
    void setPerimetro(double perimetro) { this.perimetro = perimetro; }
}</code></pre>

<p><strong>Explicação:</strong></p>
<ul>
    <li>Representa o triângulo com lados privados <code>a, b, c</code>.</li>
    <li>Setters <code>setArea</code> e <code>setPerimetro</code> são package-private, garantindo que somente <code>Calculo</code> possa modificar os resultados.</li>
    <li>Herda <code>area</code> e <code>perimetro</code> de <code>FormaGeometrica</code>.</li>
</ul>

<h3>2.3 Calculo.java</h3>
<pre><code>public class Calculo {
    private Triangulo triangulo;

    public void definirLados(double a, double b, double c) { ... }

    private void validarTriangulo(double a, double b, double c) { ... }

    private void calcular() { ... }

    public double getArea() { return triangulo.getArea(); }
    public double getPerimetro() { return triangulo.getPerimetro(); }
}</code></pre>

<p><strong>Passo a passo:</strong></p>
<ul>
    <li><code>definirLados()</code> recebe os lados do triângulo e chama <code>validarTriangulo()</code>.</li>
    <li><code>validarTriangulo()</code> garante que todos os lados são &gt; 0 e a soma de dois lados seja maior que o terceiro. Lança <code>IllegalArgumentException</code> se inválido.</li>
    <li><code>calcular()</code> calcula perímetro e área usando a fórmula de Heron.</li>
    <li><code>getArea()</code> e <code>getPerimetro()</code> retornam os resultados.</li>
</ul>

<hr>

<h2>3️⃣ Pacote application (modo console)</h2>

<h3>3.1 Aplicacao.java</h3>
<pre><code>class Aplicacao {
    public static void executar() { ... }
}</code></pre>

<p><strong>Passo a passo:</strong></p>
<ul>
    <li>Solicita ao usuário os lados do triângulo X e Y.</li>
    <li>Captura exceções de entrada inválida (<code>InputMismatchException</code>) ou triângulo inválido (<code>IllegalArgumentException</code>).</li>
    <li>Calcula áreas e perímetros via <code>Calculo</code>.</li>
    <li>Mostra resultados no console e compara triângulos.</li>
</ul>

<h3>3.2 Main.java</h3>
<pre><code>public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ...
        if (opcao == 1) Aplicacao.executar();
        else if (opcao == 2) UIRunner.abrir();
    }
}</code></pre>

<p><strong>Explicação:</strong></p>
<ul>
    <li>Pergunta ao usuário se deseja modo console (1) ou GUI (2).</li>
    <li>Chama <code>Aplicacao.executar()</code> para console ou <code>UIRunner.abrir()</code> para GUI.</li>
    <li>Garante entrada válida e tratamento de erros no menu inicial.</li>
</ul>

<hr>

<h2>4️⃣ Pacote ui (interface gráfica)</h2>

<h3>4.1 InterfaceGrafica.java</h3>
<pre><code>class InterfaceGrafica extends JFrame { ... }</code></pre>

<p><strong>Passo a passo:</strong></p>
<ul>
    <li>Cria campos de entrada (<code>JTextField</code>) para os lados de dois triângulos.</li>
    <li>Cria botão <strong>Calcular</strong> com <code>ActionListener</code>.</li>
    <li>Ao clicar, lê valores, cria objetos <code>Calculo</code>, calcula área e perímetro e captura erros (<code>NumberFormatException</code>, <code>IllegalArgumentException</code>).</li>
    <li>Exibe resultados em <code>JTextArea</code> ou <code>JOptionPane</code>.</li>
    <li>Usa <code>GridLayout</code> e <code>BorderLayout</code> para organizar componentes.</li>
</ul>

<h3>4.2 UIRunner.java</h3>
<pre><code>public class UIRunner {
    public static void abrir() {
        SwingUtilities.invokeLater(() -> new InterfaceGrafica());
    }
}</code></pre>

<p><strong>Explicação:</strong></p>
<ul>
    <li>Cria a GUI no Event Dispatch Thread (EDT), necessário para Swing.</li>
    <li>Permite que <code>Main</code> abra a interface sem acessar diretamente <code>InterfaceGrafica</code>.</li>
</ul>

<hr>

<h2>5️⃣ Fluxo geral do sistema</h2>
<ul>
    <li>Programa inicia → <code>Main.main()</code>.</li>
    <li>Usuário escolhe Console ou GUI.</li>
    <li>Console → <code>Aplicacao.executar()</code> → <code>Calculo</code> → resultados exibidos.</li>
    <li>GUI → <code>UIRunner.abrir()</code> → <code>InterfaceGrafica</code> → <code>Calculo</code> → resultados exibidos.</li>
    <li><code>Calculo.validarTriangulo()</code> impede cálculos inválidos.</li>
    <li>Encapsulamento: <code>Triangulo</code> e <code>FormaGeometrica</code> são package-private, <code>InterfaceGrafica</code> também.</li>
</ul>

<hr>

<h2>6️⃣ Benefícios dessa refatoração</h2>
<ul>
    <li>Separação de responsabilidades: <code>entities</code> → lógica, <code>application</code> → console, <code>ui</code> → GUI.</li>
    <li>Encapsulamento: nenhuma manipulação direta de lados, área ou perímetro fora de <code>entities</code>.</li>
    <li>Tratamento de erros amigável no console e GUI.</li>
    <li>Validação centralizada para triângulos inválidos.</li>
    <li>Flexibilidade para adicionar novas interfaces (ex.: web).</li>
</ul>

<hr>

<h2>Diagrama de Classes e Fluxo do Sistema</h2>
<pre><code>

|      Main       |
|-----------------|
| - Pergunta modo |

         |
         | 1 → Console
         v

|   Aplicacao     |
|-----------------|
| - Lê lados X/Y  |
| - Chama Calculo |
| - Mostra resultados |

         |
         v

|     Calculo     |
|-----------------|
| - Validar triângulo |
| - Criar Triangulo   |
| - Calcular área e perímetro |

         |
         v

|    Triangulo    |
|-----------------|
| - Lados a, b, c |
| - Armazena área e perímetro |

         ^
         |
         | herda

| FormaGeometrica |
|-----------------|
| - area          |
| - perimetro     |


-----------------------------------------------------
         |
         | 2 → GUI
         v

|    UIRunner     |
|-----------------|
| - Chama InterfaceGrafica no EDT |
         |
         v
| InterfaceGrafica     |
|----------------------|
| - Recebe entradas X/Y|
| - Cria objetos Calculo |
| - Exibe resultados   |
| - Trata erros (JOptionPane) |
