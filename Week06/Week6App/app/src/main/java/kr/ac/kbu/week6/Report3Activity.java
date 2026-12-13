package kr.ac.kbu.week6;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class Report3Activity extends AppCompatActivity {

    private final String[] fruits =
            {"과일을 고르세요", "사과", "딸기", "수박", "바나나", "감", "복숭아", "자두"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report3);

        Spinner spinner = findViewById(R.id.spinnerFruit);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_item, fruits) {
            @Override
            public View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
                TextView tv = (TextView) super.getDropDownView(position, convertView, parent);
                // 첫 번째 안내 항목은 빨간색으로 표시
                tv.setTextColor(position == 0 ? Color.RED : Color.BLACK);
                return tv;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) return; // 안내 문구는 무시
                String fruit = fruits[position];
                Toast.makeText(Report3Activity.this, fruit + topic(fruit) + " 맛있다",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    // 받침이 있으면 "은", 없으면 "는"
    private String topic(String word) {
        char last = word.charAt(word.length() - 1);
        if (last < 0xAC00 || last > 0xD7A3) return "는";
        return ((last - 0xAC00) % 28 != 0) ? "은" : "는";
    }
}
