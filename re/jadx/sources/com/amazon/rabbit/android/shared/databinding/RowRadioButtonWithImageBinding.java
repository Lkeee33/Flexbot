package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.radiobutton.MeridianRadioButton;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rds.list.item.RDSCustomListItemContent;

/* JADX INFO: loaded from: classes11.dex */
public final class RowRadioButtonWithImageBinding implements ViewBinding {

    @NonNull
    public final ImageView image;

    @NonNull
    public final MeridianRadioButton radioButton;

    @NonNull
    private final RDSCustomListItemContent rootView;

    private RowRadioButtonWithImageBinding(@NonNull RDSCustomListItemContent rDSCustomListItemContent, @NonNull ImageView imageView, @NonNull MeridianRadioButton meridianRadioButton) {
        this.rootView = rDSCustomListItemContent;
        this.image = imageView;
        this.radioButton = meridianRadioButton;
    }

    @NonNull
    public static RowRadioButtonWithImageBinding bind(@NonNull View view) {
        int i2 = R.id.image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.radio_button;
            MeridianRadioButton meridianRadioButton = (MeridianRadioButton) ViewBindings.findChildViewById(view, i2);
            if (meridianRadioButton != null) {
                return new RowRadioButtonWithImageBinding((RDSCustomListItemContent) view, imageView, meridianRadioButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowRadioButtonWithImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowRadioButtonWithImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_radio_button_with_image, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSCustomListItemContent getRoot() {
        return this.rootView;
    }
}
