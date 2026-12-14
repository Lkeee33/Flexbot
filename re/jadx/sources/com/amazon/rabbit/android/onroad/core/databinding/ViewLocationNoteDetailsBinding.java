package com.amazon.rabbit.android.onroad.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rabbit.android.shared.view.TwoLineDisplayView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewLocationNoteDetailsBinding implements ViewBinding {

    @NonNull
    public final TwoLineDisplayView friendlyDirections;

    @NonNull
    private final View rootView;

    private ViewLocationNoteDetailsBinding(@NonNull View view, @NonNull TwoLineDisplayView twoLineDisplayView) {
        this.rootView = view;
        this.friendlyDirections = twoLineDisplayView;
    }

    @NonNull
    public static ViewLocationNoteDetailsBinding bind(@NonNull View view) {
        int i2 = R.id.friendly_directions;
        TwoLineDisplayView twoLineDisplayView = (TwoLineDisplayView) ViewBindings.findChildViewById(view, i2);
        if (twoLineDisplayView != null) {
            return new ViewLocationNoteDetailsBinding(view, twoLineDisplayView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewLocationNoteDetailsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_location_note_details, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
