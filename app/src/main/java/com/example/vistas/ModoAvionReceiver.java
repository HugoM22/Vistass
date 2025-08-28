package com.example.vistas;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class ModoAvionReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        boolean modoAvionOn = intent.getBooleanExtra("state", false);
        if(modoAvionOn){
            Toast.makeText(context, "Modo Avion activado", Toast.LENGTH_SHORT).show();
            realizarLLmada(context);
        }else{
            Toast.makeText(context, "Modo Avion desactivado", Toast.LENGTH_SHORT).show();
        }
    }

    private void realizarLLmada(Context context) {
        try{
            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:2664553747"));


            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        }catch (Exception ex){
            Toast.makeText(context, "Error al llamar", Toast.LENGTH_SHORT).show();
        }
    }
}
