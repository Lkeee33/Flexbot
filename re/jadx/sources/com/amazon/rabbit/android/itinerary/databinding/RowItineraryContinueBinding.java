package com.amazon.rabbit.android.itinerary.databinding;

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
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class RowItineraryContinueBinding implements ViewBinding {

    @NonNull
    public final ImageView itineraryContinueDashlineImage;

    @NonNull
    public final MeridianText itineraryContinueText;

    @NonNull
    public final ImageView itineraryReferenceStopMarker;

    @NonNull
    public final RelativeLayout itineraryRowImage;

    @NonNull
    private final RelativeLayout rootView;

    private RowItineraryContinueBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull ImageView imageView2, @NonNull RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.itineraryContinueDashlineImage = imageView;
        this.itineraryContinueText = meridianText;
        this.itineraryReferenceStopMarker = imageView2;
        this.itineraryRowImage = relativeLayout2;
    }

    @NonNull
    public static RowItineraryContinueBinding bind(@NonNull View view) {
        int i2 = R.id.itinerary_continue_dashline_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.itinerary_continue_text;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.itinerary_reference_stop_marker;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView2 != null) {
                    i2 = R.id.itinerary_row_image;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                    if (relativeLayout != null) {
                        return new RowItineraryContinueBinding((RelativeLayout) view, imageView, meridianText, imageView2, relativeLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowItineraryContinueBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowItineraryContinueBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_itinerary_continue, viewGroup, false);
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
