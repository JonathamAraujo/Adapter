package Adapters;

import Apis.TvLgApi;
import Apis.TvSamsungApi;

public class TvSamsungAdapter implements ControleUniversal{

    private final TvSamsungApi tv;

    public TvSamsungAdapter(TvSamsungApi tv) {
        this.tv=tv;}

    @Override
    public void ligar() {tv.powerOn();}

    @Override
    public void desligar(){tv.powerOff();}

    @Override
    public void aumentar(){tv.volumeUp();}

    @Override
    public void diminuir(){tv.volumeDown();}
}
