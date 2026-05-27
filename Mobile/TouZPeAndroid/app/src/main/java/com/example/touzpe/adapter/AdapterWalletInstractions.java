package com.example.touzpe.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.smartpay.web_service.model.instruction_list;

import java.util.List;

public class AdapterWalletInstractions extends RecyclerView.Adapter<AdapterWalletInstractions.ViewHolder> {
    private Context context;
    private List<instruction_list> mData;
    private LayoutInflater mInflater;

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView countTv;
        TextView textTv;

        ViewHolder(View itemView) {
            super(itemView);
            this.textTv = (TextView) itemView.findViewById(R.id.textTv);
            this.countTv = (TextView) itemView.findViewById(R.id.countTv);
        }
    }

    public AdapterWalletInstractions(Context context2, List<instruction_list> data) {
        this.mInflater = LayoutInflater.from(context2);
        this.mData = data;
        this.context = context2;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(this.mInflater.inflate(R.layout.instruction_row, parent, false));
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        String str = "";


        // holder.countTv.setText((mData.get(position)).getInstId() + "");


        holder.countTv.setText("");
        holder.textTv.setText(mData.get(position).getInst_name());
    }

    public int getItemCount() {

        return this.mData.size();


    }


}
