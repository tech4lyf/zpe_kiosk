package com.example.touzpe.utils;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;

import com.example.touzpe.R;


public class CustomAlertDialog extends Dialog implements OnClickListener {
    private String btnNeg;
    private TextView btnNegative;
    private TextView btnPositiv;
    private String btnPost;
    private Context context;
    private DialogClickListner dialogClickListner;
    private String message;
    private String title;

    public CustomAlertDialog(Context context2, String title2, String btnNeg2, String btnPost2, String message2, DialogClickListner dialogClickListner2) {
        super(context2);
        this.context = context2;
        this.title = title2;
        this.btnNeg = btnNeg2;
        this.btnPost = btnPost2;
        this.message = message2;
        this.dialogClickListner = dialogClickListner2;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setContentView(R.layout.row_custom_alart_dialog_box);
        this.btnNegative = (TextView) findViewById(R.id.tv_nagative);
        this.btnPositiv = (TextView) findViewById(R.id.tv_positive_button);
        this.btnNegative.setOnClickListener(this);
        this.btnPositiv.setOnClickListener(this);
        TextView txtMessage = (TextView) findViewById(R.id.tv_message);
        ((TextView) findViewById(R.id.tv_alert_dialog)).setText(this.title);
        txtMessage.setText(Html.fromHtml(this.message));
        this.btnNegative.setText(this.btnNeg);
        this.btnPositiv.setText(this.btnPost);
        if (this.btnNeg.equalsIgnoreCase("")) {
            this.btnNegative.setVisibility(View.GONE);
        } else {
            this.btnNegative.setVisibility(View.VISIBLE);
        }
        getWindow().setLayout(-1, -2);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }

    public void onClick(View v) {
        if (v == this.btnPositiv) {
            this.dialogClickListner.onDialogClick(true);
        } else if (v == this.btnNegative) {
            this.dialogClickListner.onDialogClick(false);
        }
        dismiss();
    }
}
