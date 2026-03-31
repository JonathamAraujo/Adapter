package Adapters;

import Apis.TvLgApi;

public class tvLgAdapter implements ControleUniversal{

    private final TvLgApi tv;
    public tvLgAdapter(TvLgApi tv) {
        this.tv = tv;
    }

    @Override
    public void ligar() {tv.ligarTv();}

    @Override
    public void desligar(){tv.desligarTv();}

    @Override
    public void aumentar() {tv.aumentarVolume();}

    @Override
    public void diminuir(){tv.diminuirVolume();}
}

