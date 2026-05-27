package com.example.touzpe.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.web_service.model.MyWalletAddResponseModel;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AdapterWalletHistroy extends RecyclerView.Adapter<AdapterWalletHistroy.ViewHolder> {
    private Context context;
    /* access modifiers changed from: private */
    public List<MyWalletAddResponseModel.statement_list> mData;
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
        TextView tv_trans_date;
        TextView tv_service_provider;
        TextView tv_sevice_account;
        TextView tv_amount;
        TextView tv_status;
        ImageView ivDoc;
        TextView openBalance;
        TextView tvCloseingBalance;
        TextView trans_date;
        TextView tvDebitBalance;
        TextView creditBalance;
        TextView tvServiceProvider;
        TextView closingBalance;
        TextView trans_id;
        TextView trans_status;

        ViewHolder(View itemView) {
            super(itemView);
            this.tv_trans_date = (TextView) itemView.findViewById(R.id.txtTransactionID);
            this.tv_sevice_account = (TextView) itemView.findViewById(R.id.service_account);
            this.tvCloseingBalance = (TextView) itemView.findViewById(R.id.tvCloseingBalance);
            this.ivDoc = (ImageView) itemView.findViewById(R.id.ivdoc);
            tvServiceProvider = (TextView) itemView.findViewById(R.id.tvServiceProvider);
            trans_date = (TextView) itemView.findViewById(R.id.trans_date);
            trans_id = (TextView) itemView.findViewById(R.id.trans_id);
            trans_status = (TextView) itemView.findViewById(R.id.trans_status);

        }
    }

    public AdapterWalletHistroy(Context context2, List<MyWalletAddResponseModel.statement_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.row_mywithdrawlist, parent, false));
    }

    @SuppressLint("SetTextI18n")
    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        MyWalletAddResponseModel.statement_list resultItem = ((MyWalletAddResponseModel.statement_list) this.mData.get(position));
        SpannableString spannable = new SpannableString(resultItem.getDate());
        holder.tvServiceProvider.setText(""+resultItem.getTrans_type()+" ("+resultItem.getTrans_id()+")");
        holder.tv_trans_date.setText(""+resultItem.getDate());
        holder.tv_sevice_account.setText("Opening Balance: "+resultItem.getBal_open());
        holder.trans_id.setText("Credit : "+resultItem.getCredit());

        if (resultItem.getCredit() >= 1) {
            holder.trans_id.setTextColor(ContextCompat.getColor(context, R.color.colorGreen));
        } else {
            holder.trans_id.setTextColor(ContextCompat.getColor(context, R.color.colorRed));
        }
        holder.trans_status.setText("Debit : "+resultItem.getDebit());
        if (resultItem.getDebit() >= 1) {
            holder.trans_status.setTextColor(ContextCompat.getColor(context, R.color.colorRed));
        } else {
            holder.trans_status.setTextColor(ContextCompat.getColor(context, R.color.colorGreen));
        }
        holder.tvCloseingBalance.setText("Closing Balance: "+resultItem.getBal_close());
        holder.trans_date.setText(""+resultItem.getRemark());
//
//        holder.tv_service_provider.setText("Date : " + resultItem.getDate());
//
//        holder.tv_amount.setText(context.getResources().getString(R.string.rs) + resultItem.getBal_open());
//        holder.tv_amount.setVisibility(View.GONE);
//        holder.tv_trans_date.setText("Transactions Id : " + resultItem.getTrans_id());
//        holder.ivDoc.setVisibility(View.GONE);

        //     get_status = resultItem.getStatus();
//        holder.tvOperaterName.setText("" + resultItem.getService_provider());


//        if (resultItem.getStatus().compareToIgnoreCase("SUCCESS") == 0) {
//            spannable.setSpan(
//                    new ForegroundColorSpan(ContextCompat.getColor(context, R.color.colorGreen)),
//                    0, spannable.length(),
//                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//
//        } else if (resultItem.getStatus().compareToIgnoreCase("PENDING") == 0) {
//            spannable.setSpan(
//                    new ForegroundColorSpan(ContextCompat.getColor(context, R.color.blue)),
//                    0, spannable.length(),
//                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        } else {
//            spannable.setSpan(
//                    new ForegroundColorSpan(ContextCompat.getColor(context, R.color.blue)),
//                    0, spannable.length(),
//                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        }

//        holder.tv_status.setText(spannable);
//        holder.openBalance.setVisibility(View.VISIBLE);
//        holder.creditBalance.setVisibility(View.VISIBLE);
//        holder.closingBalance.setVisibility(View.VISIBLE);
//        holder.tvDebitBalance.setVisibility(View.VISIBLE);
//
//
//        holder.tv_status.setText("Remark Balance : " + resultItem.getRemark());
//        holder.openBalance.setText("Open Balance : " + resultItem.getBal_open());
//        holder.creditBalance.setText("Credit Balance : " + resultItem.getCredit());
//        holder.closingBalance.setText("Close Balance : " + resultItem.getBal_close());
//        holder.tvDebitBalance.setText("Debit Balance : " + resultItem.getDebit());



        Picasso
                .get()
                .load(resultItem.getTrans_logo())
                .fit().into(holder.ivDoc);
//

//        holder.itemView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                //listner.detailPAge(holder.getAdapterPosition());
//
//
//                listner.detailPAge(holder.getAdapterPosition());
////
////
////                Intent intent = new Intent(context, HistoryActivity.class);
////
////
////                intent.putExtra(Constants.Frag_Type, Constants.transrep);
////
////                // start the Intent
////                context.startActivity(intent);
//
//            }
//        });


//
//        holder.itemView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                context.startActivity(new Intent(context, ReportDetailActivity.class).putExtra("transId", resultItem.getTransactionID()).putExtra("type", "trans"));
//            }
//        });

    }

    public int getItemCount() {
        return mData.size();
    }
}
