package kr.ac.kbu.week10;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SettingFragment extends Fragment {

    private final String[] names = {"홍길동", "이대한", "한민국", "이윤지"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_setting, container, false);

        ListView listName = view.findViewById(R.id.listName);
        listName.setAdapter(new ArrayAdapter<>(requireContext(), R.layout.item_name, names));
        listName.setOnItemClickListener((parent, v, position, id) ->
                Toast.makeText(getContext(), names[position], Toast.LENGTH_SHORT).show());
        return view;
    }
}
