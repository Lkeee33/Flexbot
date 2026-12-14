package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class RabbitTabBinding implements ViewBinding {

    @NonNull
    public final Button rabbitTabButton;

    @NonNull
    public final LinearLayout rabbitTabLayout;

    @NonNull
    private final LinearLayout rootView;

    private RabbitTabBinding(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.rabbitTabButton = button;
        this.rabbitTabLayout = linearLayout2;
    }

    @NonNull
    public static RabbitTabBinding bind(@NonNull View view) {
        int i2 = R.id.rabbit_tab_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new RabbitTabBinding(linearLayout, button, linearLayout);
    }

    @NonNull
    public static RabbitTabBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RabbitTabBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.rabbit_tab, viewGroup, false);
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
