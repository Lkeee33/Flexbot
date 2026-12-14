package com.amazon.rabbit.android.breaks.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.breaks.R;
import com.amazon.rds.list.item.RDSCustomListItemContent;

/* JADX INFO: loaded from: classes28.dex */
public final class RowPlannedBreaksBinding implements ViewBinding {

    @NonNull
    public final MeridianText plannedBreakRowBreakDetails;

    @NonNull
    public final MeridianText plannedBreakRowBreakTime;

    @NonNull
    public final ImageView plannedBreakRowImage;

    @NonNull
    private final RDSCustomListItemContent rootView;

    private RowPlannedBreaksBinding(@NonNull RDSCustomListItemContent rDSCustomListItemContent, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull ImageView imageView) {
        this.rootView = rDSCustomListItemContent;
        this.plannedBreakRowBreakDetails = meridianText;
        this.plannedBreakRowBreakTime = meridianText2;
        this.plannedBreakRowImage = imageView;
    }

    @NonNull
    public static RowPlannedBreaksBinding bind(@NonNull View view) {
        int i2 = R.id.planned_break_row_break_details;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.planned_break_row_break_time;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.planned_break_row_image;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    return new RowPlannedBreaksBinding((RDSCustomListItemContent) view, meridianText, meridianText2, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowPlannedBreaksBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowPlannedBreaksBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_planned_breaks, viewGroup, false);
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
