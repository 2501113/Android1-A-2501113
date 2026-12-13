package kr.ac.kbu.week10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class PageAdapter extends RecyclerView.Adapter<PageAdapter.PageHolder> {

    private final int[] colors = {
            android.R.color.holo_purple,
            android.R.color.holo_red_light,
            android.R.color.holo_green_dark,
            android.R.color.holo_orange_dark,
            android.R.color.holo_blue_light,
            android.R.color.holo_blue_bright
    };

    static class PageHolder extends RecyclerView.ViewHolder {
        final TextView txtPage;

        PageHolder(View itemView) {
            super(itemView);
            txtPage = itemView.findViewById(R.id.txtPage);
        }
    }

    @NonNull
    @Override
    public PageHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_page, parent, false);
        return new PageHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PageHolder holder, int position) {
        holder.txtPage.setText((position + 1) + " Page");
        holder.txtPage.setBackgroundResource(colors[position]);
    }

    @Override
    public int getItemCount() {
        return colors.length;
    }
}
