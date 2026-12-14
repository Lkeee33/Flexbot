package com.amazon.rabbit.android.keyforbusiness.lockbox.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.keyforbusiness.lockbox.R;

/* JADX INFO: loaded from: classes7.dex */
public final class ViewCircularProgressBinding implements ViewBinding {

    @NonNull
    public final ImageView circularProgressBar;

    @NonNull
    public final MeridianText circularProgressCenterText;

    @NonNull
    public final ImageView circularProgressIcon;

    @NonNull
    public final MeridianText circularProgressIconText;

    @NonNull
    public final Space circularProgressSpacer;

    @NonNull
    private final View rootView;

    private ViewCircularProgressBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull ImageView imageView2, @NonNull MeridianText meridianText2, @NonNull Space space) {
        this.rootView = view;
        this.circularProgressBar = imageView;
        this.circularProgressCenterText = meridianText;
        this.circularProgressIcon = imageView2;
        this.circularProgressIconText = meridianText2;
        this.circularProgressSpacer = space;
    }

    @NonNull
    public static ViewCircularProgressBinding bind(@NonNull View view) {
        int i2 = R.id.circularProgressBar;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.circularProgressCenterText;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.circularProgressIcon;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView2 != null) {
                    i2 = R.id.circularProgressIconText;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        i2 = R.id.circularProgressSpacer;
                        Space space = (Space) ViewBindings.findChildViewById(view, i2);
                        if (space != null) {
                            return new ViewCircularProgressBinding(view, imageView, meridianText, imageView2, meridianText2, space);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewCircularProgressBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_circular_progress, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
