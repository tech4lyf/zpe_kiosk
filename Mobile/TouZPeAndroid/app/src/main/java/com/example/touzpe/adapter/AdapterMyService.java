package com.example.touzpe.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.smartpay.web_service.model.services_list;

import java.util.List;

public class AdapterMyService extends RecyclerView.Adapter<AdapterMyService.ViewHolder> {
    private Context context;
    /* access modifiers changed from: private */
    public List<services_list> mData;
    private LayoutInflater mInflater;

    /* access modifiers changed from: private */
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle;
        TextView txtstatus;

        ViewHolder(View itemView) {
            super(itemView);
            this.txtTitle = (TextView) itemView.findViewById(R.id.txtTitle);
            this.txtstatus = (TextView) itemView.findViewById(R.id.txtstatus);

        }
    }

    public AdapterMyService(Context context2, List<services_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.myservice, parent, false));
    }

    public void onBindViewHolder(ViewHolder holder, final int position) {
        services_list resultItem = ((services_list) this.mData.get(position));


        holder.txtTitle.setText(resultItem.getName());
        holder.txtstatus.setText(resultItem.getStatus());
        if (resultItem.getStatus().compareToIgnoreCase("Yes") == 0) {
            holder.txtstatus.setTextColor(ContextCompat.getColor(context, R.color.colorGreen));
        } else {
            holder.txtstatus.setTextColor(ContextCompat.getColor(context, R.color.colorRed));
        }
//        holder.txtTitle.setText(resultItem.getName());
//
//        // holder.txtDate.setText("" );
//
//        holder.txtProvider.setText("Active: " + resultItem.getStatus());
//        holder.txtTransactionID.setText("Company Status: " + resultItem.getStatus_company());

    }

    public int getItemCount() {
        return mData.size();
    }
}
