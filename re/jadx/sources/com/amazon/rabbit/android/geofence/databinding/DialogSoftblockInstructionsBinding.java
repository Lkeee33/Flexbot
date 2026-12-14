package com.amazon.rabbit.android.geofence.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.geofence.R;

/* JADX INFO: loaded from: classes5.dex */
public final class DialogSoftblockInstructionsBinding implements ViewBinding {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final VideoView softblockDialogVideo;

    private DialogSoftblockInstructionsBinding(@NonNull FrameLayout frameLayout, @NonNull VideoView videoView) {
        this.rootView = frameLayout;
        this.softblockDialogVideo = videoView;
    }

    @NonNull
    public static DialogSoftblockInstructionsBinding bind(@NonNull View view) {
        int i2 = R.id.softblock_dialog_video;
        VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i2);
        if (videoView != null) {
            return new DialogSoftblockInstructionsBinding((FrameLayout) view, videoView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogSoftblockInstructionsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSoftblockInstructionsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_softblock_instructions, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
