package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewDisplayActionableTextBinding implements ViewBinding {

    @NonNull
    public final MeridianText displayActionableTextBody;

    @NonNull
    public final FrameLayout displayActionableTextButtonLayout;

    @NonNull
    public final MeridianText displayActionableTextHeader;

    @NonNull
    public final ScrollView displayActionableTextScrollView;

    @NonNull
    private final View rootView;

    private ViewDisplayActionableTextBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull FrameLayout frameLayout, @NonNull MeridianText meridianText2, @NonNull ScrollView scrollView) {
        this.rootView = view;
        this.displayActionableTextBody = meridianText;
        this.displayActionableTextButtonLayout = frameLayout;
        this.displayActionableTextHeader = meridianText2;
        this.displayActionableTextScrollView = scrollView;
    }

    @NonNull
    public static ViewDisplayActionableTextBinding bind(@NonNull View view) {
        int i2 = R.id.display_actionable_text_body;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.display_actionable_text_button_layout;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout != null) {
                i2 = R.id.display_actionable_text_header;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    i2 = R.id.display_actionable_text_scroll_view;
                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i2);
                    if (scrollView != null) {
                        return new ViewDisplayActionableTextBinding(view, meridianText, frameLayout, meridianText2, scrollView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewDisplayActionableTextBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_display_actionable_text, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
