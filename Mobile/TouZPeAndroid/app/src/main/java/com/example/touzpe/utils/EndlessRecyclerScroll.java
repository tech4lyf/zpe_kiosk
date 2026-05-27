package com.example.touzpe.utils;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public abstract class EndlessRecyclerScroll extends RecyclerView.OnScrollListener {
    int current_page = 1;
    int fistVisibleItem = 0;
    int lastVisibleItem = 0;
    private LinearLayoutManager linearLayoutManager;
    boolean loading = true;
    private int previousTotal = 0;
    private int totalItemCount = 0;
    public int visibleItemCount = 0;
    private int visibleThreshold = 1;

    public abstract void onLoadMore(int i);

    public EndlessRecyclerScroll(LinearLayoutManager linearLayoutManager2) {
        this.linearLayoutManager = linearLayoutManager2;
    }

    public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
        super.onScrolled(recyclerView, dx, dy);
        this.visibleItemCount = recyclerView.getChildCount();
        this.totalItemCount = this.linearLayoutManager.getItemCount();
        this.fistVisibleItem = this.linearLayoutManager.findFirstVisibleItemPosition();
        this.lastVisibleItem = this.linearLayoutManager.findLastVisibleItemPosition();
        if (this.loading) {
            int i = this.totalItemCount;
            if (i > this.previousTotal) {
                this.loading = false;
                this.previousTotal = i;
            }
        }
        if (!this.loading && this.totalItemCount == this.lastVisibleItem + this.visibleThreshold) {
            this.loading = true;
            this.current_page++;
            onLoadMore(this.current_page);
        }
    }
}
