package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ModalBodyTextItemRowViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText modalBodyTextItemHeaderText;

    @NonNull
    public final ImageView modalBodyTextItemImage;

    @NonNull
    public final MeridianText modalBodyTextItemText;

    @NonNull
    private final RelativeLayout rootView;

    private ModalBodyTextItemRowViewBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull ImageView imageView, @NonNull MeridianText meridianText2) {
        this.rootView = relativeLayout;
        this.modalBodyTextItemHeaderText = meridianText;
        this.modalBodyTextItemImage = imageView;
        this.modalBodyTextItemText = meridianText2;
    }

    @NonNull
    public static ModalBodyTextItemRowViewBinding bind(@NonNull View view) {
        int i2 = R.id.modal_body_text_item_header_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.modal_body_text_item_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.modal_body_text_item_text;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new ModalBodyTextItemRowViewBinding((RelativeLayout) view, meridianText, imageView, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ModalBodyTextItemRowViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ModalBodyTextItemRowViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.modal_body_text_item_row_view, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
