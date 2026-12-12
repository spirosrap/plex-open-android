package com.spiros.plexopenandroid;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

final class MediaAdapter extends RecyclerView.Adapter<MediaAdapter.Holder> {
    interface Listener {
        void onItemSelected(Models.MediaItem item);
        void onPlay(Models.MediaItem item);
        void onCollectionActions(View anchor, Models.MediaItem item);
    }

    private final ImageLoader imageLoader;
    private final Listener listener;
    private final ThemePalette palette;
    private final AsyncListDiffer<Row> differ;

    MediaAdapter(ImageLoader imageLoader, Listener listener, ThemePalette palette) {
        this.imageLoader = imageLoader;
        this.listener = listener;
        this.palette = palette;
        differ = new AsyncListDiffer<>(this, new DiffUtil.ItemCallback<Row>() {
            @Override
            public boolean areItemsTheSame(@NonNull Row oldItem, @NonNull Row newItem) {
                return Objects.equals(oldItem.identity, newItem.identity);
            }

            @Override
            public boolean areContentsTheSame(@NonNull Row oldItem, @NonNull Row newItem) {
                return Objects.equals(oldItem.signature, newItem.signature);
            }
        });
        setHasStableIds(true);
    }

    void submit(List<Models.MediaItem> next) {
        List<Row> rows = new ArrayList<>();
        if (next != null) {
            for (Models.MediaItem item : next) {
                rows.add(new Row(item));
            }
        }
        differ.submitList(rows);
    }

    Models.MediaItem itemAt(int position) {
        return differ.getCurrentList().get(position).item;
    }

