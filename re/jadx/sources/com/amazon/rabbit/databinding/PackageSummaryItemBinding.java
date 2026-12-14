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
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class PackageSummaryItemBinding implements ViewBinding {

    @NonNull
    public final LinearLayout detailDrawerPackageContainerLayout;

    @NonNull
    public final TextView packageBoxAttributes;

    @NonNull
    public final ImageView packageContainerIcon;

    @NonNull
    public final MeridianText packageCustomerName;

    @NonNull
    public final LinearLayout packageCustomerNameContainer;

    @NonNull
    public final MeridianText packageRowIdLayoutText;

    @NonNull
    private final LinearLayout rootView;

    private PackageSummaryItemBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout3, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.detailDrawerPackageContainerLayout = linearLayout2;
        this.packageBoxAttributes = textView;
        this.packageContainerIcon = imageView;
        this.packageCustomerName = meridianText;
        this.packageCustomerNameContainer = linearLayout3;
        this.packageRowIdLayoutText = meridianText2;
    }

    @NonNull
    public static PackageSummaryItemBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.package_box_attributes;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.package_container_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.package_customer_name;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.package_customer_name_container;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout2 != null) {
                        i2 = R.id.package_row_id_layout_text;
                        MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText2 != null) {
                            return new PackageSummaryItemBinding(linearLayout, linearLayout, textView, imageView, meridianText, linearLayout2, meridianText2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static PackageSummaryItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageSummaryItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.package_summary_item, viewGroup, false);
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
