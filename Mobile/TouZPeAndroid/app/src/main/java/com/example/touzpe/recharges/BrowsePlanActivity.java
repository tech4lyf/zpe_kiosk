package com.example.touzpe.recharges;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.PagerBrosePlanAdapter;
import com.example.touzpe.fragment.BrosePlanFragment;
import com.example.touzpe.utils.Constants;
import com.example.touzpe.utils.Utitlity;
import com.google.android.material.tabs.TabLayout;
import com.mayuronline.web_service.model.PlanDataItem;
import com.mayuronline.web_service.model.PlansResponse;

import java.util.ArrayList;
import java.util.List;

public class BrowsePlanActivity extends AppCompatActivity {
    private List<BrosePlanFragment> brosePlanFragments;
    String circleID = "20";
    String circleName = "";
    private Context context;
    /* access modifiers changed from: private */
    public boolean firstTime = false;
    private String operatorName;
    /* access modifiers changed from: private */
    public ProgressDialog progressDialog;
    private Spinner spin_Circle;
    private TabLayout tabLayout;
    /* access modifiers changed from: private */
    public TextView txtNoPlanAvailable;
    private ViewPager viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse_plan);
        try {
            bindView();
            handleBrosePlan((ArrayList) ((PlansResponse) getIntent().getSerializableExtra("data")).getPlanData());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void handleNoPlan() {
        try {
            this.txtNoPlanAvailable.setVisibility(View.VISIBLE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void handleBrosePlan(ArrayList<PlanDataItem> data) {
        try {



            this.tabLayout.removeAllTabs();
            this.brosePlanFragments = new ArrayList();
            ArrayList<String> tabType = new ArrayList<>();
            for (int i = 0; i < data.size(); i++) {
                if (i == 0) {
                    tabType.add((data.get(i)).getName());
                    this.brosePlanFragments.add(BrosePlanFragment.newInstance(data, (data.get(i)).getName()));
                    (data.get(i)).getName();
                } else {
                    int j = 0;
                    while (true) {
                        if (j >= tabType.size()) {
                            break;
                        } else if (!tabType.contains((data.get(i)).getName())) {
                            tabType.add((data.get(i)).getName());
                            this.brosePlanFragments.add(BrosePlanFragment.newInstance(data, (data.get(i)).getName()));
                            break;
                        } else {
                            j++;
                        }
                    }
                }
            }
            if (this.brosePlanFragments != null && this.brosePlanFragments.size() > 0) {
                this.viewPager.setAdapter(new PagerBrosePlanAdapter(getSupportFragmentManager(), this.brosePlanFragments));
                this.tabLayout.setupWithViewPager(this.viewPager);
                handleTabLlalyour(tabType);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        //for the set the view on the page
    }

    private void handleTabLlalyour(ArrayList<String> tabType) {
        int i = 0;
        while (i < this.tabLayout.getTabCount()) {
            try {
                this.tabLayout.getTabAt(i).setText((CharSequence) tabType.get(i));
                i++;
            } catch (Exception e) {
                return;
            }
        }
    }

    private void bindView() {
        int serviceType = 0;
        try {
            this.context = this;

            new Bundle();
            Bundle bundle = getIntent().getExtras();
            if (bundle != null) {
                bundle.containsKey(Constants.Frag_Type);
                if (bundle.containsKey("operatorName")) {
                    this.operatorName = bundle.getString("operatorName");
                }
                if (bundle.containsKey(Constants.Frag_Type)) {
                    serviceType = bundle.getInt(Constants.Frag_Type);
                }
            }
            this.spin_Circle = (Spinner) findViewById(R.id.sp_Circle);
            if (serviceType == 1 || serviceType == 2) {
                this.spin_Circle.setVisibility(View.VISIBLE);
            }

            this.tabLayout = (TabLayout) findViewById(R.id.tabLayout);
            this.txtNoPlanAvailable = (TextView) findViewById(R.id.txtNoPlanAvailabe);
            this.viewPager = (ViewPager) findViewById(R.id.pager);
            this.progressDialog = Utitlity.getInstance().getProgressDialog(this.context, "Please wait..");
//            this.spin_Circle.setAdapter(new AdapterCircleSpinner(this.context, R.layout.layout_spinner_dialog, AppController.circleList, this.spin_Circle));
//            if (this.circleID != null && !this.circleID.equalsIgnoreCase("")) {
//                for (int i = 0; i < AppController.circleList.size(); i++) {
//                    if (this.circleID.equalsIgnoreCase(((GetDashboardResponseBean.DataBean.CircleArrayBean) AppController.circleList.get(i)).getCircleID())) {
//                        this.spin_Circle.setSelection(i);
//                        this.circleName = ((GetDashboardResponseBean.DataBean.CircleArrayBean) AppController.circleList.get(i)).getCircleName();
//                    }
//                }
//            }
//            this.spin_Circle.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//                public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
//                    if (BrowsePlanActivity.this.firstTime) {
//                        BrowsePlanActivity.this.circleID = ((GetDashboardResponseBean.DataBean.CircleArrayBean) AppController.circleList.get(position)).getCircleID();
//                        BrowsePlanActivity.this.circleName = ((GetDashboardResponseBean.DataBean.CircleArrayBean) AppController.circleList.get(position)).getCircleName();
//                        if (BrowsePlanActivity.this.circleID.equalsIgnoreCase("16")) {
//                            BrowsePlanActivity.this.circleID = "20";
//                        }
//                        BrowsePlanActivity.this.setActivityTitle();
//                        return;
//                    }
//                    BrowsePlanActivity.this.firstTime = true;
//                }
//
//
//                public void onNothingSelected(AdapterView<?> adapterView) {
//                }
//            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void setActivityTitle() {
        try {
            String title = this.operatorName;
            if (!this.circleName.isEmpty() && !this.circleName.equalsIgnoreCase("")) {
                this.spin_Circle.setVisibility(View.VISIBLE);
                StringBuilder sb = new StringBuilder();
                sb.append(this.operatorName);
                sb.append(" - ");
                sb.append(this.circleName);
                title = sb.toString();
            }
            setTitle(title);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onTabSelected(TabLayout.Tab tab) {
        try {
            this.viewPager.setCurrentItem(tab.getPosition());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onTabUnselected(TabLayout.Tab tab) {
    }

    public void onTabReselected(TabLayout.Tab tab) {


    }


}