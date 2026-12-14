package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.TimeBlockView;

/* JADX INFO: loaded from: classes26.dex */
public final class AvailableDayDetailBinding implements ViewBinding {

    @NonNull
    public final TextView availableDayDetailArea;

    @NonNull
    public final RelativeLayout availableDayDetailAreaContainer;

    @NonNull
    public final TextView availableDayDetailAreaLabel;

    @NonNull
    public final RelativeLayout availableDayDetailContainer;

    @NonNull
    public final Button availableDayDetailNotAvailableButton;

    @NonNull
    public final TimeBlockView availableDayDetailTimeContainer;

    @NonNull
    private final View rootView;

    private AvailableDayDetailBinding(@NonNull View view, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout2, @NonNull Button button, @NonNull TimeBlockView timeBlockView) {
        this.rootView = view;
        this.availableDayDetailArea = textView;
        this.availableDayDetailAreaContainer = relativeLayout;
        this.availableDayDetailAreaLabel = textView2;
        this.availableDayDetailContainer = relativeLayout2;
        this.availableDayDetailNotAvailableButton = button;
        this.availableDayDetailTimeContainer = timeBlockView;
    }

    @NonNull
    public static AvailableDayDetailBinding bind(@NonNull View view) {
        int i2 = R.id.available_day_detail_area;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.available_day_detail_area_container;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
            if (relativeLayout != null) {
                i2 = R.id.available_day_detail_area_label;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.available_day_detail_container;
                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                    if (relativeLayout2 != null) {
                        i2 = R.id.available_day_detail_not_available_button;
                        Button button = (Button) ViewBindings.findChildViewById(view, i2);
                        if (button != null) {
                            i2 = R.id.available_day_detail_time_container;
                            TimeBlockView timeBlockView = (TimeBlockView) ViewBindings.findChildViewById(view, i2);
                            if (timeBlockView != null) {
                                return new AvailableDayDetailBinding(view, textView, relativeLayout, textView2, relativeLayout2, button, timeBlockView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static AvailableDayDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.available_day_detail, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
