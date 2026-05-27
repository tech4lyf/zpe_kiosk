package com.example.touzpe.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.deskboard.MyOffersDetails;
import com.example.touzpe.web_service.model.GetNotificationListResponseBean;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AdapteroffersList extends RecyclerView.Adapter<AdapteroffersList.ViewHolder> {
    private Context context;
    private List<GetNotificationListResponseBean.offers_list> mData;
    private LayoutInflater mInflater;


    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle, txtMessage;
        TextView txtdate;
        ImageView arrow;
        CardView cardviewParent;
        ImageView ivOffer;

        ViewHolder(View itemView) {
            super(itemView);
            this.txtTitle = (TextView) itemView.findViewById(R.id.txtTitle);
            this.txtMessage = (TextView) itemView.findViewById(R.id.txtMessage);
            this.txtdate = (TextView) itemView.findViewById(R.id.txtdate);
            this.arrow = (ImageView) itemView.findViewById(R.id.arrow);
            this.cardviewParent = (CardView) itemView.findViewById(R.id.cardviewParent);
            this.ivOffer = (ImageView) itemView.findViewById(R.id.ivOffer);
        }
    }

    public AdapteroffersList(Context context2, List<GetNotificationListResponseBean.offers_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        this.mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.news_list_row, parent, false));
    }

    public void onBindViewHolder(final ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        try {

            holder.txtMessage.setText(mData.get(position).getOffer_id());
            holder.txtdate.setText(mData.get(position).getValid_to());
            holder.txtTitle.setText(mData.get(position).getOffer_title());


            Picasso
                    .get()
                    .load(mData.get(position).getOffer_image())
                    .fit().into(holder.ivOffer);
            holder.cardviewParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    context.startActivity(new Intent(context, MyOffersDetails.class).putExtra("ID", mData.get(position).getOffer_id()));


                }
            });


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getItemCount() {
        return this.mData.size();
    }

}
