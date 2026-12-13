package kr.ac.kbu.week3;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class Report2Activity extends AppCompatActivity {

    private static final int MAX_AGE = 130;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report2);

        EditText edtYear = findViewById(R.id.edtYear);
        EditText edtAge = findViewById(R.id.edtAge);
        int thisYear = Calendar.getInstance().get(Calendar.YEAR);

        findViewById(R.id.btnAge).setOnClickListener(v -> {
            String str = edtYear.getText().toString();
            if (str.length() != 4) {
                showToast("출생 년도는 4자리로 입력하세요.");
                return;
            }
            int year = Integer.parseInt(str);
            if (year < 0 || year > thisYear) {
                showToast("출생 년도는 0에서 " + thisYear + "년까지 입력하세요.");
                return;
            }
            int age = thisYear - year;
            showToast("당신의 나이는 " + age + "세입니다.");
        });

        findViewById(R.id.btnYear).setOnClickListener(v -> {
            String str = edtAge.getText().toString();
            if (str.isEmpty()) {
                showToast("나이를 입력하세요.");

                return;
            }
            int age = Integer.parseInt(str);
            if (age < 1 || age > MAX_AGE) {
                showToast("나이는 1에서 " + MAX_AGE + "살까지 입력하세요.");
                return;
            }
            int year = thisYear - age;
            showToast("당신의 태어난 해는 " + year + "입니다.");
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
