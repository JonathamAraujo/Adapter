import Adapters.ControleUniversal;

public class MiRemote {

    private final ControleUniversal dispositivo;
    public MiRemote(ControleUniversal dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void Iniciar(){
        dispositivo.ligar();
        dispositivo.aumentar();
        System.out.println("[Mi Remote] Pronto! iniciando...");
    }

    public void Encerrando(){
        dispositivo.diminuir();
        dispositivo.desligar();
        System.out.println("[Mi Remote] Encerrando...");
    }
}
