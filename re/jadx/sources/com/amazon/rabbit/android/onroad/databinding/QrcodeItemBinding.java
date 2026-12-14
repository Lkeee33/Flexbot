package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class QrcodeItemBinding implements ViewBinding {

    @NonNull
    public final ImageView qrcodeImage;

    @NonNull
    public final RelativeLayout qrcodeImageholder;

    @NonNull
    public final MeridianText qrcodeNumber;

    @NonNull
    private final RelativeLayout rootView;

    private QrcodeItemBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout2, @NonNull MeridianText meridianText) {
        this.rootView = relativeLayout;
        this.qrcodeImage = imageView;
        this.qrcodeImageholder = relativeLayout2;
        this.qrcodeNumber = meridianText;
    }

    @NonNull
    public static QrcodeItemBinding bind(@NonNull View view) {
        int i2 = R.id.qrcode_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            int i3 = R.id.qrcode_number;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i3);
            if (meridianText != null) {
                return new QrcodeItemBinding(relativeLayout, imageView, relativeLayout, meridianText);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static QrcodeItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static QrcodeItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.qrcode_item, viewGroup, false);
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
