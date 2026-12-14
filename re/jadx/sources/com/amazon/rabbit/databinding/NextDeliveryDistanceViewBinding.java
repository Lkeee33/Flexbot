package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class NextDeliveryDistanceViewBinding implements ViewBinding {

    @NonNull
    public final TextView nextDeliveryDistanceText;

    @NonNull
    private final View rootView;

    private NextDeliveryDistanceViewBinding(@NonNull View view, @NonNull TextView textView) {
        this.rootView = view;
        this.nextDeliveryDistanceText = textView;
    }

    @NonNull
    public static NextDeliveryDistanceViewBinding bind(@NonNull View view) {
        int i2 = R.id.next_delivery_distance_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            return new NextDeliveryDistanceViewBinding(view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static NextDeliveryDistanceViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.next_delivery_distance_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
