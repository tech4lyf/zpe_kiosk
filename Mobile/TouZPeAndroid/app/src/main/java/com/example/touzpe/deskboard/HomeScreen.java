package com.example.touzpe.deskboard;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.activity.BaseActivity;
import com.example.touzpe.fragment.WalletFragment;
import com.google.android.material.navigation.NavigationView;

import me.ibrahimsn.lib.OnItemSelectedListener;
import me.ibrahimsn.lib.SmoothBottomBar;

public class HomeScreen extends BaseActivity {

        @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_home_screen);

            CardView mainCardView = findViewById(R.id.mainCardView);
            CardView shadowOverlay = findViewById(R.id.shadowOverlay);

            // Set background colors for shadow effect
            mainCardView.setCardBackgroundColor(getResources().getColor(android.R.color.white));
            shadowOverlay.setCardBackgroundColor(getResources().getColor(android.R.color.darker_gray));

        }

}