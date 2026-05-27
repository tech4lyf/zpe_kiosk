package com.example.touzpe.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.touzpe.R;
import com.security.savehumanity.Model.chat_list;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Suleiman on 19/10/16.
 */

public class LetsChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int ITEM = 0;
    private static final int LOADING = 1;

    private List<chat_list> movies;
    private Context context;

    private boolean isLoadingAdded = false;

    public LetsChatAdapter(Context context) {
        this.context = context;
        movies = new ArrayList<>();
    }

    public List<chat_list> getMovies() {
        return movies;
    }

    public void setMovies(List<chat_list> movies) {
        this.movies = movies;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder viewHolder = null;
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        switch (viewType) {
            case ITEM:
                viewHolder = getViewHolder(parent, inflater);
                break;
        }
        return viewHolder;
    }

    @NonNull
    private RecyclerView.ViewHolder getViewHolder(ViewGroup parent, LayoutInflater inflater) {
        RecyclerView.ViewHolder viewHolder;
        View v1 = inflater.inflate(R.layout.support_chat_list_row, parent, false);
        viewHolder = new SupportVH(v1);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {

        chat_list movie = movies.get(position);

        switch (getItemViewType(position)) {
            case ITEM:
                SupportVH movieVH = (SupportVH) holder;
                if (movie.getReply_by().compareToIgnoreCase("RIGHT") == 0) {
                    movieVH.sentCard.setVisibility(View.VISIBLE);
                    movieVH.incommingRl.setVisibility(View.GONE);

                    movieVH.sent_MessageTv.setText(movie.getDescription());
                    movieVH.sent_DateTv.setText(movie.getDate_support());
                } else {
                    movieVH.sentCard.setVisibility(View.GONE);
                    movieVH.incommingRl.setVisibility(View.VISIBLE);

                    movieVH.incomming_MessageTv.setText(movie.getDescription());
                    movieVH.incomming_DateTv.setText(movie.getDate_support());
                }
                break;
            case LOADING:
//                Do nothing
                break;
        }

    }

    @Override
    public int getItemCount() {
        return movies == null ? 0 : movies.size();
    }

    @Override
    public int getItemViewType(int position) {
        return (position == movies.size() - 1 && isLoadingAdded) ? LOADING : ITEM;
    }

    /*
   Helpers
   _________________________________________________________________________________________________
    */

    public void add(chat_list mc) {
        movies.add(mc);
        notifyItemInserted(movies.size() - 1);
    }

    public void addAll(List<chat_list> mcList) {
        for (chat_list mc : mcList) {
            add(mc);
        }
    }

    public void remove(chat_list city) {
        int position = movies.indexOf(city);
        if (position > -1) {
            movies.remove(position);
            notifyItemRemoved(position);
        }
    }

    public void clear() {
        isLoadingAdded = false;
        while (getItemCount() > 0) {
            remove(getItem(0));
        }
    }

    public boolean isEmpty() {
        return getItemCount() == 0;
    }


    public void addLoadingFooter() {
        isLoadingAdded = true;
        add(new chat_list());
    }

    public void removeLoadingFooter() {
        isLoadingAdded = false;

        int position = movies.size() - 1;
        chat_list item = getItem(position);

        if (item != null) {
            movies.remove(position);
            notifyItemRemoved(position);
        }
    }

    public chat_list getItem(int position) {
        return movies.get(position);
    }


   /*
   View Holders
   _________________________________________________________________________________________________
    */

    /**
     * Main list's content ViewHolder
     */
    protected class SupportVH extends RecyclerView.ViewHolder {

        RelativeLayout incommingRl;
        LinearLayout sentCard;
        TextView incomming_MessageTv;
        TextView incomming_DateTv;
        TextView sent_MessageTv;
        TextView sent_DateTv;

        public SupportVH(View itemView) {
            super(itemView);

            incommingRl = itemView.findViewById(R.id.incommingRl);
            sentCard = itemView.findViewById(R.id.sentCard);
            incomming_MessageTv = itemView.findViewById(R.id.incomming_MessageTv);
            incomming_DateTv = itemView.findViewById(R.id.incomming_DateTv);
            sent_MessageTv = itemView.findViewById(R.id.sent_MessageTv);
            sent_DateTv = itemView.findViewById(R.id.sent_DateTv);

        }
    }


    protected class LoadingVH extends RecyclerView.ViewHolder {

        public LoadingVH(View itemView) {
            super(itemView);
        }
    }


}