package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class WidgetNextShiftBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final ImageView widgetNextShiftFlexIcon;

    @NonNull
    public final TextView widgetNextShiftHeader;

    @NonNull
    public final ImageView widgetNextShiftNoScheduleFlexIcon;

    @NonNull
    public final TextView widgetNextShiftNoScheduleTextView;

    @NonNull
    public final RelativeLayout widgetNextShiftRoot;

    @NonNull
    public final TextView widgetNextShiftTime;

    private WidgetNextShiftBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView3) {
        this.rootView = relativeLayout;
        this.widgetNextShiftFlexIcon = imageView;
        this.widgetNextShiftHeader = textView;
        this.widgetNextShiftNoScheduleFlexIcon = imageView2;
        this.widgetNextShiftNoScheduleTextView = textView2;
        this.widgetNextShiftRoot = relativeLayout2;
        this.widgetNextShiftTime = textView3;
    }

    @NonNull
    public static WidgetNextShiftBinding bind(@NonNull View view) {
        int i2 = R.id.widget_next_shift_flex_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.widget_next_shift_header;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.widget_next_shift_no_schedule_flex_icon;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView2 != null) {
                    i2 = R.id.widget_next_shift_no_schedule_text_view;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i2 = R.id.widget_next_shift_time;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView3 != null) {
                            return new WidgetNextShiftBinding(relativeLayout, imageView, textView, imageView2, textView2, relativeLayout, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static WidgetNextShiftBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WidgetNextShiftBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.widget_next_shift, viewGroup, false);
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
