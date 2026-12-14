package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class TimeBlockViewBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final MeridianText timeBlockEnd;

    @NonNull
    public final MeridianText timeBlockStart;

    @NonNull
    public final MeridianText timeBlockTimeRangeSeparator;

    @NonNull
    public final MeridianText timeHeaderLabel;

    private TimeBlockViewBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4) {
        this.rootView = view;
        this.timeBlockEnd = meridianText;
        this.timeBlockStart = meridianText2;
        this.timeBlockTimeRangeSeparator = meridianText3;
        this.timeHeaderLabel = meridianText4;
    }

    @NonNull
    public static TimeBlockViewBinding bind(@NonNull View view) {
        int i2 = R.id.time_block_end;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.time_block_start;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.time_block_time_range_separator;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.time_header_label;
                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText4 != null) {
                        return new TimeBlockViewBinding(view, meridianText, meridianText2, meridianText3, meridianText4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static TimeBlockViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.time_block_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
