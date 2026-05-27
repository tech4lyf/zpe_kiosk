package com.example.touzpe.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.adapter.AdapterBrowsePlanList;
import com.example.touzpe.utils.BrowsePlanSelectListner;
import com.mayuronline.web_service.model.PlanDataItem;
import com.mayuronline.web_service.model.ProductListItem;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link BrosePlanFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class BrosePlanFragment extends Fragment {

    private AdapterBrowsePlanList adapterBrowsePlanList;
    ArrayList<PlanDataItem> dataBeanss = new ArrayList<>();
    ArrayList<ProductListItem> dataBeanssList = new ArrayList<>();
    LinearLayoutManager mLayoutManager;
    private String rechargeType = "";
    RecyclerView recyclerTransactionHistyr;


    public static BrosePlanFragment newInstance(ArrayList<PlanDataItem> dataBeans, String recharge_type) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("Plan", dataBeans);
        bundle.putString("RechargeType", recharge_type);
        BrosePlanFragment brosePlanFragment = new BrosePlanFragment();
        brosePlanFragment.setArguments(bundle);
        return brosePlanFragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_brose_plan, container, false);
        bindView(v);
        return  v;
    }
    private void bindView(View v) {
        try {
            Log.d("messagees","Tab changed");
            this.recyclerTransactionHistyr = (RecyclerView) v.findViewById(R.id.recyclerBrosePlan);
            this.rechargeType = getArguments().getString("RechargeType");
            ((TextView) v.findViewById(R.id.txtDeclimer)).setText(Html.fromHtml("<b>Disclaimer:</b> Tariff shown here are indicative, check exact details with your operator before proceeding. We will not be liable in case you do not get the benefits mentioned."));
            Bundle bundle = getArguments();
            if (bundle != null) {

                dataBeanss.clear();
                this.dataBeanss = (ArrayList) bundle.getSerializable("Plan");
                this.rechargeType = bundle.getString("RechargeType");
                Iterator it = this.dataBeanss.iterator();
                while (it.hasNext()) {
                    PlanDataItem dataBean = (PlanDataItem) it.next();
                    if (dataBean.getName().equalsIgnoreCase(this.rechargeType)) {
                        this.dataBeanssList.addAll(dataBean.getProductList());
                    }
                }
                if (this.dataBeanssList != null && this.dataBeanssList.size() > 0) {
                    setAdapter();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setAdapter() {
        try {
            this.mLayoutManager = new LinearLayoutManager(getActivity());
            this.adapterBrowsePlanList = new AdapterBrowsePlanList(getActivity(), this.dataBeanssList, new BrowsePlanSelectListner() {
                public void onClick(String plan) {
                    Intent intent = new Intent();
                    intent.putExtra("rechAmt", plan);
                    BrosePlanFragment.this.getActivity().setResult(-1, intent);
                    BrosePlanFragment.this.getActivity().finish();
                }
            });
            this.recyclerTransactionHistyr.setLayoutManager(this.mLayoutManager);
            this.recyclerTransactionHistyr.setHasFixedSize(true);
            this.recyclerTransactionHistyr.setAdapter(this.adapterBrowsePlanList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}