package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewBreaksReminderBinding implements ViewBinding {

    @NonNull
    public final ImageView breaksHeaderImage;

    @NonNull
    public final MeridianText breaksHeaderText;

    @NonNull
    public final MeridianText breaksReminderText;

    @NonNull
    private final View rootView;

    private ViewBreaksReminderBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.breaksHeaderImage = imageView;
        this.breaksHeaderText = meridianText;
        this.breaksReminderText = meridianText2;
    }

    @NonNull
    public static ViewBreaksReminderBinding bind(@NonNull View view) {
        int i2 = R.id.breaks_header_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.breaks_header_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.breaks_reminder_text;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new ViewBreaksReminderBinding(view, imageView, meridianText, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewBreaksReminderBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_breaks_reminder, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
