package com.example.touzpe.testing;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.MenuItemCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.activity.BaseActivity;
import com.example.touzpe.deskboard.MordenSideBarScreen;
import com.example.touzpe.fragment.DeskHomeFragment;
import com.example.touzpe.fragment.HomeFragment;
import com.example.touzpe.fragment.MyProfileFragment;
import com.example.touzpe.fragment.WalletFragment;
import com.example.touzpe.utils.Utitlity;
import com.google.android.material.navigation.NavigationView;

import me.ibrahimsn.lib.OnItemSelectedListener;
import me.ibrahimsn.lib.SmoothBottomBar;

public class Testing extends BaseActivity implements NavigationView.OnNavigationItemSelectedListener
        , View.OnClickListener {

    private SmoothBottomBar bottomBar;
    private RelativeLayout cvAboutss, cardViewSupport, layoutChat;
    private Menu menu;
    private TextView count_badge;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_testing);
        bindview();
    }




    @Override
    public void onClick(View view) {
        switch (view.getId()){

        }

    }
    private void bindview(){
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);

        navigationView.setNavigationItemSelectedListener(this);
        handleNavigationView(navigationView);
        setBottomBar();
    }
    private void handleNavigationView(NavigationView view) {
        View navigationView = view.getHeaderView(0);
        cvAboutss=navigationView.findViewById(R.id.aboutUsRl);
        cardViewSupport=navigationView.findViewById(R.id.termsConditionRl);
        layoutChat= navigationView.findViewById(R.id.productPurchaseRl);

        cvAboutss.setOnClickListener(this);
        cardViewSupport.setOnClickListener(this);
        layoutChat.setOnClickListener(this);

    }


    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        return false ;
    }
    public boolean onCreateOptionsMenu(Menu menu2) {
        getMenuInflater().inflate(R.menu.main, menu2);
        this.menu = menu2;
        final MenuItem menuItem = this.menu.findItem(R.id.action_Notification);
        MenuItemCompat.setActionView(menuItem, R.layout.custom_notification_count_layout);
        View actionView = MenuItemCompat.getActionView(menuItem);
        count_badge = (TextView) actionView.findViewById(R.id.count_badge);


        count_badge = (TextView) findViewById(R.id.count_badge);
//        count_badge.setVisibility(View.GONE);

        actionView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOptionsItemSelected(menuItem);
            }
        });

        return true;
    }


    public boolean onOptionsItemSelected(MenuItem item) {
//        Utitlity.getInstance().showSnackBar("uaijdfklajdflkjasldfk"+item.getItemId(),this);
        startActivity(new Intent(this, MordenSideBarScreen.class));
        switch (item.getItemId()) {
            case 2131231896 :
                startActivity(new Intent(this, MordenSideBarScreen.class));
                return true;


            default:
                return super.onOptionsItemSelected(item);
        }

    }
    private void setBottomBar(){
        bottomBar = findViewById(R.id.bottomBar);

        replace(new DeskHomeFragment());
        bottomBar.setOnItemSelectedListener(new OnItemSelectedListener() {
            @Override
            public void onItemSelect(int i) {
                switch (i) {
                    case 0:
                        replace(new DeskHomeFragment());
                        break;
                    case 1:
                        replace(new WalletFragment());
                        break;
                    case 2:
                        replace(new MyProfileFragment());
                        break;

                }
//                return true;

            }


        });
    }
    private void replace(Fragment fragment) {
        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.frame, fragment);
        fragmentTransaction.commit();

    }
}