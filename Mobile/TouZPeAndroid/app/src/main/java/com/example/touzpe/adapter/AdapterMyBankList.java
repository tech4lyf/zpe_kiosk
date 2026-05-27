package com.example.touzpe.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.utils.ImageDownloader;
import com.smartpay.web_service.model.mybank_list;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AdapterMyBankList extends RecyclerView.Adapter<AdapterMyBankList.ViewHolder> {
    private Context context;
    /* access modifiers changed from: private */
    public List<mybank_list> mData;
    private LayoutInflater mInflater;

    /* access modifiers changed from: private */
    public class ViewHolder extends RecyclerView.ViewHolder {
       TextView tvBankName;
       TextView tvStatus;
       TextView tvRemark;
       TextView tvUserName;
       TextView tvAccountNumber;
       TextView tvVerifyDate;
       TextView tvVerifyDateOnAccepted;
       TextView tvDownload;
//       TextView tv
        ImageView ivBankPassbook;
        ImageView ivDownloadDoc;

        ViewHolder(View itemView) {
            super(itemView);
//            this.txtTransactionID = (TextView) itemView.findViewById(R.id.txtTransactionID);
//            //  this.txtDate = (TextView) itemView.findViewById(R.id.txtDate);
//            this.txtTitle = (TextView) itemView.findViewById(R.id.txtTitle);
//            this.txtStatus = (TextView) itemView.findViewById(R.id.txtStatus);
//            this.txtCharges = (TextView) itemView.findViewById(R.id.txtCharges);
//            this.txtProvider = (TextView) itemView.findViewById(R.id.txtProvider);

            this.tvBankName=(TextView) itemView.findViewById(R.id.tvBankName);
            this.tvVerifyDate=(TextView) itemView.findViewById(R.id.tvDate);
            this.tvStatus=(TextView) itemView.findViewById(R.id.tvStatus);
            this.tvUserName=(TextView) itemView.findViewById(R.id.tvUserName);
            this.tvAccountNumber=(TextView) itemView.findViewById(R.id.tvAccountNumber);
            this.tvRemark=(TextView) itemView.findViewById(R.id.tvRemark);
            this.tvDownload=(TextView) itemView.findViewById(R.id.tvDownload);
            this.tvVerifyDateOnAccepted=(TextView) itemView.findViewById(R.id.tvVerifyDate);
            this.ivBankPassbook=(ImageView) itemView.findViewById(R.id.ivBankPassbook);
            this.ivDownloadDoc=(ImageView) itemView.findViewById(R.id.ivDownloadDoc);
        }
    }

    public AdapterMyBankList(Context context2, List<mybank_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.row_myaddedbankslist, parent, false));
    }

    public void onBindViewHolder(ViewHolder holder, final int position) {
        mybank_list resultItem = ((mybank_list) this.mData.get(position));
        holder.tvBankName.setText( resultItem.getBank_name());
        holder.tvUserName.setText( resultItem.getAccount_no());
        holder.tvAccountNumber.setText( resultItem.getUser_name());
        if (resultItem.getVerify_date() !="" && resultItem.getVerify_status().compareToIgnoreCase("APPROVED")==0){
            holder.tvVerifyDateOnAccepted.setText("Verified On "+resultItem.getVerify_date());
            holder.tvVerifyDateOnAccepted.setVisibility(View.VISIBLE);

        }else {
            holder.tvVerifyDateOnAccepted.setVisibility(View.GONE);

        }
        holder.tvDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ImageDownloader imageDownloader = new ImageDownloader(context);
//                ImageDownloader imageDownloader = new ImageDownloader(context);

                imageDownloader.downloadImage( resultItem.getImage_url(), resultItem.getUser_name()+resultItem.getBank_id());
            }
        });

        if (resultItem.getVerify_status().compareToIgnoreCase("SCREENING")==0){
            holder.tvStatus.setBackgroundResource(R.drawable.yellowroundbackground);
        }else if (resultItem.getVerify_status().compareToIgnoreCase("APPROVED")==0) {
            holder.tvStatus.setBackgroundResource(R.drawable.green_color_round_background);

        }else {
            holder.tvStatus.setBackgroundResource(R.drawable.red_color_round_background);

        }
        if (resultItem.getVerify_status() !=""){

            holder.tvVerifyDate.setText(""+resultItem.getVerify_status());
        }


        holder.ivDownloadDoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Toast.makeText(context,"jasdfjalfiasldfa",Toast.LENGTH_LONG).show();
                ImageDownloader imageDownloader = new ImageDownloader(context);

                imageDownloader.downloadImage( resultItem.getImage_url(), resultItem.getUser_name()+resultItem.getBank_id());
                }
        });
        if ( resultItem.getRemarks() != null){
            holder.tvRemark.setText(""+resultItem.getRemarks());
            holder.tvRemark.setVisibility(View.VISIBLE);
        }else {
            holder.tvRemark.setVisibility(View.GONE);
        }


        holder.tvStatus.setText( resultItem.getVerify_status());
        Picasso
                .get()
                .load(mData.get(position).getImage_url())
                .fit().into(holder.ivBankPassbook);

//        holder.txtProvider.setText(resultItem.getBank_name());
//        StringBuilder sb1 = new StringBuilder();
//
//        sb1.append(resultItem.getIfsc_code());
//        holder.txtTransactionID.setText("IFSC Code: " + sb1.toString());
//        StringBuilder sb2 = new StringBuilder();
//
////        sb2.append(resultItem.getCommission_prime());
////        holder.txtCharges.setText("Prime Cashback: " + sb2.toString());
////       // holder.txtDate.setText("" );
//
//        holder.txtStatus.setText("Verify Status: " + resultItem.getVerify_status());
    }

    public int getItemCount() {
        return mData.size();
    }
}
