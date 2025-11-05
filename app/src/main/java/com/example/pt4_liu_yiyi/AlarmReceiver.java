package com.example.pt4_liu_yiyi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
public class AlarmReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        Toast.makeText(context, "¡Alarma disparada!", Toast.LENGTH_SHORT).show();

    }


}
