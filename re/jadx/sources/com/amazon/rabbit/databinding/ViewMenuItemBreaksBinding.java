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
public final class ViewMenuItemBreaksBinding implements ViewBinding {

    @NonNull
    public final LinearLayout breaksMenuLayout;

    @NonNull
    public final MeridianText breaksMenuText;

    @NonNull
    public final TextView menuBreaksOverdue;

    @NonNull
    private final LinearLayout rootView;

    private ViewMenuItemBreaksBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.breaksMenuLayout = linearLayout2;
        this.breaksMenuText = meridianText;
        this.menuBreaksOverdue = textView;
    }

    @NonNull
    public static ViewMenuItemBreaksBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.breaks_menu_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.menu_breaks_overdue;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                return new ViewMenuItemBreaksBinding(linearLayout, linearLayout, meridianText, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewMenuItemBreaksBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewMenuItemBreaksBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_menu_item_breaks, viewGroup, false);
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
