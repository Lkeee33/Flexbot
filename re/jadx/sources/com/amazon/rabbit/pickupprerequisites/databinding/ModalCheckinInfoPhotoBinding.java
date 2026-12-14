package com.amazon.rabbit.pickupprerequisites.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.pickupprerequisites.R;

/* JADX INFO: loaded from: classes16.dex */
public final class ModalCheckinInfoPhotoBinding implements ViewBinding {

    @NonNull
    public final MeridianText checkinInfoModalCaption;

    @NonNull
    public final ImageView checkinInfoModalImage;

    @NonNull
    private final LinearLayout rootView;

    private ModalCheckinInfoPhotoBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull ImageView imageView) {
        this.rootView = linearLayout;
        this.checkinInfoModalCaption = meridianText;
        this.checkinInfoModalImage = imageView;
    }

    @NonNull
    public static ModalCheckinInfoPhotoBinding bind(@NonNull View view) {
        int i2 = R.id.checkin_info_modal_caption;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.checkin_info_modal_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                return new ModalCheckinInfoPhotoBinding((LinearLayout) view, meridianText, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ModalCheckinInfoPhotoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ModalCheckinInfoPhotoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.modal_checkin_info_photo, viewGroup, false);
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
