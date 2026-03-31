import Adapters.ArCondicionadoAdapter;
import Adapters.ControleUniversal;
import Adapters.TvSamsungAdapter;
import Adapters.tvLgAdapter;
import Apis.ArCondicionadoApi;
import Apis.TvLgApi;
import Apis.TvSamsungApi;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ControleUniversal samsung= new TvSamsungAdapter(new TvSamsungApi());
        MiRemote app1= new MiRemote(samsung);
        app1.Iniciar();
        app1.Encerrando();

        System.out.println();

        ControleUniversal lg= new tvLgAdapter(new TvLgApi());
        MiRemote app2= new MiRemote(lg);
        app2.Iniciar();
        app2.Encerrando();

        System.out.println();

        ControleUniversal ar= new ArCondicionadoAdapter(new ArCondicionadoApi());
        MiRemote app3= new MiRemote(ar);
        app3.Iniciar();
        app3.Encerrando();
        }

    }