    @Override
    public long getItemId(int position) {
        String key = differ.getCurrentList().get(position).identity;
        if (key == null) return position;
        long hash = 1125899906842597L;
        for (int index = 0; index < key.length(); index++) {
            hash = 31L * hash + key.charAt(index);
        }
        return hash;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LinearLayout root = new LinearLayout(parent.getContext());
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setForeground(new RippleDrawable(
                ColorStateList.valueOf(Color.argb(palette.dark ? 48 : 30, 255, 255, 255)),
                null,
                roundedShape(Color.WHITE, dp(parent, 8), Color.TRANSPARENT)
        ));
        root.setClickable(true);
        root.setFocusable(true);
        RecyclerView.LayoutParams rootParams = new RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        int cardMargin = dp(parent, 6);
        rootParams.setMargins(cardMargin, dp(parent, 4), cardMargin, dp(parent, 14));
        root.setLayoutParams(rootParams);

        PosterFrame posterFrame = new PosterFrame(parent.getContext());
        posterFrame.setBackground(roundedShape(palette.poster, dp(parent, 7), Color.TRANSPARENT));
        posterFrame.setClipToOutline(true);
        LinearLayout.LayoutParams posterParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        posterParams.bottomMargin = dp(parent, 8);
        posterFrame.setLayoutParams(posterParams);

        TextView fallback = new TextView(parent.getContext());
        fallback.setGravity(Gravity.CENTER);
        fallback.setTextColor(palette.posterText);
        fallback.setTextSize(32);
        fallback.setTypeface(Typeface.DEFAULT_BOLD);
        posterFrame.addView(fallback, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        ImageView poster = new ImageView(parent.getContext());
        poster.setScaleType(ImageView.ScaleType.CENTER_CROP);
        posterFrame.addView(poster, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        LinearLayout badges = new LinearLayout(parent.getContext());
        badges.setPadding(dp(parent, 8), dp(parent, 8), 0, 0);
        ImageView watched = badge(badges, R.drawable.ic_check, "Watched", palette.accent, palette.onAccent);
        ImageView saved = badge(badges, R.drawable.ic_bookmark, "My List", 0xcc101113, Color.WHITE);
        ImageView queued = badge(badges, R.drawable.ic_list_video, "Queue", 0xcc101113, Color.WHITE);
        posterFrame.addView(badges, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        ImageView collectionMenu = overlayButton(posterFrame, R.drawable.ic_ellipsis, Gravity.TOP | Gravity.END);
        ImageView play = overlayButton(posterFrame, R.drawable.ic_play, Gravity.BOTTOM | Gravity.END);

        ProgressBar progress = new ProgressBar(parent.getContext(), null, android.R.attr.progressBarStyleHorizontal);
        progress.setIndeterminate(false);
        progress.setMax(100);
        progress.setProgressTintList(ColorStateList.valueOf(palette.accent));
        progress.setProgressBackgroundTintList(ColorStateList.valueOf(0x90ffffff));
        FrameLayout.LayoutParams progressParams = new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(parent, 6), Gravity.BOTTOM);
        posterFrame.addView(progress, progressParams);

        TextView title = new TextView(parent.getContext());
        title.setTextColor(palette.ink);
        title.setTextSize(15);
        title.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        title.setMaxLines(2);
        title.setEllipsize(TextUtils.TruncateAt.END);
        title.setIncludeFontPadding(false);

        TextView meta = new TextView(parent.getContext());
        meta.setTextColor(palette.muted);
        meta.setTextSize(12);
        meta.setMaxLines(2);
        meta.setEllipsize(TextUtils.TruncateAt.END);
        meta.setPadding(0, dp(parent, 3), 0, 0);

        root.addView(posterFrame);
        root.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(meta, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return new Holder(root, posterFrame, poster, fallback, watched, saved, queued, collectionMenu, play, progress, title, meta);
    }

    private static ImageView badge(LinearLayout row, int icon, String label, int fill, int ink) {
        ImageView badge = new ImageView(row.getContext());
        badge.setImageResource(icon);
        badge.setColorFilter(ink);
        badge.setContentDescription(label);
        int inset = dp(row, 4);
        badge.setPadding(inset, inset, inset, inset);
        badge.setBackground(roundedShape(fill, dp(row, 12), Color.TRANSPARENT));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dp(row, 24), dp(row, 24));
        params.setMarginEnd(inset);
        row.addView(badge, params);
        return badge;
    }

    private static ImageView overlayButton(FrameLayout frame, int icon, int gravity) {
        ImageView button = new ImageView(frame.getContext());
        button.setImageResource(icon);
        button.setScaleType(ImageView.ScaleType.CENTER);
        button.setFocusable(true);
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(0x55ffffff),
                roundedShape(0xaa0a0a0c, dp(frame, 24), 0x88ffffff), null));
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(dp(frame, 48), dp(frame, 48), gravity);
        int margin = dp(frame, 9);
        params.setMargins(margin, margin, margin, margin);
        frame.addView(button, params);
        return button;
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Models.MediaItem item = differ.getCurrentList().get(position).item;
        holder.title.setText(item.cardTitle());
        holder.meta.setText(item.posterCaption());
        holder.meta.setVisibility(holder.meta.length() == 0 ? View.GONE : View.VISIBLE);
        holder.posterFrame.landscape = "episode".equals(item.type);
        holder.posterFrame.requestLayout();
        int progress = item.progressPercent();
        holder.progress.setProgress(progress);
        holder.progress.setVisibility(progress > 0 ? View.VISIBLE : View.GONE);
        boolean collection = "collection".equals(item.type);
        holder.watched.setVisibility(progress == 0 && item.viewCount != null && item.viewCount > 0 ? View.VISIBLE : View.GONE);
        holder.saved.setVisibility(item.inMyList ? View.VISIBLE : View.GONE);
        holder.queued.setVisibility(item.inPlayQueue ? View.VISIBLE : View.GONE);
        holder.play.setVisibility(item.canPlay() ? View.VISIBLE : View.GONE);
        holder.play.setContentDescription((progress > 0 ? "Resume " : "Play ") + item.displayTitle());
        holder.play.setOnClickListener(v -> {
            int selected = holder.getBindingAdapterPosition();
            if (selected != RecyclerView.NO_POSITION) listener.onPlay(itemAt(selected));
        });
        boolean collectionActions = collection && !item.smart;
        holder.collectionMenu.setVisibility(collectionActions ? View.VISIBLE : View.GONE);
        holder.collectionMenu.setContentDescription("Actions for " + item.displayTitle());
        holder.collectionMenu.setOnClickListener(collectionActions ? view -> {
            int selected = holder.getBindingAdapterPosition();
            if (selected != RecyclerView.NO_POSITION) {
                listener.onCollectionActions(view, differ.getCurrentList().get(selected).item);
            }
        } : null);
        if (collectionActions) {
            holder.collectionMenu.bringToFront();
        }
        String fallback = item.title == null || item.title.trim().isEmpty()
                ? "?"
                : item.title.trim().substring(0, 1).toUpperCase(Locale.getDefault());
        holder.fallback.setText(fallback);
        imageLoader.clear(holder.poster);
        holder.fallback.setVisibility(View.VISIBLE);
        if (item.posterUrl != null && !item.posterUrl.isEmpty()) {
            imageLoader.load(item.posterUrl, holder.poster);
        }
        holder.root.setOnClickListener(view -> {
            int selected = holder.getBindingAdapterPosition();
            if (selected != RecyclerView.NO_POSITION) {
                listener.onItemSelected(differ.getCurrentList().get(selected).item);
            }
        });
    }

