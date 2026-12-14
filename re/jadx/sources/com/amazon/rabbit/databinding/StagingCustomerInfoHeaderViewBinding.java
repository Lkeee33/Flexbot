package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class StagingCustomerInfoHeaderViewBinding implements ViewBinding {

    @NonNull
    public final TextView customerInfoHeaderViewCustomerName;

    @NonNull
    public final ImageView customerInfoHeaderViewDisplayIcon;

    @NonNull
    public final TextView customerInfoHeaderViewNumber;

    @NonNull
    public final TextView customerInfoHeaderViewOrderNumber;

    @NonNull
    private final LinearLayout rootView;

    private StagingCustomerInfoHeaderViewBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.customerInfoHeaderViewCustomerName = textView;
        this.customerInfoHeaderViewDisplayIcon = imageView;
        this.customerInfoHeaderViewNumber = textView2;
        this.customerInfoHeaderViewOrderNumber = textView3;
    }

    @NonNull
    public static StagingCustomerInfoHeaderViewBinding bind(@NonNull View view) {
        int i2 = R.id.customer_info_header_view_customer_name;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.customer_info_header_view_display_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.customer_info_header_view_number;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.customer_info_header_view_order_number;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView3 != null) {
                        return new StagingCustomerInfoHeaderViewBinding((LinearLayout) view, textView, imageView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static StagingCustomerInfoHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static StagingCustomerInfoHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.staging_customer_info_header_view, viewGroup, false);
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
