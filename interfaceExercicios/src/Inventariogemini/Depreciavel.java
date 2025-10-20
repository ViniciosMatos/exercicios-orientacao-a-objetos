package Inventariogemini;

public interface Depreciavel {
    void setValorOriginal(double valorOriginal);

    double calcularDepreciacaoAnual();
    default void imprimirDetalhes(){
        System.out.println("Detalhes: Implementação específica do Ativo.");
    };
}
