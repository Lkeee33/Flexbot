package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentTravelArriveCheckinBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout footerView;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final MeridianButton travelArriveCheckInButton;

    @NonNull
    public final TextView travelArriveCheckInDescriptionText;

    @NonNull
    public final TextView travelArriveCheckInHeaderText;

    @NonNull
    public final RelativeLayout travelArriveCheckInLayout;

    @NonNull
    public final ProgressBar travelArriveCheckInProgressBar;

    private FragmentTravelArriveCheckinBinding(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull MeridianButton meridianButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout3, @NonNull ProgressBar progressBar) {
        this.rootView = relativeLayout;
        this.footerView = relativeLayout2;
        this.travelArriveCheckInButton = meridianButton;
        this.travelArriveCheckInDescriptionText = textView;
        this.travelArriveCheckInHeaderText = textView2;
        this.travelArriveCheckInLayout = relativeLayout3;
        this.travelArriveCheckInProgressBar = progressBar;
    }

    @NonNull
    public static FragmentTravelArriveCheckinBinding bind(@NonNull View view) {
        int i2 = R.id.footer_view;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
        if (relativeLayout != null) {
            i2 = R.id.travel_arrive_check_in_button;
            MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton != null) {
                i2 = R.id.travel_arrive_check_in_description_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.travel_arrive_check_in_header_text;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) view;
                        i2 = R.id.travel_arrive_check_in_progressBar;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                        if (progressBar != null) {
                            return new FragmentTravelArriveCheckinBinding(relativeLayout2, relativeLayout, meridianButton, textView, textView2, relativeLayout2, progressBar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentTravelArriveCheckinBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentTravelArriveCheckinBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_travel_arrive_checkin, viewGroup, false);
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
