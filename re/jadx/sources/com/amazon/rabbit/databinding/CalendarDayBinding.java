package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class CalendarDayBinding implements ViewBinding {

    @NonNull
    private final TextView rootView;

    private CalendarDayBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static CalendarDayBinding bind(@NonNull View view) {
        if (view != null) {
            return new CalendarDayBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static CalendarDayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CalendarDayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.calendar_day, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}
