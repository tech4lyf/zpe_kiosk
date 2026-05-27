package com.example.touzpe.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.deskboard.MyAddressList;
import com.smartpay.web_service.model.address_list;

import java.util.List;

public class AdapterMyAddress extends RecyclerView.Adapter<AdapterMyAddress.ViewHolder> {
    private MyAddressList context;
    private Context contextactivtiy;
    /* access modifiers changed from: private */
    public List<address_list> mData;
    private LayoutInflater mInflater;

    /* access modifiers changed from: private */
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtDate;
        TextView txtTransactionID;
        TextView txtTitle;
        ImageView txtStatus;
        TextView txtCharges;
        TextView txtProvider;
        TextView ivVerify;
        TextView txtSetDefult;
        TextView tvState;
        ImageView defultImageshow;

        ViewHolder(View itemView) {
            super(itemView);
            this.txtTransactionID = (TextView) itemView.findViewById(R.id.txtTransactionID);
            //  this.txtDate = (TextView) itemView.findViewById(R.id.txtDate);
            this.txtTitle = (TextView) itemView.findViewById(R.id.txtTitle);
            //  this.txtStatus = (ImageView) itemView.findViewById(R.id.txtStatus);
//            this.txtCharges = (TextView) itemView.findViewById(R.id.txtCharges);
            this.txtProvider = (TextView) itemView.findViewById(R.id.txtProvider);
            this.ivVerify = (TextView) itemView.findViewById(R.id.txtRemove);
            this.tvState = (TextView) itemView.findViewById(R.id.txtState);
            this.txtSetDefult = (TextView) itemView.findViewById(R.id.txtSetDefult);
            this.defultImageshow = (ImageView) itemView.findViewById(R.id.ivSetDefult);
        }
    }

    public AdapterMyAddress(Context context2, List<address_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        mData = data;
        this.contextactivtiy = context2;
        this.context = (MyAddressList) context2;

    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.rowmyaddresslist, parent, false));
    }

    public void onBindViewHolder(ViewHolder holder, final int position) {
        address_list resultItem = ((address_list) this.mData.get(position));
        holder.txtTitle.setText(resultItem.getAddress());
        holder.txtProvider.setText(resultItem.getTehsil());
        StringBuilder sb1 = new StringBuilder();

        sb1.append(resultItem.getDistrict());
        holder.txtTransactionID.setText(sb1.toString());
        StringBuilder sb2 = new StringBuilder();
        holder.tvState.setText("" + resultItem.getState()+", "+ resultItem.getPincode());

        sb2.append(resultItem.getPincode());

        // holder.txtCharges.setText("District: " + resultItem.getDistrict());

        // holder.txtDate.setText("" );

        //  holder.txtStatus.setText("Active: " + resultItem.getAddress_id());
//       // if (resultItem.isActive())
//        if (resultItem.isActive()){
//            holder.txtStatus.setBackgroundResource(R.drawable.green_color_round_background);
//
//        }else {
//            holder.txtStatus.setBackgroundResource(R.drawable.red_color_round_background);
//
//        }

        holder.ivVerify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                context.onPressVerifyButton(resultItem.getAddress_id());
            }
        });
        if (resultItem.getIsdefault() == true) {
            holder.defultImageshow.setVisibility(View.VISIBLE);
            holder.txtSetDefult.setVisibility(View.GONE);
             holder.defultImageshow.setImageResource(R.drawable.iv_green_check);

         //   holder.setDefault.setVisibility(View.GONE);



        } else {
             //holder.setDefault.setImageResource(R.drawable.iconright);
            holder.defultImageshow.setVisibility(View.GONE);
            holder.txtSetDefult.setVisibility(View.VISIBLE);

            holder.txtSetDefult.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    context.onPressSetDefuaultAddress(resultItem.getAddress_id());
                }
            });

        }


    }

    public int getItemCount() {
        return mData.size();
    }
}
