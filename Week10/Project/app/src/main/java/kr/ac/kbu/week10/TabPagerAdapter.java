package kr.ac.kbu.week10;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class TabPagerAdapter extends FragmentStateAdapter {

    public TabPagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return TabFragment.newInstance("첫번째 TAB", R.color.tab_home);
            case 1:
                return TabFragment.newInstance("두번째 TAB", R.color.tab_chat);
            case 2:
                return TabFragment.newInstance("세번째 TAB", R.color.tab_blue);
            default:
                return new SettingFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
