package com.example.touzpe.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.utils.BrowsePlanSelectListner;
import com.mayuronline.web_service.model.ProductListItem;

import java.util.List;

public class AdapterBrowsePlanList extends RecyclerView.Adapter<AdapterBrowsePlanList.ViewHolder> {
    /* access modifiers changed from: private */
    public BrowsePlanSelectListner browsePlanSelectListner;
    private Context context;

    /* access modifiers changed from: private */

    public List<ProductListItem> mData;
    private LayoutInflater mInflater;


    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtAmt;
        TextView txtData;
        TextView txtPlanDetail;
        TextView txtTalkTime;
        TextView txtValidity;

        ViewHolder(View itemView) {
            super(itemView);
            this.txtAmt = (TextView) itemView.findViewById(R.id.txtAmt);
            this.txtTalkTime = (TextView) itemView.findViewById(R.id.txtTalkTime);
            this.txtValidity = (TextView) itemView.findViewById(R.id.txtValidity);
            this.txtData = (TextView) itemView.findViewById(R.id.txtData);
            this.txtPlanDetail = (TextView) itemView.findViewById(R.id.txtPlanDetail);
        }
    }

    public AdapterBrowsePlanList(Context context2, List<ProductListItem> data, BrowsePlanSelectListner browsePlanSelectListner2) {
        this.mInflater = LayoutInflater.from(context2);
        this.mData = data;
        this.context = context2;
        this.browsePlanSelectListner = browsePlanSelectListner2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.layout_brose_plan, parent, false));
    }

    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        TextView textView = holder.txtAmt;
        StringBuilder sb = new StringBuilder();
        sb.append(this.context.getResources().getString(R.string.rs));
        sb.append("");
        sb.append(((ProductListItem) this.mData.get(position)).getTalktime());
        textView.setText(sb.toString());
        TextView textView2 = holder.txtData;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(((ProductListItem) this.mData.get(position)).getTalktime());
        textView2.setText(sb2.toString());
        TextView textView3 = holder.txtValidity;
        if (TextUtils.isEmpty(((ProductListItem) this.mData.get(position)).getValidity())) {
            textView3.setText("NA");
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("");
            sb3.append(((ProductListItem) this.mData.get(position)).getValidity());
            textView3.setText(sb3.toString());
        }

        TextView textView4 = holder.txtPlanDetail;
        if (TextUtils.isEmpty(((ProductListItem) this.mData.get(position)).getDescription())) {
            textView4.setText("NA");
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("");
            sb3.append(((ProductListItem) this.mData.get(position)).getDescription());
            textView4.setText(sb3.toString());
        }

        TextView textView5 = holder.txtTalkTime;
        if (TextUtils.isEmpty(((ProductListItem) this.mData.get(position)).getDescription())) {
            textView5.setText("NA");
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.context.getResources().getString(R.string.rs));
            sb3.append("");
            sb3.append(((ProductListItem) this.mData.get(position)).getTalktime());
            textView5.setText(sb3.toString());
        }

        holder.txtAmt.setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                BrowsePlanSelectListner access$100 = AdapterBrowsePlanList.this.browsePlanSelectListner;
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(((ProductListItem) AdapterBrowsePlanList.this.mData.get(position)).getTalktime());
                access$100.onClick(sb.toString());
            }
        });
    }

    public int getItemCount() {
        return this.mData.size();
    }

}
