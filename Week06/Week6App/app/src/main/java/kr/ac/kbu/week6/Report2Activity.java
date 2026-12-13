package kr.ac.kbu.week6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class Report2Activity extends AppCompatActivity {

    private final String[] countries =
            {"신라", "고구려", "백제", "발해", "옥저", "동예", "부여", "대한민국"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report2);

        RecyclerView recycler = findViewById(R.id.recyclerCountry);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.addItemDecoration(
                new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        recycler.setAdapter(new CountryAdapter(countries, name ->
                Toast.makeText(this, name + "에 대하여 알아보자", Toast.LENGTH_SHORT).show()));
    }

    interface OnCountryClickListener {
        void onClick(String name);
    }

    static class CountryAdapter extends RecyclerView.Adapter<CountryAdapter.ViewHolder> {
        private final String[] data;
        private final OnCountryClickListener listener;

        CountryAdapter(String[] data, OnCountryClickListener listener) {
            this.data = data;
            this.listener = listener;
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            final TextView txtCountry;

            ViewHolder(View itemView) {
                super(itemView);
                txtCountry = itemView.findViewById(R.id.txtCountry);
            }
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_country, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            String name = data[position];
            holder.txtCountry.setText(name);
            holder.itemView.setOnClickListener(v -> listener.onClick(name));
        }

        @Override
        public int getItemCount() {
            return data.length;
        }
    }
}
