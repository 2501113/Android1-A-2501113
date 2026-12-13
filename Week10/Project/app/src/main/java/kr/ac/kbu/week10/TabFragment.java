package kr.ac.kbu.week10;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TabFragment extends Fragment {

    private static final String ARG_TEXT = "text";
    private static final String ARG_COLOR = "color";

    public static TabFragment newInstance(String text, int colorRes) {
        TabFragment fragment = new TabFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TEXT, text);
        args.putInt(ARG_COLOR, colorRes);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tab, container, false);
        Bundle args = requireArguments();
        String text = args.getString(ARG_TEXT);

        view.setBackgroundResource(args.getInt(ARG_COLOR));
        Button btnTab = view.findViewById(R.id.btnTab);
        btnTab.setText(text);
        btnTab.setOnClickListener(v ->
                Toast.makeText(getContext(), text, Toast.LENGTH_SHORT).show());
        return view;
    }
}
