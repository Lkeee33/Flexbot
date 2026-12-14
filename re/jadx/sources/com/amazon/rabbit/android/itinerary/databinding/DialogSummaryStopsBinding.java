package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogSummaryStopsBinding implements ViewBinding {

    @NonNull
    public final MeridianDivider divider;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ListView summaryStopsDialogList;

    @NonNull
    public final LinearLayout summaryStopsTitleLayout;

    @NonNull
    public final MeridianText summaryTitleTextView;

    private DialogSummaryStopsBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianDivider meridianDivider, @NonNull ListView listView, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText) {
        this.rootView = linearLayout;
        this.divider = meridianDivider;
        this.summaryStopsDialogList = listView;
        this.summaryStopsTitleLayout = linearLayout2;
        this.summaryTitleTextView = meridianText;
    }

    @NonNull
    public static DialogSummaryStopsBinding bind(@NonNull View view) {
        int i2 = R.id.divider;
        MeridianDivider meridianDivider = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
        if (meridianDivider != null) {
            i2 = R.id.summary_stops_dialog_list;
            ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
            if (listView != null) {
                i2 = R.id.summary_stops_title_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    i2 = R.id.summary_title_textView;
                    MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText != null) {
                        return new DialogSummaryStopsBinding((LinearLayout) view, meridianDivider, listView, linearLayout, meridianText);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogSummaryStopsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSummaryStopsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_summary_stops, viewGroup, false);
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
