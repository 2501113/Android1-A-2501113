package kr.ac.kbu.week11.report;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Report3Activity extends AppCompatActivity {

    private final BroadcastReceiver systemReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null) return;

            switch (action) {
                case Intent.ACTION_POWER_CONNECTED:
                    show("전원 연결됨");
                    break;
                case Intent.ACTION_POWER_DISCONNECTED:
                    show("전원 분리됨");
                    break;
                case Intent.ACTION_HEADSET_PLUG:
                    if (isInitialStickyBroadcast()) return;
                    int state = intent.getIntExtra("state", -1);
                    if (state == 1) {
                        show("Headset 연결 되었습니다.");
                    } else if (state == 0) {
                        show("Headset 분리 되었습니다.");
                    }
                    break;
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report3);
    }

    @Override
    protected void onStart() {
        super.onStart();
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_POWER_CONNECTED);
        filter.addAction(Intent.ACTION_POWER_DISCONNECTED);
        filter.addAction(Intent.ACTION_HEADSET_PLUG);
        registerReceiver(systemReceiver, filter);
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(systemReceiver);
    }

    private void show(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
