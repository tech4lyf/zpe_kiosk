package com.example.touzpe.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.recharges.MyTransactonsReport;
import com.example.touzpe.utils.Utitlity;
import com.example.touzpe.web_service.model.TransactionReportResponse;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AdapterTransactions_Histery extends RecyclerView.Adapter<AdapterTransactions_Histery.ViewHolder> {
    private Context context;
    private String where;

    String get_status;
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

    public AdapterTransactions_Histery(Context context2, List<TransactionReportResponse.ResultItem> data, String where) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.context = context2;
        this.where =where;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.row_oldrecharge, parent, false));
    }

    @SuppressLint("SetTextI18n")
    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        TransactionReportResponse.ResultItem resultItem = ((TransactionReportResponse.ResultItem) this.mData.get(position));
        SpannableString spannable = new SpannableString(resultItem.getTrans_date());

        holder.service_provider.setText(resultItem.getServiceProvider());
        holder.service_account.setText(""+resultItem.getServiceAccoun());

        holder.trans_amount.setText(context.getResources().getString(R.string.rs) + resultItem.getTransactionAmount());
        holder.trans_date.setText(resultItem.getTrans_date());

        get_status = resultItem.getStatus();
        holder.trans_id.setText(""+resultItem.getTransactionID());
        holder.trans_id.setVisibility(View.VISIBLE);
//        holder.tvOperaterName.setText("" + resultItem.getService_provider());


        if (resultItem.getStatus().compareToIgnoreCase("SUCCESS") == 0) {
//            spannable.setSpan(
//                    new ForegroundColorSpan(ContextCompat.getColor(context, R.color.colorGreen)),
//                    0, spannable.length(),
//                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            holder.trans_status.setBackgroundResource(R.drawable.green_color_round_background);

        } else if (resultItem.getStatus().compareToIgnoreCase("PENDING") == 0) {
            holder.trans_status.setBackgroundResource(R.drawable.yellowroundbackground);
        } else {
            holder.trans_status.setBackgroundResource(R.drawable.red_color_round_background);
        }

        holder.trans_status.setText(resultItem.getStatus());


//        holder.trans_status.setText(resultItem.getStatus());
        holder.txtTransactionID.setText(resultItem.getServiceProvider());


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
                Log.d("the value of the wheer isiisis", "onClick: ajsdlfkjalkjflkajlkasljdkfalkjfdklasd"+where);
                //Utitlity.getInstance().showSnackBar("the where wher"+where,new Activity());
                context.startActivity(new Intent(context, MyTransactonsReport.class).putExtra("transId", resultItem.getTransactionID()).putExtra("type", "trans").putExtra("Where",where));
            }
        });

    }

    public int getItemCount() {
        return mData.size();
    }
}
