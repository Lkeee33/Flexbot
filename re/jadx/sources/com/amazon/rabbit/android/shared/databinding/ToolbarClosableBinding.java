package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ToolbarClosableBinding implements ViewBinding {

    @NonNull
    public final ImageButton dialogCloseButton;

    @NonNull
    public final TextView dialogTitle;

    @NonNull
    public final Space dialogTitleStartOffset;

    @NonNull
    private final View rootView;

    private ToolbarClosableBinding(@NonNull View view, @NonNull ImageButton imageButton, @NonNull TextView textView, @NonNull Space space) {
        this.rootView = view;
        this.dialogCloseButton = imageButton;
        this.dialogTitle = textView;
        this.dialogTitleStartOffset = space;
    }

    @NonNull
    public static ToolbarClosableBinding bind(@NonNull View view) {
        int i2 = R.id.dialog_close_button;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i2);
        if (imageButton != null) {
            i2 = R.id.dialog_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.dialog_title_start_offset;
                Space space = (Space) ViewBindings.findChildViewById(view, i2);
                if (space != null) {
                    return new ToolbarClosableBinding(view, imageButton, textView, space);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ToolbarClosableBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.toolbar_closable, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
