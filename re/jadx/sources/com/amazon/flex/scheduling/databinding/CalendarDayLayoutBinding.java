package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;

/* JADX INFO: loaded from: classes23.dex */
public final class CalendarDayLayoutBinding implements ViewBinding {

    @NonNull
    public final MeridianText calendarDayText;

    @NonNull
    public final MeridianText calendarNumberText;

    @NonNull
    public final View calendarSelectedBottomHighlight;

    @NonNull
    private final LinearLayout rootView;

    private CalendarDayLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull View view) {
        this.rootView = linearLayout;
        this.calendarDayText = meridianText;
        this.calendarNumberText = meridianText2;
        this.calendarSelectedBottomHighlight = view;
    }

    @NonNull
    public static CalendarDayLayoutBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.calendarDayText;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.calendarNumberText;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.calendarSelectedBottomHighlight))) != null) {
                return new CalendarDayLayoutBinding((LinearLayout) view, meridianText, meridianText2, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CalendarDayLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CalendarDayLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.calendar_day_layout, viewGroup, false);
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
