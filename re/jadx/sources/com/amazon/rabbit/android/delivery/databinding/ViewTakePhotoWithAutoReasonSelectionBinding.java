package com.amazon.rabbit.android.delivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.delivery.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewTakePhotoWithAutoReasonSelectionBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final FrameLayout takePhotoWithAutoReasonSelectionContainer;

    private ViewTakePhotoWithAutoReasonSelectionBinding(@NonNull View view, @NonNull FrameLayout frameLayout) {
        this.rootView = view;
        this.takePhotoWithAutoReasonSelectionContainer = frameLayout;
    }

    @NonNull
    public static ViewTakePhotoWithAutoReasonSelectionBinding bind(@NonNull View view) {
        int i2 = R.id.take_photo_with_auto_reason_selection_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            return new ViewTakePhotoWithAutoReasonSelectionBinding(view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewTakePhotoWithAutoReasonSelectionBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_take_photo_with_auto_reason_selection, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
