package enumeration;

import java.util.function.BiFunction;

public enum OperacaoEnum {

    SOMAR(Integer::sum, "+"),
    SUBTRACAO((Integer v1, Integer v2) -> v1 - v2, "-"),
    MULTIPLICACAO((Integer v1, Integer v2) -> v1 * v2, "*"),
    DIVISAO((Integer v1, Integer v2) -> v1 / v2, "/");

    private final BiFunction<Integer, Integer, Integer> calcular;

    private final String simbolo;

    OperacaoEnum(BiFunction<Integer, Integer, Integer> calcular, String simbolo) {
        this.calcular = calcular;
        this.simbolo = simbolo;
    }

    public BiFunction<Integer, Integer, Integer> getCalcular() {
        return calcular;
    }

    public String getSimbolo() {
        return simbolo;
    }
}
