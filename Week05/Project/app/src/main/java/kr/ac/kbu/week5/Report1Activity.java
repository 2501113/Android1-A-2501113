package kr.ac.kbu.week5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class Report1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report1);

        EditText edtGrade = findViewById(R.id.edtGrade);

        ActivityResultLauncher<Intent> launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(), result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        edtGrade.setText(result.getData().getStringExtra(GradeActivity.EXTRA_GRADE));
                    }
                });

        edtGrade.setOnClickListener(v ->
                launcher.launch(new Intent(this, GradeActivity.class)));
    }
}
