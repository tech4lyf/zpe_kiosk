package com.example.touzpe.adapter;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;


import com.example.touzpe.fragment.BrosePlanFragment;

import java.util.ArrayList;
import java.util.List;

public class PagerBrosePlanAdapter extends FragmentStatePagerAdapter {
    List<BrosePlanFragment> brosePlanFragments;
    List<String> title = new ArrayList();

    public PagerBrosePlanAdapter(FragmentManager fm, List<BrosePlanFragment> brosePlanFragments2) {
        super(fm);
        this.brosePlanFragments = brosePlanFragments2;
    }

    public Fragment getItem(int position) {
        return (Fragment) this.brosePlanFragments.get(position);
    }

    @Nullable
    public CharSequence getPageTitle(int position) {
        return super.getPageTitle(position);
    }

    public int getCount() {
        return this.brosePlanFragments.size();
    }
}
