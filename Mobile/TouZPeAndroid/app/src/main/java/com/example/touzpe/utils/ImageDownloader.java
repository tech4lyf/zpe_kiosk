package com.example.touzpe.utils;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Environment;
import android.widget.Toast;

public class ImageDownloader {
    private long downloadId;
    private Context context;
    private ProgressDialog progressDialog;

    public ImageDownloader(Context context) {
        this.context = context;
    }

    public void downloadImage(String imageUrl, String fileName) {
        Uri uri = Uri.parse(imageUrl);

        DownloadManager.Request request = new DownloadManager.Request(uri);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName);

        DownloadManager downloadManager = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
        downloadId = downloadManager.enqueue(request);

        progressDialog = new ProgressDialog(context);
        progressDialog.setMessage("Downloading...");
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(false);
        progressDialog.show();

        // Register a BroadcastReceiver to listen for download completion
        context.registerReceiver(downloadReceiver, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE));
    }

    private BroadcastReceiver downloadReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            long receivedDownloadId = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1);
            if (downloadId == receivedDownloadId) {
                // The download with the specified ID is complete
                progressDialog.dismiss();
                showDownloadCompleteAlert();
            }
        }
    };

    private void showDownloadCompleteAlert() {
        // You can display a Toast or an AlertDialog here to notify the user
        Toast.makeText(context, "Download complete!", Toast.LENGTH_SHORT).show();
    }

    public void unregisterReceiver() {
        context.unregisterReceiver(downloadReceiver);
    }
}
