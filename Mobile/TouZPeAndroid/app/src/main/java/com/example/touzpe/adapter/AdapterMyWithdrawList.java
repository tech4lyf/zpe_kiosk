package com.example.touzpe.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.wallet.MyWithdrawListDetails;
import com.example.touzpe.wallet.NewWalletDetails;
import com.example.touzpe.web_service.model.TransactionReportResponse;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AdapterMyWithdrawList extends RecyclerView.Adapter<AdapterMyWithdrawList.ViewHolder> {
    private Context context;
    /* access modifiers changed from: private */
    public List<TransactionReportResponse.ResultItem> mData;
    private LayoutInflater mInflater;
    Onclick listner;

    public interface Onclick {
        void detailPAge(int position);
    }

    public void setListner(Onclick listner) {
        this.listner = listner;
    }

    /* access modifiers changed from: private */
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView service_provider;
        TextView service_account;
        TextView trans_amount;
        TextView trans_id;
        TextView txtTransactionID;
        TextView trans_date;
        TextView trans_status;
        ImageView ivDoc;

        ViewHolder(View itemView) {
            super(itemView);
            this.service_provider = (TextView) itemView.findViewById(R.id.tvServiceProvider);
            this.service_account = (TextView) itemView.findViewById(R.id.service_account);
            this.txtTransactionID = (TextView) itemView.findViewById(R.id.txtTransactionID);
            this.trans_amount = (TextView) itemView.findViewById(R.id.trans_amount);
            this.trans_id = (TextView) itemView.findViewById(R.id.trans_id);
            this.trans_date = (TextView) itemView.findViewById(R.id.trans_date);
            this.trans_status = (TextView) itemView.findViewById(R.id.trans_status);
            this.ivDoc = (ImageView) itemView.findViewById(R.id.ivdoc);

        }
    }

    public AdapterMyWithdrawList(Context context2, List<TransactionReportResponse.ResultItem> data) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.row_oldrecharge, parent, false));
    }

    @SuppressLint("SetTextI18n")
    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        TransactionReportResponse.ResultItem resultItem = ((TransactionReportResponse.ResultItem) this.mData.get(position));
//

        holder.service_provider.setText(""+resultItem.getTrans_type());
        holder.service_account.setText(""+resultItem.getTrans_type());
//        holder.service_account.setVisibility(View.GONE);

        holder.trans_amount.setText(context.getResources().getString(R.string.rs) + resultItem.getTransactionAmount());
        holder.trans_date.setText(""+resultItem.getTrans_date());
        holder.trans_id.setText(resultItem.getTransactionID());
        holder.ivDoc.setVisibility(View.GONE);
        if (resultItem.getStatus().compareToIgnoreCase("SUCCESS") == 0) {
//
            holder.trans_status.setBackgroundResource(R.drawable.green_color_round_background);

        } else if (resultItem.getStatus().compareToIgnoreCase("PENDING") == 0) {
            holder.trans_status.setBackgroundResource(R.drawable.yellowroundbackground);
        } else {
            holder.trans_status.setBackgroundResource(R.drawable.red_color_round_background);
        }

        holder.trans_status.setText(resultItem.getStatus());


//        holder.trans_status.setText(resultItem.getStatus());
        holder.txtTransactionID.setText(resultItem.getTrans_type());
        holder.txtTransactionID.setVisibility(View.GONE);


        Picasso
                .get()
                .load(resultItem.getTrans_logo())
                .fit().into(holder.ivDoc);


        Picasso
                .get()
                .load(resultItem.getTrans_logo())
                .fit().into(holder.ivDoc);


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //listner.detailPAge(holder.getAdapterPosition());


                listner.detailPAge(holder.getAdapterPosition());
//
//

            }
        });


//
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                context.startActivity(new Intent(context, NewWalletDetails.class).putExtra("transId", resultItem.getTransactionID()).putExtra("type", "trans"));
//
               // context.startActivity(new Intent(context, AddFundListDetails.class).putExtra("transId", resultItem.getTransactionID()).putExtra("type", "trans"));
            }
        });

    }

    public int getItemCount() {
        return mData.size();
    }
}
