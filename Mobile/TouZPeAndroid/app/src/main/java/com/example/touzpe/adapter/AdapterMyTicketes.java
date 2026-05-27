package com.example.touzpe.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.example.touzpe.deskboard.Replay;
import com.smartpay.web_service.model.ticket_list;

import java.util.List;

public class AdapterMyTicketes extends RecyclerView.Adapter<AdapterMyTicketes.ViewHolder> {
    private Context context;
    /* access modifiers changed from: private */
    public List<ticket_list> dataList;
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


      TextView   titleTv, statusTv,dateTv, lastcommentTv, closedateTv;
        ImageView  messageicon;
        ViewHolder(View view) {
            super(view);

            titleTv = view.findViewById(R.id.titleTv);
            statusTv = view.findViewById(R.id.statusTv);
            dateTv = view.findViewById(R.id.dateTv);
            lastcommentTv = view.findViewById(R.id.lastcommentTv);
            closedateTv = view.findViewById(R.id.closedateTv);
            messageicon = view.findViewById(R.id.messageicon);

        }
    }

    public AdapterMyTicketes(Context context2, List<ticket_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        this.dataList = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.rowmysupport, parent, false));
    }

    @SuppressLint("SetTextI18n")
    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        ticket_list resultItem = ((ticket_list) this.dataList.get(position));

//
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                context.startActivity(new Intent(context, Replay.class).putExtra("offerId", dataList.get(position).getTicket_id().toString()));
            }
        });


        holder.titleTv.setText(resultItem.getSubject());
        holder.statusTv.setText(resultItem.getStatus());
        holder.dateTv.setText(resultItem.getDate_support());

        if (TextUtils.isEmpty(resultItem.getDate_closed())) {
            holder.closedateTv.setVisibility(View.GONE);
        } else {
            holder.closedateTv.setVisibility(View.VISIBLE);
            holder.closedateTv.setText(
                    context.getString(R.string.Closed) + " " + resultItem.getDate_closed()
            );
        }

        holder.statusTv.setBackgroundTintList(
                ColorStateList.valueOf(
                        ContextCompat.getColor(
                                context,
                                R.color.colorGreen
                        )
                )
        );
//        holder.dateSupport.setText(resultItem.getDate_support());
//        holder.status.setText(resultItem.getStatus());

    }

    public int getItemCount() {
        return this.dataList.size();
    }
}