    @Override
    public void onViewRecycled(@NonNull Holder holder) {
        imageLoader.clear(holder.poster);
        holder.root.setOnClickListener(null);
        holder.collectionMenu.setOnClickListener(null);
        holder.play.setOnClickListener(null);
        super.onViewRecycled(holder);
    }

    @Override
    public int getItemCount() {
        return differ.getCurrentList().size();
    }

    private static final class PosterFrame extends FrameLayout {
        boolean landscape;
        PosterFrame(android.content.Context context) {
            super(context);
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int width = MeasureSpec.getSize(widthMeasureSpec);
            int height = Math.max(1, landscape ? width * 9 / 16 : width * 3 / 2);
            super.onMeasure(widthMeasureSpec, MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY));
        }
    }

    private static final class Row {
        final Models.MediaItem item;
        final String identity;
        final String signature;

        Row(Models.MediaItem item) {
            this.item = item;
            identity = item.ratingKey != null
                    ? "rating:" + item.ratingKey
                    : "fallback:" + Objects.toString(item.key, "") + ":" + Objects.toString(item.type, "")
                    + ":" + Objects.toString(item.title, "");
            signature = item.cardTitle() + "\n"
                    + item.metaLine() + "\n"
                    + Objects.toString(item.posterUrl, "") + "\n"
                    + Objects.toString(item.type, "") + "\n"
                    + item.smart + "\n"
                    + item.progressPercent() + "\n"
                    + item.viewCount + "\n"
                    + item.canPlay() + "\n"
                    + item.inMyList + "\n"
                    + item.inPlayQueue;
        }
    }

    static final class Holder extends RecyclerView.ViewHolder {
        final LinearLayout root;
        final PosterFrame posterFrame;
        final ImageView poster;
        final TextView fallback;
        final ImageView watched;
        final ImageView saved;
        final ImageView queued;
        final ImageView collectionMenu;
        final ImageView play;
        final ProgressBar progress;
        final TextView title;
        final TextView meta;

        Holder(LinearLayout root, PosterFrame posterFrame, ImageView poster, TextView fallback,
               ImageView watched, ImageView saved, ImageView queued, ImageView collectionMenu,
               ImageView play, ProgressBar progress, TextView title, TextView meta) {
            super(root);
            this.root = root;
            this.posterFrame = posterFrame;
            this.poster = poster;
            this.fallback = fallback;
            this.watched = watched;
            this.saved = saved;
            this.queued = queued;
            this.play = play;
            this.collectionMenu = collectionMenu;
            this.progress = progress;
            this.title = title;
            this.meta = meta;
        }
    }

    private static int dp(View view, int value) {
        return Math.round(value * view.getResources().getDisplayMetrics().density);
    }

    private static GradientDrawable roundedShape(int fill, int radius, int stroke) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(fill);
        shape.setCornerRadius(radius);
        if (Color.alpha(stroke) > 0) {
            shape.setStroke(1, stroke);
        }
        return shape;
    }
}
