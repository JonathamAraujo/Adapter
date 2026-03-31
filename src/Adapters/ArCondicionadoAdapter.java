package Adapters;

import Apis.ArCondicionadoApi;
public class ArCondicionadoAdapter implements ControleUniversal{

    private final ArCondicionadoApi ar;
    public ArCondicionadoAdapter(ArCondicionadoApi ar){
        this.ar = ar;
    }

    @Override
    public void ligar(){ar.encender();}

    @Override
    public void desligar(){ar.apagar();}

    @Override
    public void aumentar(){ar.aumentarTemperatura();}

    @Override
    public void diminuir(){ar.disminuirTemperatura();}
}
