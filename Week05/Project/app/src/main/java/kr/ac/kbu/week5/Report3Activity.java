package kr.ac.kbu.week5;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Report3Activity extends AppCompatActivity {

    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report3);

        findViewById(R.id.btnSpinner).setOnClickListener(v -> showSpinnerDialog());
        findViewById(R.id.btnHorizontal).setOnClickListener(v -> showHorizontalDialog());
        findViewById(R.id.btnCustom).setOnClickListener(v -> showCustomDialog());
    }

    private void showSpinnerDialog() {
        ProgressDialog dialog = new ProgressDialog(this);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setIcon(android.R.drawable.ic_lock_lock);
        dialog.setTitle("프로그래스 다이얼로그\n(Spinner)");
        dialog.setMessage("현재 진행중입니다.");
        dialog.setCancelable(false);
        dialog.setButton(DialogInterface.BUTTON_NEGATIVE, "취소",
                (d, which) -> showToast("취소하였습니다"));
        dialog.show();
    }

    private void showHorizontalDialog() {
        ProgressDialog dialog = new ProgressDialog(this);
        dialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        dialog.setIcon(android.R.drawable.ic_lock_lock);
        dialog.setTitle("프로그래스 다이얼로그\n(Horizontal)");
        dialog.setMessage("잠시만 기다려 주세요.");
        dialog.setMax(100);
        dialog.setCancelable(false);

        Runnable progress = new Runnable() {
            @Override
            public void run() {
                if (!dialog.isShowing()) {
                    return;
                }
                dialog.incrementProgressBy(1);
                if (dialog.getProgress() < dialog.getMax()) {
                    handler.postDelayed(this, 100);
                } else {
                    dialog.setMessage("로딩이 완료되었습니다");
                    showToast("로딩이 완료되었습니다");
                }
            }
        };

        dialog.setButton(DialogInterface.BUTTON_NEGATIVE, "취소", (d, which) -> {
            handler.removeCallbacks(progress);
            showToast("취소하였습니다");
        });
        dialog.show();
        handler.postDelayed(progress, 100);
    }

    private void showCustomDialog() {
        View view = getLayoutInflater().inflate(R.layout.dialog_login, null);
        EditText edtId = view.findViewById(R.id.edtId);
        EditText edtPwd = view.findViewById(R.id.edtPwd);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("커스텀 다이얼로그")
                .setIcon(android.R.drawable.ic_btn_speak_now)
                .setView(view)
                .setNegativeButton("취소", null)
                .setPositiveButton("확인", (d, which) -> checkLogin(edtId, edtPwd))
                .create();

        view.findViewById(R.id.btnLogin).setOnClickListener(v -> {
            if (checkLogin(edtId, edtPwd)) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    private boolean checkLogin(EditText edtId, EditText edtPwd) {
        String id = edtId.getText().toString().trim();
        String pwd = edtPwd.getText().toString().trim();
        if (id.isEmpty() || pwd.isEmpty()) {
            showToast("정확하게 입력해주세요");
            return false;
        }
        showToast(id + " / " + pwd);
        return true;
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
