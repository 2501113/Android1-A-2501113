package kr.ac.kbu.week6;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class Report1Activity extends AppCompatActivity {

    private final ArrayList<String> fruits = new ArrayList<>(
            Arrays.asList("사과", "배", "귤", "바나나", "복숭아", "수박"));
    private ArrayAdapter<String> adapter;
    private ListView listFruit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report1);

        listFruit = findViewById(R.id.listFruit);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_multiple_choice, fruits);
        listFruit.setAdapter(adapter);
        listFruit.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

        findViewById(R.id.btnInput).setOnClickListener(v -> showInputDialog());
        findViewById(R.id.btnResult).setOnClickListener(v -> showResultDialog());
    }

    // [데이터 입력] : Dialog에서 과일 이름을 입력받아 목록에 추가
    private void showInputDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_fruit, null);
        EditText edtFruit = dialogView.findViewById(R.id.edtFruit);

        new AlertDialog.Builder(this)
                .setTitle("과일 입력")
                .setView(dialogView)
                .setPositiveButton("확인", (dialog, which) -> {
                    String name = edtFruit.getText().toString().trim();
                    if (name.isEmpty()) {
                        Toast.makeText(this, "과일 이름을 입력해주세요", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    fruits.add(name);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "입력하였습니다", Toast.LENGTH_SHORT).show();
                })
                .show();
    }

    // [결과보기] : 선택한 과일 목록을 Dialog로 보여주고 삭제할 수 있음
    private void showResultDialog() {
        SparseBooleanArray checked = listFruit.getCheckedItemPositions();
        ArrayList<Integer> positions = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        for (int i = 0; i < fruits.size(); i++) {
            if (checked.get(i)) {
                positions.add(i);
                names.add(fruits.get(i));
            }
        }

        if (names.isEmpty()) {
            Toast.makeText(this, "선택한 과일이 없습니다", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("선택한 과일 목록")
                .setItems(names.toArray(new String[0]), null)
                .setNegativeButton("삭제", (dialog, which) -> {
                    // 뒤에서부터 삭제해야 index가 밀리지 않음
                    for (int i = positions.size() - 1; i >= 0; i--) {
                        fruits.remove((int) positions.get(i));
                    }
                    listFruit.clearChoices();
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, positions.size() + "개 삭제하였습니다",
                            Toast.LENGTH_SHORT).show();
                })
                .setPositiveButton("확인", null)
                .show();
    }
}
