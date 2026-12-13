package kr.ac.kbu.week3;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class Report3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report3);

        CheckBox[] checkBoxes = {
                findViewById(R.id.chkReading),
                findViewById(R.id.chkTravel),
                findViewById(R.id.chkGame)
        };
        TextView txtResult = findViewById(R.id.txtResult);

        findViewById(R.id.btnSelect).setOnClickListener(v -> {
            List<String> hobbies = new ArrayList<>();
            for (CheckBox checkBox : checkBoxes) {
                if (checkBox.isChecked()) {
                    hobbies.add(checkBox.getText().toString());
                }
            }

            if (hobbies.isEmpty()) {
                txtResult.setText("");
                Toast.makeText(this, "취미를 선택해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }
            txtResult.setText("선택한 취미 : " + String.join(", ", hobbies));
        });
    }

}
