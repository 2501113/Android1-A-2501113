package kr.ac.kbu.week4;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class Report3Activity extends AppCompatActivity {

    private static final int OFFSET = 100;

    private SeekBar seekCelsius;
    private SeekBar seekFahrenheit;
    private TextView txtCelsius;
    private TextView txtFahrenheit;
    private TextView txtResult;
    private RadioGroup radioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report3);

        seekCelsius = findViewById(R.id.seekCelsius);
        seekFahrenheit = findViewById(R.id.seekFahrenheit);
        txtCelsius = findViewById(R.id.txtCelsius);
        txtFahrenheit = findViewById(R.id.txtFahrenheit);
        txtResult = findViewById(R.id.txtResult);
        radioGroup = findViewById(R.id.radioGroup);

        seekCelsius.setOnSeekBarChangeListener(new SimpleSeekBarListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtCelsius.setText(String.format(Locale.KOREA, "섭씨(%.1f ℃)", (double) (progress - OFFSET)));
            }
        });
        seekFahrenheit.setOnSeekBarChangeListener(new SimpleSeekBarListener() {

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtFahrenheit.setText(String.format(Locale.KOREA, "화씨(%.1f ℉)", (double) (progress - OFFSET)));
            }
        });

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            seekCelsius.setEnabled(checkedId == R.id.rdoCtoF);
            seekFahrenheit.setEnabled(checkedId == R.id.rdoFtoC);
        });

        findViewById(R.id.btnConvert).setOnClickListener(v -> convert());
        findViewById(R.id.btnReset).setOnClickListener(v -> reset());

        reset();
    }

    private void convert() {
        int checkedId = radioGroup.getCheckedRadioButtonId();
        if (checkedId == R.id.rdoCtoF) {
            double celsius = seekCelsius.getProgress() - OFFSET;
            double fahrenheit = celsius * 1.8 + 32;
            txtResult.setText(String.format(Locale.KOREA,
                    "섭씨온도 : %.2f ℃, 화씨온도 : %.2f ℉", celsius, fahrenheit));
        } else if (checkedId == R.id.rdoFtoC) {
            double fahrenheit = seekFahrenheit.getProgress() - OFFSET;
            double celsius = (fahrenheit - 32) / 1.8;
            txtResult.setText(String.format(Locale.KOREA,
                    "화씨온도 : %.2f ℉, 섭씨온도 : %.2f ℃", fahrenheit, celsius));
        } else {
            Toast.makeText(this, "선택해주세요", Toast.LENGTH_SHORT).show();
        }
    }

    private void reset() {
        radioGroup.clearCheck();
        seekCelsius.setProgress(OFFSET);
        seekFahrenheit.setProgress(OFFSET);
        seekCelsius.setEnabled(false);
        seekFahrenheit.setEnabled(false);
        txtCelsius.setText("섭씨온도(0.0 ℃)");
        txtFahrenheit.setText("화씨온도(0.0 ℉)");

        txtResult.setText("");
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
