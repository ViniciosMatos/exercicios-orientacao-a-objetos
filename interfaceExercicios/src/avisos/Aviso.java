package avisos;

public interface Aviso {
    void enviar(String mensagem, String destino);

    String status();
}
