package avisos;
public class EmailAviso extends AvisoBase {
    @Override
    public void enviar(String mensagem, String destino) {
        super.enviar(mensagem, destino);
        System.out.println("Enviado via email");
    }
}
