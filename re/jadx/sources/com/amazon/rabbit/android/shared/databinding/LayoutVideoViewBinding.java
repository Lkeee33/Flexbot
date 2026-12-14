package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class LayoutVideoViewBinding implements ViewBinding {

    @NonNull
    public final VideoView modalVideo;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView videoPlaceholder;

    @NonNull
    public final FrameLayout videoViewMediaWrapper;

    @NonNull
    public final Button videoViewPlayButton;

    @NonNull
    public final ConstraintLayout videoWrapperLayout;

    private LayoutVideoViewBinding(@NonNull View view, @NonNull VideoView videoView, @NonNull TextView textView, @NonNull FrameLayout frameLayout, @NonNull Button button, @NonNull ConstraintLayout constraintLayout) {
        this.rootView = view;
        this.modalVideo = videoView;
        this.videoPlaceholder = textView;
        this.videoViewMediaWrapper = frameLayout;
        this.videoViewPlayButton = button;
        this.videoWrapperLayout = constraintLayout;
    }

    @NonNull
    public static LayoutVideoViewBinding bind(@NonNull View view) {
        int i2 = R.id.modal_video;
        VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i2);
        if (videoView != null) {
            i2 = R.id.video_placeholder;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.video_view_media_wrapper;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                if (frameLayout != null) {
                    i2 = R.id.video_view_play_button;
                    Button button = (Button) ViewBindings.findChildViewById(view, i2);
                    if (button != null) {
                        i2 = R.id.video_wrapper_layout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                        if (constraintLayout != null) {
                            return new LayoutVideoViewBinding(view, videoView, textView, frameLayout, button, constraintLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static LayoutVideoViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.layout_video_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
