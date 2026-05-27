package com.example.touzpe.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.touzpe.R;
import com.example.touzpe.web_service.model.BillersResponse;

import java.util.ArrayList;

public class AdapterCirclesSpinner extends ArrayAdapter<String> {
    private final ArrayList<BillersResponse.billers_list> items;
    private final Context mContext;
    private final LayoutInflater mInflater;
    private final int mResource;
    private Spinner spinner;

    public AdapterCirclesSpinner(Context context, int resource, ArrayList objects, Spinner spinner2) {
        super(context, resource, 0, objects);
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.mResource = resource;
        this.items = objects;
        this.spinner = spinner2;
    }

    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return createItemView(position, convertView, parent);
    }

    public View getView(int position, View convertView, ViewGroup parent) {
        return createIteview(position, convertView, parent);
    }

    private View createIteview(int position, View convertView, ViewGroup parent) {
        View view = this.mInflater.inflate(R.layout.layout_operator_main, parent, false);
        ((TextView) view.findViewById(R.id.txt_operator)).setText(((BillersResponse.billers_list) this.items.get(position)).getBiller_name());
       /* ImageView img_op = (ImageView) view.findViewById(R.id.img_operator);
        if (((OperatorArrayBean) this.items.get(position)).getOperatorImage() != null && !((OperatorArrayBean) this.items.get(position)).getOperatorImage().equalsIgnoreCase("")) {
            Picasso picasso = Picasso.get();
            StringBuilder sb = new StringBuilder();
            sb.append(AppController.domainMain);
            sb.append(((OperatorArrayBean) this.items.get(position)).getOperatorImage());
            picasso.load(sb.toString()).fit().into(img_op);
        }*/
        return view;
    }

    private View createItemView(int position, View convertView, ViewGroup parent) {
        View view = this.mInflater.inflate(R.layout.layout_spinner_dialog, parent, false);
        TextView offTypeTv = (TextView) view.findViewById(R.id.text1);
        offTypeTv.setText(((BillersResponse.billers_list) this.items.get(position)).getBiller_name());

        if (this.spinner.getSelectedItemPosition() == position) {
            offTypeTv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_radio_button_checked_blue_24dp, 0);
        }
        return view;
    }
}
