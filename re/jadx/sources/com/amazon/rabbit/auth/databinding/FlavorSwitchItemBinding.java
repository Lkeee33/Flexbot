package com.amazon.rabbit.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.auth.R;

/* JADX INFO: loaded from: classes14.dex */
public final class FlavorSwitchItemBinding implements ViewBinding {

    @NonNull
    private final CheckedTextView rootView;

    private FlavorSwitchItemBinding(@NonNull CheckedTextView checkedTextView) {
        this.rootView = checkedTextView;
    }

    @NonNull
    public static FlavorSwitchItemBinding bind(@NonNull View view) {
        if (view != null) {
            return new FlavorSwitchItemBinding((CheckedTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static FlavorSwitchItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlavorSwitchItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.flavor_switch_item, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public CheckedTextView getRoot() {
        return this.rootView;
    }
}
