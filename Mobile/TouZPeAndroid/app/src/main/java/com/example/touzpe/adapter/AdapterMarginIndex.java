package com.example.touzpe.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.smartpay.web_service.model.margin_list;

import java.util.List;

public class AdapterMarginIndex extends RecyclerView.Adapter<AdapterMarginIndex.ViewHolder> {
    private Context context;
    /* access modifiers changed from: private */
    public List<margin_list> mData;

    private List<margin_list> mDataFiltered;
    private LayoutInflater mInflater;





    /* access modifiers changed from: private */
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtDate;
        TextView txtTransactionID;
        TextView txtTitle;
        TextView txtStatus;
        TextView txtCharges;
        TextView txtProvider;

        ViewHolder(View itemView) {
            super(itemView);
            this.txtTransactionID = (TextView) itemView.findViewById(R.id.txtTransactionID);
            this.txtDate = (TextView) itemView.findViewById(R.id.txtDate);
            this.txtTitle = (TextView) itemView.findViewById(R.id.txtTitle);
            this.txtStatus = (TextView) itemView.findViewById(R.id.txtStatus);
            this.txtCharges = (TextView) itemView.findViewById(R.id.txtCharges);
            this.txtProvider = (TextView) itemView.findViewById(R.id.txtProvider);
        }
    }

    public AdapterMarginIndex(Context context2, List<margin_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.newrowmarginindex, parent, false));
    }

    public void onBindViewHolder(ViewHolder holder, final int position) {
        margin_list resultItem = ((margin_list) this.mData.get(position));

        holder.txtTitle.setText(resultItem.getCategory());
        holder.txtProvider.setText(resultItem.getServiceProvider());
        holder.txtProvider.setVisibility(View.GONE);
        StringBuilder sb1 = new StringBuilder();
        sb1.append("");
        sb1.append(resultItem.getCommission());
        holder.txtTransactionID.setText("Commissions: " + sb1.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(resultItem.getCharges());
        holder.txtCharges.setText("Charges: " + sb2.toString());
        holder.txtDate.setText("" + resultItem.getServiceProvider());
        holder.txtDate.setVisibility(View.VISIBLE);



        if (resultItem.isActive().compareToIgnoreCase("Yes") == 0) {
            holder.txtStatus.setTextColor(ContextCompat.getColor(context, R.color.colorGreen));
        } else {
            holder.txtStatus.setTextColor(ContextCompat.getColor(context, R.color.colorRed));
        }

        holder.txtStatus.setText("Active: " + resultItem.isActive());

//

    }



    public int getItemCount() {
        return mData.size();
    }

}
