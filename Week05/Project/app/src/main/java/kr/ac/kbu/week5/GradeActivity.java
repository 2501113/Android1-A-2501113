package kr.ac.kbu.week5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class GradeActivity extends AppCompatActivity {

    public static final String EXTRA_GRADE = "grade";

    private final String[] grades = {"1학년", "2학년", "3학년", "4학년"};
    private int selected = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        new AlertDialog.Builder(this)
                .setTitle("몇학년 입니까?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setSingleChoiceItems(grades, selected, (dialog, which) -> selected = which)
                .setPositiveButton("닫기", (dialog, which) -> {
                    if (selected < 0) {
                        Toast.makeText(this, "학년을 선택해주세요", Toast.LENGTH_SHORT).show();
                        setResult(RESULT_CANCELED);
                    } else {
                        Intent data = new Intent();
                        data.putExtra(EXTRA_GRADE, grades[selected]);
                        setResult(RESULT_OK, data);
                    }
                    finish();
                })
                .setCancelable(false)
                .show();
    }
}
