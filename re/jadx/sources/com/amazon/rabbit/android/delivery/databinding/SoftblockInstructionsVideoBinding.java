package com.amazon.rabbit.android.delivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.delivery.R;

/* JADX INFO: loaded from: classes4.dex */
public final class SoftblockInstructionsVideoBinding implements ViewBinding {

    @NonNull
    private final VideoView rootView;

    @NonNull
    public final VideoView softblockDialogVideo;

    private SoftblockInstructionsVideoBinding(@NonNull VideoView videoView, @NonNull VideoView videoView2) {
        this.rootView = videoView;
        this.softblockDialogVideo = videoView2;
    }

    @NonNull
    public static SoftblockInstructionsVideoBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        VideoView videoView = (VideoView) view;
        return new SoftblockInstructionsVideoBinding(videoView, videoView);
    }

    @NonNull
    public static SoftblockInstructionsVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SoftblockInstructionsVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.softblock_instructions_video, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public VideoView getRoot() {
        return this.rootView;
    }
}
