package kr.ac.kbu.week5;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class Report2Activity extends AppCompatActivity {

    private final String[] hobbies = {"독서", "등산", "수영", "수집", "영화"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report2);

        findViewById(R.id.btnAlert).setOnClickListener(v -> showAlertDialog());
        findViewById(R.id.btnInput).setOnClickListener(v -> showInputDialog());
        findViewById(R.id.btnList).setOnClickListener(v -> showListDialog());
    }

    private void showAlertDialog() {
        new AlertDialog.Builder(this)
                .setTitle("알림")
                .setIcon(android.R.drawable.ic_dialog_info)
                .setMessage("이번주 레포트는 Dialog 입니다")
                .setPositiveButton("확인", (dialog, which) -> showToast("확인했습니다"))
                .show();
    }

    private void showInputDialog() {
        EditText edtName = new EditText(this);
        new AlertDialog.Builder(this)
                .setTitle("이름 입력")
                .setView(edtName)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("OK", (dialog, which) -> {
                    String name = edtName.getText().toString().trim();
                    showToast(name.isEmpty() ? "입력해주세요" : name);
                })
                .show();
    }

    private void showListDialog() {
        boolean[] checked = new boolean[hobbies.length];
        new AlertDialog.Builder(this)
                .setTitle("당신의 취미는?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setMultiChoiceItems(hobbies, checked, (dialog, which, isChecked) -> checked[which] = isChecked)
                .setPositiveButton("닫기", (dialog, which) -> {
                    List<String> selected = new ArrayList<>();
                    for (int i = 0; i < hobbies.length; i++) {
                        if (checked[i]) {
                            selected.add(hobbies[i]);
                        }
                    }
                    if (selected.isEmpty()) {
                        showToast("취미를 선택해주세요");
                    } else {
                        showToast("취미 : " + String.join(", ", selected));
                    }
                })
                .show();
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
