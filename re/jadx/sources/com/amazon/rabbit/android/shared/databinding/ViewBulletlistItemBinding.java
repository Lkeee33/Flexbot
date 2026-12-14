package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewBulletlistItemBinding implements ViewBinding {

    @NonNull
    public final MeridianText bulletIcon;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText text;

    private ViewBulletlistItemBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.bulletIcon = meridianText;
        this.text = meridianText2;
    }

    @NonNull
    public static ViewBulletlistItemBinding bind(@NonNull View view) {
        int i2 = R.id.bullet_icon;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.text;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new ViewBulletlistItemBinding((LinearLayout) view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewBulletlistItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewBulletlistItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_bulletlist_item, viewGroup, false);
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
