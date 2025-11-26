package calculadora;

/**
 * <p>
 * <strong>Projeto Calculadora</strong>
 * </p>
 *
 * <p>
 * Esta classe fornece operações matemáticas básicas como soma, subtração,
 * multiplicação e divisão, além de um método principal que seleciona a operação
 * desejada com base em um operador informado pelo usuário.
 * </p>
 *
 * <p>
 * Esse projeto é utilizado para demonstrar:
 * </p>
 * <ul>
 * <li>Técnicas de revisão estática (caixa branca)</li>
 * <li>Técnicas de revisão (caixa branca)</li>
 * <li>Aplicação de refatoração em código Java</li>
 * <li>Documentação com JavaDoc</li>
 * </ul>
 *
 * <p>
 * Após a refatoração, os métodos desta classe são <strong>métodos
 * puros</strong>,
 * sem efeitos colaterais, permitindo maior legibilidade e facilitando testes
 * unitários.
 * </p>
 *
 * @author Kauê Felippe Tiburcio - RA 247721
 * @version 1.0
 */
public class Calculadora {

    /**
     * Método para somar dois números inteiros.
     *
     * @param a o primeiro número
     * @param b o segundo número
     * @return a soma de {@code a} e {@code b}
     */
    public int somar(int a, int b) {
        return a + b;
    }

    /**
     * Método para subtrair dois números inteiros.
     *
     * @param a o primeiro número
     * @param b o segundo número
     * @return a subtração de {@code a} e {@code b}
     */
    public int subtrair(int a, int b) {
        return a - b;
    }

    /**
     * Método para multiplicar dois números inteiros.
     *
     * @param a o primeiro número
     * @param b o segundo número
     * @return a multiplicação de {@code a} e {@code b}
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Método para dividir dois números inteiros.
     *
     * @param a o primeiro número
     * @param b o segundo número
     * @return a divisão de {@code a} por {@code b}
     * @throws IllegalArgumentException se {@code b} for zero
     */
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida");
        }
        return a / b;
    }

    /**
     * <p>
     * Método para calcular uma operação matemática básica entre dois números
     * inteiros.
     * <p>
     *
     * <p>
     * Operadores aceitos:
     * <p>
     * <ul>
     * <li>"+: Soma</li>
     * <li>"-": Subtração</li>
     * <li>"*": Multiplicação</li>
     * <li>"/": Divisão</li>
     * </ul>
     * 
     * @param a        o primeiro número
     * @param b        o segundo número
     * @param operador o operador matemático
     * @return o resultado da operação
     * @throws IllegalArgumentException se o operador for inválido ou se houver
     *                                  divisão por zero
     */
    public int calcular(int a, int b, String operador) {
        return switch (operador) {
            case "+" -> somar(a, b);
            case "-" -> subtrair(a, b);
            case "*" -> multiplicar(a, b);
            case "/" -> dividir(a, b);
            default -> throw new IllegalArgumentException("Operador inválido: " + operador);
        };
    }
}
