package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class SecureDeliveryAccessInstructionsLayoutBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView secureDeliveryAccessInstructionsImage;

    @NonNull
    public final TextView secureDeliveryAccessInstructionsText;

    @NonNull
    public final TextView secureDeliveryAccessInstructionsTitle;

    @NonNull
    public final VideoView secureDeliveryAccessInstructionsVideo;

    @NonNull
    public final ConstraintLayout secureDeliveryAccessInstructionsVideoLayout;

    private SecureDeliveryAccessInstructionsLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull VideoView videoView, @NonNull ConstraintLayout constraintLayout) {
        this.rootView = linearLayout;
        this.secureDeliveryAccessInstructionsImage = imageView;
        this.secureDeliveryAccessInstructionsText = textView;
        this.secureDeliveryAccessInstructionsTitle = textView2;
        this.secureDeliveryAccessInstructionsVideo = videoView;
        this.secureDeliveryAccessInstructionsVideoLayout = constraintLayout;
    }

    @NonNull
    public static SecureDeliveryAccessInstructionsLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.secure_delivery_access_instructions_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.secure_delivery_access_instructions_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.secure_delivery_access_instructions_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.secure_delivery_access_instructions_video;
                    VideoView videoView = (VideoView) ViewBindings.findChildViewById(view, i2);
                    if (videoView != null) {
                        i2 = R.id.secure_delivery_access_instructions_video_layout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                        if (constraintLayout != null) {
                            return new SecureDeliveryAccessInstructionsLayoutBinding((LinearLayout) view, imageView, textView, textView2, videoView, constraintLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static SecureDeliveryAccessInstructionsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SecureDeliveryAccessInstructionsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.secure_delivery_access_instructions_layout, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
