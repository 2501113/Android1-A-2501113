package kr.ac.kbu.week10;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private LinearLayout first, second;
    private ViewPager2 viewPager2;
    private Button btnToggle;

    private final String[] tabTitles = {"HOME", "CHATTING", "NEWS", "SETTING"};
    private final int[] tabIcons = {
            R.drawable.ic_home, R.drawable.ic_chat, R.drawable.ic_news, R.drawable.ic_setting};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        first = findViewById(R.id.first);
        second = findViewById(R.id.second);

        viewPager2 = findViewById(R.id.viewPager2);
        viewPager2.setAdapter(new PageAdapter());

        btnToggle = findViewById(R.id.btnToggle);
        btnToggle.setOnClickListener(v -> {
            if (viewPager2.getOrientation() == ViewPager2.ORIENTATION_HORIZONTAL) {
                viewPager2.setOrientation(ViewPager2.ORIENTATION_VERTICAL);
                btnToggle.setText("세로로 슬라이드");
            } else {
                viewPager2.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);
                btnToggle.setText("가로로 슬라이드");
            }
        });

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager2 viewPager = findViewById(R.id.viewPager);
        viewPager.setAdapter(new TabPagerAdapter(this));

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(tabTitles[position]);
            tab.setIcon(tabIcons[position]);
        }).attach();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menuNewSlide) {
            boolean checked = !item.isChecked();
            item.setChecked(checked);
            first.setVisibility(checked ? View.INVISIBLE : View.VISIBLE);
            second.setVisibility(checked ? View.VISIBLE : View.INVISIBLE);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
