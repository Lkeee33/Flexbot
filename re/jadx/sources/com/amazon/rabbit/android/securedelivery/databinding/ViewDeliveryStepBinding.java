package com.amazon.rabbit.android.securedelivery.databinding;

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
import com.amazon.rabbit.android.securedelivery.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewDeliveryStepBinding implements ViewBinding {

    @NonNull
    public final TextView deliveryStepIndex;

    @NonNull
    public final LinearLayout deliveryStepPrefix;

    @NonNull
    public final ImageView deliveryStepTickMark;

    @NonNull
    public final TextView deliveryStepTitle;

    @NonNull
    public final LinearLayout deliveryStepViewContainer;

    @NonNull
    private final LinearLayout rootView;

    private ViewDeliveryStepBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.deliveryStepIndex = textView;
        this.deliveryStepPrefix = linearLayout2;
        this.deliveryStepTickMark = imageView;
        this.deliveryStepTitle = textView2;
        this.deliveryStepViewContainer = linearLayout3;
    }

    @NonNull
    public static ViewDeliveryStepBinding bind(@NonNull View view) {
        int i2 = R.id.delivery_step_index;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.delivery_step_prefix;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.delivery_step_tick_mark;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.delivery_step_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        LinearLayout linearLayout2 = (LinearLayout) view;
                        return new ViewDeliveryStepBinding(linearLayout2, textView, linearLayout, imageView, textView2, linearLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewDeliveryStepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewDeliveryStepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_delivery_step, viewGroup, false);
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
