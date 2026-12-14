package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ScanContainerRowBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView scanContainerCount;

    @NonNull
    public final MeridianText scanContainerIdLabel;

    @NonNull
    public final LinearLayout scanContainerRowLayout;

    @NonNull
    public final MeridianText scanContainerText;

    private ScanContainerRowBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.scanContainerCount = textView;
        this.scanContainerIdLabel = meridianText;
        this.scanContainerRowLayout = linearLayout2;
        this.scanContainerText = meridianText2;
    }

    @NonNull
    public static ScanContainerRowBinding bind(@NonNull View view) {
        int i2 = R.id.scan_container_count;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.scan_container_id_label;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i2 = R.id.scan_container_text;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new ScanContainerRowBinding(linearLayout, textView, meridianText, linearLayout, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ScanContainerRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScanContainerRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_container_row, viewGroup, false);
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
