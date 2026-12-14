package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.calendar.RabbitCalendarView;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentCalendarBinding implements ViewBinding {

    @NonNull
    public final RabbitCalendarView calendarCalendarView;

    @NonNull
    private final FrameLayout rootView;

    private FragmentCalendarBinding(@NonNull FrameLayout frameLayout, @NonNull RabbitCalendarView rabbitCalendarView) {
        this.rootView = frameLayout;
        this.calendarCalendarView = rabbitCalendarView;
    }

    @NonNull
    public static FragmentCalendarBinding bind(@NonNull View view) {
        int i2 = R.id.calendar_calendar_view;
        RabbitCalendarView rabbitCalendarView = (RabbitCalendarView) ViewBindings.findChildViewById(view, i2);
        if (rabbitCalendarView != null) {
            return new FragmentCalendarBinding((FrameLayout) view, rabbitCalendarView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentCalendarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentCalendarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_calendar, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
