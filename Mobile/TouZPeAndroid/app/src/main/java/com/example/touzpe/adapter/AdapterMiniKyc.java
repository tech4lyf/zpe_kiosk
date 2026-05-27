package com.example.touzpe.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.smartpay.web_service.model.kyc_list;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AdapterMiniKyc extends RecyclerView.Adapter<AdapterMiniKyc.ViewHolder> {
    private Context context;
    /* access modifiers changed from: private */
    public List<kyc_list> mData;
    private LayoutInflater mInflater;

    /* access modifiers changed from: private */
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtDate;
        TextView txtTransactionID;
        TextView txtRemark;
        TextView txtTitle;
        TextView txtStatus;
        TextView txtCharges;
        TextView txtProvider;
        TextView txtUploadedDate;
        TextView tvDownload;
        ImageView ivDocImage;
        ImageView ivDownloadDoc;

        ViewHolder(View itemView) {
            super(itemView);
            this.txtTransactionID = (TextView) itemView.findViewById(R.id.txtTransactionID);
            //  this.txtDate = (TextView) itemView.findViewById(R.id.txtDate);
            this.txtTitle = (TextView) itemView.findViewById(R.id.txtTitle);
            this.txtStatus = (TextView) itemView.findViewById(R.id.txtStatus);
            this.txtCharges = (TextView) itemView.findViewById(R.id.txtCharges);
            this.txtProvider = (TextView) itemView.findViewById(R.id.txtProvider);
            this.tvDownload = (TextView) itemView.findViewById(R.id.tvDownload);
            this.ivDocImage = (ImageView) itemView.findViewById(R.id.ivdoc);
            this.txtUploadedDate = (TextView) itemView.findViewById(R.id.txtUploadedDate);
            this.txtRemark = (TextView) itemView.findViewById(R.id.txtRemark);
            this.ivDownloadDoc = (ImageView) itemView.findViewById(R.id.ivDownloadDoc);
        }
    }

    public AdapterMiniKyc(Context context2, List<kyc_list> data, Activity activity) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.row_minikyc, parent, false));
    }

    public void onBindViewHolder(ViewHolder holder, final int position) {
        kyc_list resultItem = ((kyc_list) this.mData.get(position));
        holder.txtTitle.setText("Document type: " + resultItem.getDocument_type());

        Picasso
                .get()
                .load(resultItem.getImage_url())
                .fit().into(holder.ivDocImage);

        holder.tvDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                ImageDownloader imageDownloader = new ImageDownloader(context);
//
//                imageDownloader.downloadImage( resultItem.getImage_url(), resultItem.getKyc_id()+resultItem.getDocument_type());

            }
        });

        // holder.txtDate.setText("" );



        if (resultItem.getVerify_date().length()<=1){

            holder.txtProvider.setVisibility(View.GONE);

        }else {
            holder.txtProvider.setVisibility(View.VISIBLE);
            holder.txtProvider.setText("Verified on : " + resultItem.getVerify_date());
        }
        if (resultItem.getUpload_date().length()<=1){

            holder.txtUploadedDate.setVisibility(View.GONE);

        }else {
            holder.txtUploadedDate.setVisibility(View.VISIBLE);
           holder.txtUploadedDate.setText("" + resultItem.getVerify_status());
        }


        if (resultItem.getVerify_status().compareToIgnoreCase("SCREENING")==0){
            holder.txtUploadedDate.setBackgroundResource(R.drawable.yellowroundbackground);
        }else if (resultItem.getVerify_status().compareToIgnoreCase("APPROVED")==0) {
            holder.txtUploadedDate.setBackgroundResource(R.drawable.green_color_round_background);

        }else {
            holder.txtUploadedDate.setBackgroundResource(R.drawable.red_color_round_background);

        }
        if (resultItem.getRemarks().length()<=1){

            holder.txtRemark.setVisibility(View.GONE);

        }else {
            holder.txtRemark.setVisibility(View.VISIBLE);
            holder.txtRemark.setText("" + resultItem.getRemarks());
        }
       // holder.txtTransactionID.setText("Verify Status : " + resultItem.getVerify_status());
        holder.txtTransactionID.setText("Upload on : " + resultItem.getUpload_date());

    }

    public int getItemCount() {
        return mData.size();
    }
}
