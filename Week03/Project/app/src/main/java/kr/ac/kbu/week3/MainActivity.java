package kr.ac.kbu.week3;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnReport1).setOnClickListener(v ->
                startActivity(new Intent(this, Report1Activity.class)));
        findViewById(R.id.btnReport2).setOnClickListener(v ->
                startActivity(new Intent(this, Report2Activity.class)));
        findViewById(R.id.btnReport3).setOnClickListener(v ->
                startActivity(new Intent(this, Report3Activity.class)));
    }
}
