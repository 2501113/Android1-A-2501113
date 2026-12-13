package kr.ac.kbu.week11.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private TextView txtReceive;

    private final BroadcastReceiver dynamicReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (FileReceiver.ACTION.equals(intent.getAction())) {
                String file = intent.getStringExtra("file");
                getSharedPreferences(FileReceiver.PREF, MODE_PRIVATE)
                        .edit().putString("file", file).apply();
                txtReceive.setText(file);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtReceive = findViewById(R.id.txtReceive);

        IntentFilter filter = new IntentFilter(FileReceiver.ACTION);
        ContextCompat.registerReceiver(this, dynamicReceiver, filter,
                ContextCompat.RECEIVER_EXPORTED);
    }

    @Override
    protected void onResume() {
        super.onResume();
        String file = getSharedPreferences(FileReceiver.PREF, MODE_PRIVATE)
                .getString("file", null);
        if (file != null) {
            txtReceive.setText(file);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(dynamicReceiver);
    }
}
