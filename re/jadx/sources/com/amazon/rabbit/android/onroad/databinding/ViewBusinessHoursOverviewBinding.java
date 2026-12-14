package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rabbit.android.onroad.presentation.businesshours.BusinessHoursRowView;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewBusinessHoursOverviewBinding implements ViewBinding {

    @NonNull
    public final BusinessHoursRowView businessHoursFridays;

    @NonNull
    public final BusinessHoursRowView businessHoursMondays;

    @NonNull
    public final MeridianButton businessHoursOptOutButton;

    @NonNull
    public final BusinessHoursRowView businessHoursSaturdays;

    @NonNull
    public final MeridianButton businessHoursSaveButton;

    @NonNull
    public final BusinessHoursRowView businessHoursSundays;

    @NonNull
    public final BusinessHoursRowView businessHoursThursdays;

    @NonNull
    public final BusinessHoursRowView businessHoursTuesdays;

    @NonNull
    public final BusinessHoursRowView businessHoursWednesdays;

    @NonNull
    public final BusinessHoursRowView businessHoursWeekdays;

    @NonNull
    public final MeridianCheckbox businessHoursWeekdaysCheckbox;

    @NonNull
    public final RDSFooter footer;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView subheaderText;

    private ViewBusinessHoursOverviewBinding(@NonNull LinearLayout linearLayout, @NonNull BusinessHoursRowView businessHoursRowView, @NonNull BusinessHoursRowView businessHoursRowView2, @NonNull MeridianButton meridianButton, @NonNull BusinessHoursRowView businessHoursRowView3, @NonNull MeridianButton meridianButton2, @NonNull BusinessHoursRowView businessHoursRowView4, @NonNull BusinessHoursRowView businessHoursRowView5, @NonNull BusinessHoursRowView businessHoursRowView6, @NonNull BusinessHoursRowView businessHoursRowView7, @NonNull BusinessHoursRowView businessHoursRowView8, @NonNull MeridianCheckbox meridianCheckbox, @NonNull RDSFooter rDSFooter, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.businessHoursFridays = businessHoursRowView;
        this.businessHoursMondays = businessHoursRowView2;
        this.businessHoursOptOutButton = meridianButton;
        this.businessHoursSaturdays = businessHoursRowView3;
        this.businessHoursSaveButton = meridianButton2;
        this.businessHoursSundays = businessHoursRowView4;
        this.businessHoursThursdays = businessHoursRowView5;
        this.businessHoursTuesdays = businessHoursRowView6;
        this.businessHoursWednesdays = businessHoursRowView7;
        this.businessHoursWeekdays = businessHoursRowView8;
        this.businessHoursWeekdaysCheckbox = meridianCheckbox;
        this.footer = rDSFooter;
        this.subheaderText = textView;
    }

    @NonNull
    public static ViewBusinessHoursOverviewBinding bind(@NonNull View view) {
        int i2 = R.id.business_hours_fridays;
        BusinessHoursRowView businessHoursRowView = (BusinessHoursRowView) ViewBindings.findChildViewById(view, i2);
        if (businessHoursRowView != null) {
            i2 = R.id.business_hours_mondays;
            BusinessHoursRowView businessHoursRowView2 = (BusinessHoursRowView) ViewBindings.findChildViewById(view, i2);
            if (businessHoursRowView2 != null) {
                i2 = R.id.business_hours_opt_out_button;
                MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                if (meridianButton != null) {
                    i2 = R.id.business_hours_saturdays;
                    BusinessHoursRowView businessHoursRowView3 = (BusinessHoursRowView) ViewBindings.findChildViewById(view, i2);
                    if (businessHoursRowView3 != null) {
                        i2 = R.id.business_hours_save_button;
                        MeridianButton meridianButton2 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                        if (meridianButton2 != null) {
                            i2 = R.id.business_hours_sundays;
                            BusinessHoursRowView businessHoursRowView4 = (BusinessHoursRowView) ViewBindings.findChildViewById(view, i2);
                            if (businessHoursRowView4 != null) {
                                i2 = R.id.business_hours_thursdays;
                                BusinessHoursRowView businessHoursRowView5 = (BusinessHoursRowView) ViewBindings.findChildViewById(view, i2);
                                if (businessHoursRowView5 != null) {
                                    i2 = R.id.business_hours_tuesdays;
                                    BusinessHoursRowView businessHoursRowView6 = (BusinessHoursRowView) ViewBindings.findChildViewById(view, i2);
                                    if (businessHoursRowView6 != null) {
                                        i2 = R.id.business_hours_wednesdays;
                                        BusinessHoursRowView businessHoursRowView7 = (BusinessHoursRowView) ViewBindings.findChildViewById(view, i2);
                                        if (businessHoursRowView7 != null) {
                                            i2 = R.id.business_hours_weekdays;
                                            BusinessHoursRowView businessHoursRowView8 = (BusinessHoursRowView) ViewBindings.findChildViewById(view, i2);
                                            if (businessHoursRowView8 != null) {
                                                i2 = R.id.business_hours_weekdays_checkbox;
                                                MeridianCheckbox meridianCheckbox = (MeridianCheckbox) ViewBindings.findChildViewById(view, i2);
                                                if (meridianCheckbox != null) {
                                                    i2 = R.id.footer;
                                                    RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
                                                    if (rDSFooter != null) {
                                                        i2 = R.id.subheader_text;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                                                        if (textView != null) {
                                                            return new ViewBusinessHoursOverviewBinding((LinearLayout) view, businessHoursRowView, businessHoursRowView2, meridianButton, businessHoursRowView3, meridianButton2, businessHoursRowView4, businessHoursRowView5, businessHoursRowView6, businessHoursRowView7, businessHoursRowView8, meridianCheckbox, rDSFooter, textView);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewBusinessHoursOverviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewBusinessHoursOverviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_business_hours_overview, viewGroup, false);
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
