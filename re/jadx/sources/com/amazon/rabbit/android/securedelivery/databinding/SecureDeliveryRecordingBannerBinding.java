package com.amazon.rabbit.android.securedelivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.securedelivery.R;

/* JADX INFO: loaded from: classes11.dex */
public final class SecureDeliveryRecordingBannerBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView secureDeliveryRecordingBanner;

    private SecureDeliveryRecordingBannerBinding(@NonNull View view, @NonNull TextView textView) {
        this.rootView = view;
        this.secureDeliveryRecordingBanner = textView;
    }

    @NonNull
    public static SecureDeliveryRecordingBannerBinding bind(@NonNull View view) {
        int i2 = R.id.secure_delivery_recording_banner;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            return new SecureDeliveryRecordingBannerBinding(view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static SecureDeliveryRecordingBannerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.secure_delivery_recording_banner, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
