package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.androidPokedexLibrary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class VideoViewLayoutBinding implements ViewBinding {

    @NonNull
    public final ImageView image1;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final RelativeLayout videoLayout;

    @NonNull
    public final VideoView videoView;

    private VideoViewLayoutBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout2, @NonNull VideoView videoView) {
        this.rootView = relativeLayout;
        this.image1 = imageView;
        this.videoLayout = relativeLayout2;
        this.videoView = videoView;
    }

    @NonNull
    public static VideoViewLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.image1;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            int i3 = R.id.videoView;
            VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i3);
            if (videoView != null) {
                return new VideoViewLayoutBinding(relativeLayout, imageView, relativeLayout, videoView);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static VideoViewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VideoViewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.video_view_layout, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
