package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rds.list.item.RDSCustomListItemContent;

/* JADX INFO: loaded from: classes26.dex */
public final class RowPlainTextCustomBinding implements ViewBinding {

    @NonNull
    private final RDSCustomListItemContent rootView;

    @NonNull
    public final MeridianText text;

    private RowPlainTextCustomBinding(@NonNull RDSCustomListItemContent rDSCustomListItemContent, @NonNull MeridianText meridianText) {
        this.rootView = rDSCustomListItemContent;
        this.text = meridianText;
    }

    @NonNull
    public static RowPlainTextCustomBinding bind(@NonNull View view) {
        int i2 = R.id.text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new RowPlainTextCustomBinding((RDSCustomListItemContent) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowPlainTextCustomBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowPlainTextCustomBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_plain_text_custom, viewGroup, false);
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
