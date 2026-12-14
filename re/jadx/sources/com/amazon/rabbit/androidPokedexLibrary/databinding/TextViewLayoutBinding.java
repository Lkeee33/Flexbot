package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.androidPokedexLibrary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class TextViewLayoutBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText textView;

    private TextViewLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.textView = meridianText;
    }

    @NonNull
    public static TextViewLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.textView;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new TextViewLayoutBinding((LinearLayout) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static TextViewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TextViewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.text_view_layout, viewGroup, false);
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
