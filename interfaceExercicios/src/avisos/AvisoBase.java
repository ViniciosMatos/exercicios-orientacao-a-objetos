package avisos;

public class AvisoBase implements Aviso {
    @Override
    public void enviar(String mensagem, String destino) {
        System.out.println("Mensagem: " + mensagem);
        System.out.println("Para: " + destino);
    }

    @Override
    public String status() {
        return "OK";
    }
}