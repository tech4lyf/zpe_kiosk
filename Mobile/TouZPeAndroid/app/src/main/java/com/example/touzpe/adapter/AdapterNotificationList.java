package com.example.touzpe.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.deskboard.NotificationsDetails;
import com.example.touzpe.web_service.model.GetNotificationListResponseBean;

import java.util.List;

public class AdapterNotificationList extends RecyclerView.Adapter<AdapterNotificationList.ViewHolder> {
    private Context context;
    private List<GetNotificationListResponseBean.notify_list> mData;
    private LayoutInflater mInflater;


    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgSendIcon;
        ImageView iv_message_read;
        TextView txtTitle;
        RelativeLayout layout_date;
        TextView txtDate;
        TextView txtDescription;
        CardView topCardView;
        RelativeLayout layout_main;

        ViewHolder(View itemView) {
            super(itemView);
            this.layout_main = (RelativeLayout) itemView.findViewById(R.id.layout_main);
            this.txtDescription = (TextView) itemView.findViewById(R.id.txtDescription);
            this.txtDate = (TextView) itemView.findViewById(R.id.txtDate);
            this.txtTitle = (TextView) itemView.findViewById(R.id.txtTitle);
            this.iv_message_read = (ImageView) itemView.findViewById(R.id.iv_red);
            this.imgSendIcon = (ImageView) itemView.findViewById(R.id.imgSendIcon);
            this.topCardView = (CardView) itemView.findViewById(R.id.topCardView);
            this.layout_date = (RelativeLayout) itemView.findViewById(R.id.layout_date);
        }
    }

    public AdapterNotificationList(Context context2, List<GetNotificationListResponseBean.notify_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        this.mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.layout_notification_list_row, parent, false));
    }

    public void onBindViewHolder(final ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        try {
//             holder.txtTitle.setText(((GetNotificationListResponseBean.notify_list) this.mData.get(position)).getNews_title());

            if (((GetNotificationListResponseBean.notify_list) this.mData.get(position)).getNews_title().compareToIgnoreCase("False") == 0) {
                holder.topCardView.setCardBackgroundColor(ContextCompat.getColor(context, R.color.textcolor));
            } else {
                holder.topCardView.setCardBackgroundColor(ContextCompat.getColor(context, R.color.white));
            }
            if (((GetNotificationListResponseBean.notify_list) this.mData.get(position)).getIsreadornot() == false) {
                holder.iv_message_read.setVisibility(View.VISIBLE);


            } else {
                holder.iv_message_read.setVisibility(View.GONE);
            }
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                   context.startActivity(new Intent(context, NotificationsDetails.class).putExtra("ID", mData.get(position).getNews_id()).putExtra("notiftype", mData.get(position).getNotify_type()));


                }
            });
            holder.layout_main.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                  context.startActivity(new Intent(context, NotificationsDetails.class).putExtra("ID", mData.get(position).getNews_id()).putExtra("notiftype", mData.get(position).getNotify_type()));


                }
            });
            holder.topCardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                   context.startActivity(new Intent(context, NotificationsDetails.class).putExtra("ID", mData.get(position).getNews_id()).putExtra("notiftype", mData.get(position).getNotify_type()));
                }
            });
            holder.txtTitle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                  context.startActivity(new Intent(context, NotificationsDetails.class).putExtra("ID", mData.get(position).getNews_id()).putExtra("notiftype", mData.get(position).getNotify_type()));


                }
            });
            holder.layout_date.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    context.startActivity(new Intent(context, NotificationsDetails.class).putExtra("ID", mData.get(position).getNews_id()).putExtra("notiftype", mData.get(position).getNotify_type()));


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
