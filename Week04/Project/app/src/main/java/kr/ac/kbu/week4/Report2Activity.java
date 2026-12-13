package kr.ac.kbu.week4;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class Report2Activity extends AppCompatActivity {

    private static final double MIN_WEIGHT = 35.0;
    private static final double MIN_HEIGHT = 90.0;
    private static final double STEP = 0.5;

    private double weight = MIN_WEIGHT;
    private double height = MIN_HEIGHT;
    private TextView txtBmi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report2);

        TextView txtWeight = findViewById(R.id.txtWeight);
        TextView txtHeight = findViewById(R.id.txtHeight);
        txtBmi = findViewById(R.id.txtBmi);
        SeekBar seekWeight = findViewById(R.id.seekWeight);
        SeekBar seekHeight = findViewById(R.id.seekHeight);

        seekWeight.setOnSeekBarChangeListener(new SimpleSeekBarListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                weight = MIN_WEIGHT + progress * STEP;
                txtWeight.setText(String.format(Locale.KOREA, "%.1f Kg", weight));
                showBmi();
            }
        });

        seekHeight.setOnSeekBarChangeListener(new SimpleSeekBarListener() {
            @Override

            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                height = MIN_HEIGHT + progress * STEP;
                txtHeight.setText(String.format(Locale.KOREA, "%.1f Cm", height));
                showBmi();
            }
        });
    }

    private void showBmi() {
        double meter = height / 100.0;
        double bmi = weight / (meter * meter);

        String result;
        if (bmi < 18.5) {
            result = "저체중";
        } else if (bmi < 23) {
            result = "정상 체중";
        } else if (bmi < 25) {
            result = "과체중";
        } else {
            result = "비만";
        }
        txtBmi.setText(String.format(Locale.KOREA, "BMI : %.2f\n당신은 %s 입니다!", bmi, result));
    }

    private abstract static class SimpleSeekBarListener implements SeekBar.OnSeekBarChangeListener {
        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
