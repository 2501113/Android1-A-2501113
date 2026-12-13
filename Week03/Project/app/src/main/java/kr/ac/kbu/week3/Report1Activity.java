package kr.ac.kbu.week3;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class Report1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report1);

        EditText edtId = findViewById(R.id.edtId);
        EditText edtPassword = findViewById(R.id.edtPassword);

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            if (id.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "데이터 입력 해주세요", Toast.LENGTH_SHORT).show();
                return;
            }

            Snackbar.make(findViewById(R.id.rootLayout),
                    "아이디 : " + id + " 비밀번호 : " + password,
                    Snackbar.LENGTH_LONG).show();
        });
    }
}
