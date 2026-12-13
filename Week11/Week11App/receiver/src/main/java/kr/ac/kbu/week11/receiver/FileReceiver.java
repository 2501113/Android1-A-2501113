package kr.ac.kbu.week11.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class FileReceiver extends BroadcastReceiver {

    public static final String ACTION = "kr.ac.kbu.week11.FILE_DOWNLOADED";
    public static final String PREF = "broadcast";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (ACTION.equals(intent.getAction())) {
            String file = intent.getStringExtra("file");
            context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
                    .edit().putString("file", file).apply();
            Toast.makeText(context, "정적 Receiver : FILE_DOWNLOADED\n" + file,
                    Toast.LENGTH_SHORT).show();
        }
    }
}
