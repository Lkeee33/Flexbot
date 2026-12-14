package com.amazon.rabbit.android.guidance.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.guidance.R;

/* JADX INFO: loaded from: classes5.dex */
public final class ViewShowItineraryOverviewStopListBinding implements ViewBinding {

    @NonNull
    public final ImageView divider;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianText stopTypeCount;

    @NonNull
    public final LinearLayout stopTypeList;

    @NonNull
    public final MeridianText stopTypeName;

    private ViewShowItineraryOverviewStopListBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.divider = imageView;
        this.stopTypeCount = meridianText;
        this.stopTypeList = linearLayout2;
        this.stopTypeName = meridianText2;
    }

    @NonNull
    public static ViewShowItineraryOverviewStopListBinding bind(@NonNull View view) {
        int i2 = R.id.divider;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.stop_type_count;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i2 = R.id.stop_type_name;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new ViewShowItineraryOverviewStopListBinding(linearLayout, imageView, meridianText, linearLayout, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewShowItineraryOverviewStopListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewShowItineraryOverviewStopListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_show_itinerary_overview_stop_list, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
