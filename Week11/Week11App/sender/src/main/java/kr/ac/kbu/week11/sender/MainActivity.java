package kr.ac.kbu.week11.sender;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    public static final String ACTION = "kr.ac.kbu.week11.FILE_DOWNLOADED";
    public static final String RECEIVER_PACKAGE = "kr.ac.kbu.week11.receiver";

    private final BroadcastReceiver dynamicReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (ACTION.equals(intent.getAction())) {
                String file = intent.getStringExtra("file");
                Toast.makeText(context, "동적 Receiver : FILE_DOWNLOADED\n" + file,
                        Toast.LENGTH_SHORT).show();
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnDynamic).setOnClickListener(v -> {
            Intent intent = new Intent(ACTION);
            intent.putExtra("file", "Kyungbok.png");
            sendBroadcast(intent);
        });

        findViewById(R.id.btnStatic).setOnClickListener(v -> {
            Intent intent = new Intent(ACTION);
            intent.setPackage(RECEIVER_PACKAGE);
            intent.putExtra("file", "경복대학교.png");
            sendBroadcast(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        IntentFilter filter = new IntentFilter(ACTION);
        ContextCompat.registerReceiver(this, dynamicReceiver, filter,
                ContextCompat.RECEIVER_EXPORTED);
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(dynamicReceiver);
    }
}
