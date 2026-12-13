package kr.ac.kbu.week4;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Report1Activity extends AppCompatActivity {

    private int num1 = 1;
    private int num2 = 1;
    private boolean moved1 = false;
    private boolean moved2 = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report1);

        TextView txtNum1 = findViewById(R.id.txtNum1);
        TextView txtNum2 = findViewById(R.id.txtNum2);
        TextView txtResult = findViewById(R.id.txtResult);
        SeekBar seekNum1 = findViewById(R.id.seekNum1);
        SeekBar seekNum2 = findViewById(R.id.seekNum2);

        seekNum1.setOnSeekBarChangeListener(new SimpleSeekBarListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                num1 = progress + 1;
                moved1 = true;
                txtNum1.setText("자연수 입력(" + num1 + ")");
            }
        });
        seekNum2.setOnSeekBarChangeListener(new SimpleSeekBarListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                num2 = progress + 1;
                moved2 = true;
                txtNum2.setText("자연수 입력(" + num2 + ")");
            }

        });

        findViewById(R.id.btnCalc).setOnClickListener(v -> {
            if (!moved1 || !moved2) {
                Toast.makeText(this, "입력 바람", Toast.LENGTH_SHORT).show();
                return;
            }
            int gcd = gcd(num1, num2);
            int lcm = num1 * num2 / gcd;
            txtResult.setText(num1 + ", " + num2 + "의 GCD(최대공약수)는 " + gcd + "입니다\n"
                    + num1 + ", " + num2 + "의 LCM(최소공배수)는 " + lcm + " 입니다.");
        });
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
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
