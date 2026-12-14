package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ScanGroupRowBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final MeridianText scanGroupRowCustomerName;

    @NonNull
    public final MeridianText scanGroupRowOrderNumber;

    private ScanGroupRowBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = relativeLayout;
        this.scanGroupRowCustomerName = meridianText;
        this.scanGroupRowOrderNumber = meridianText2;
    }

    @NonNull
    public static ScanGroupRowBinding bind(@NonNull View view) {
        int i2 = R.id.scan_group_row_customer_name;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.scan_group_row_order_number;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new ScanGroupRowBinding((RelativeLayout) view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ScanGroupRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScanGroupRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scan_group_row, viewGroup, false);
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
