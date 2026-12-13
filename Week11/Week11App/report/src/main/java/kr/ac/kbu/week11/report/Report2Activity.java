package kr.ac.kbu.week11.report;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Report2Activity extends AppCompatActivity {

    private TextView txtInfo, txtPercent;
    private ProgressBar progressLevel;
    private int count = 0;

    private final BroadcastReceiver batteryReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (!Intent.ACTION_BATTERY_CHANGED.equals(intent.getAction())) return;

            count++;
            int plugged = intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0);
            int status = intent.getIntExtra(BatteryManager.EXTRA_STATUS,
                    BatteryManager.BATTERY_STATUS_UNKNOWN);
            int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, 0);
            int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, 100);
            int percent = level * 100 / scale;

            txtInfo.setText("수신 회수 : " + count
                    + "\n연결 : " + pluggedText(plugged)
                    + "\n상태 : " + statusText(status));
            progressLevel.setProgress(percent);
            txtPercent.setText(percent + " %");
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report2);

        txtInfo = findViewById(R.id.txtInfo);
        txtPercent = findViewById(R.id.txtPercent);
        progressLevel = findViewById(R.id.progressLevel);
    }

    @Override
    protected void onStart() {
        super.onStart();
        registerReceiver(batteryReceiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(batteryReceiver);
    }

    private String pluggedText(int plugged) {
        switch (plugged) {
            case BatteryManager.BATTERY_PLUGGED_AC:
                return "AC 어댑터";
            case BatteryManager.BATTERY_PLUGGED_USB:
                return "USB";
            case BatteryManager.BATTERY_PLUGGED_WIRELESS:
                return "무선 충전";
            default:
                return "Battery";
        }
    }

    private String statusText(int status) {
        switch (status) {
            case BatteryManager.BATTERY_STATUS_CHARGING:
                return "충전 중";
            case BatteryManager.BATTERY_STATUS_DISCHARGING:
                return "방전 중";
            case BatteryManager.BATTERY_STATUS_FULL:
                return "가득 충전";
            case BatteryManager.BATTERY_STATUS_NOT_CHARGING:
                return "충전 중 아님";
            default:
                return "알 수 없음";
        }
    }
}
