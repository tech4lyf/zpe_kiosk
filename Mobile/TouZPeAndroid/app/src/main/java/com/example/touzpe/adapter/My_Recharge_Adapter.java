package com.example.touzpe.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.recharges.MyTransactonsReport;
import com.example.touzpe.web_service.model.BillersResponse;
import com.squareup.picasso.Picasso;

import java.util.List;

public class My_Recharge_Adapter extends RecyclerView.Adapter<My_Recharge_Adapter.ViewHolder> {

    private Context context;
    /* access modifiers changed from: private */
    public List<BillersResponse.Old_recharge> mData;
    private LayoutInflater mInflater;
    Onclick listner;

    String get_status;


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

          //  this.tvOperaterName = (TextView) itemView.findViewById(R.id.tv_operatoer_nameBold);
        }
    }

    public My_Recharge_Adapter(Context context2, List<BillersResponse.Old_recharge> data) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.row_od, parent, false));
    }

    @SuppressLint({"SetTextI18n", "ResourceAsColor", "ResourceType"})
    public void onBindViewHolder(ViewHolder holder, final int position) {
        BillersResponse.Old_recharge resultItem = ((BillersResponse.Old_recharge) this.mData.get(position));

        SpannableString spannable = new SpannableString(resultItem.getStatus());

        holder.service_provider.setText(resultItem.getService_provider());
        holder.service_provider.setVisibility(View.GONE);

        holder.service_account.setText(""+resultItem.getService_account());
        holder.trans_id.setText(""+resultItem.getTranaction_id());

        holder.trans_amount.setText(context.getResources().getString(R.string.rs) + resultItem.getAmount());
        holder.trans_date.setText(resultItem.getTranns_date());


        get_status = resultItem.getStatus();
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
        holder.txtTransactionID.setText(resultItem.getService_provider());


        Picasso
                .get()
                .load(resultItem.getTrans_logo())
                .fit().into(holder.ivDoc);


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //listner.detailPAge(holder.getAdapterPosition());




                context.startActivity(new Intent(context, MyTransactonsReport.class).putExtra("transId", resultItem.getTranns_date()).putExtra("type", "trans").putExtra("Where","BBPS"));


            }
        });

//
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                context.startActivity(new Intent(context, MyTransactonsReport.class).putExtra("transId", resultItem.getTranaction_id()).putExtra("type", "trans").putExtra("Where","BBPS"));


                // context.startActivity(new Intent(context, ReportDetailActivity.class).putExtra("transId", resultItem.getTranaction_id()).putExtra("type", "trans"));
            }
        });
    }


    public int getItemCount() {
        return mData.size();
    }
}
//for the install the react-native run tios