package com.example.pt4_liu_yiyi;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    private Button buttonCreateAlarm;
    private Button buttonOpenIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buttonCreateAlarm = findViewById(R.id.button_create_alarm);
        buttonOpenIntent = findViewById(R.id.button_open_intent);

        buttonCreateAlarm.setOnClickListener(v -> {
            setAlarm();
        });

        buttonOpenIntent.setOnClickListener(v -> {
            openBrowserIntent();
        });
    }

    private void setAlarm() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.SECOND, 5);

        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
        Intent intent = new Intent(MainActivity.this, AlarmReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(MainActivity.this, 0, intent, 0);

        if (alarmManager != null) {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
            Toast.makeText(this, "Alarma establerta!", Toast.LENGTH_SHORT).show();
        }
    }

    // Intent per obrir un navegador web
    private void openBrowserIntent() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
        startActivity(intent);
    }



    }
