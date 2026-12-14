package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewEditBusinessHoursBinding implements ViewBinding {

    @NonNull
    public final MeridianDivider businessHoursCloseTimeDivider;

    @NonNull
    public final MeridianCheckbox businessHoursEditAddressOpenCheckbox;

    @NonNull
    public final MeridianText businessHoursEditAddressOpenText;

    @NonNull
    public final MeridianText businessHoursEditCloseTime;

    @NonNull
    public final LinearLayout businessHoursEditCloseTimeRow;

    @NonNull
    public final MeridianText businessHoursEditOpenTime;

    @NonNull
    public final LinearLayout businessHoursEditOpenTimeRow;

    @NonNull
    public final MeridianButton businessHoursEditSaveButton;

    @NonNull
    public final MeridianDivider businessHoursOpenTimeDivider;

    @NonNull
    public final RDSFooter footer;

    @NonNull
    private final LinearLayout rootView;

    private ViewEditBusinessHoursBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianDivider meridianDivider, @NonNull MeridianCheckbox meridianCheckbox, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText3, @NonNull LinearLayout linearLayout3, @NonNull MeridianButton meridianButton, @NonNull MeridianDivider meridianDivider2, @NonNull RDSFooter rDSFooter) {
        this.rootView = linearLayout;
        this.businessHoursCloseTimeDivider = meridianDivider;
        this.businessHoursEditAddressOpenCheckbox = meridianCheckbox;
        this.businessHoursEditAddressOpenText = meridianText;
        this.businessHoursEditCloseTime = meridianText2;
        this.businessHoursEditCloseTimeRow = linearLayout2;
        this.businessHoursEditOpenTime = meridianText3;
        this.businessHoursEditOpenTimeRow = linearLayout3;
        this.businessHoursEditSaveButton = meridianButton;
        this.businessHoursOpenTimeDivider = meridianDivider2;
        this.footer = rDSFooter;
    }

    @NonNull
    public static ViewEditBusinessHoursBinding bind(@NonNull View view) {
        int i2 = R.id.business_hours_close_time_divider;
        MeridianDivider meridianDivider = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
        if (meridianDivider != null) {
            i2 = R.id.business_hours_edit_address_open_checkbox;
            MeridianCheckbox meridianCheckbox = (MeridianCheckbox) ViewBindings.findChildViewById(view, i2);
            if (meridianCheckbox != null) {
                i2 = R.id.business_hours_edit_address_open_text;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.business_hours_edit_close_time;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        i2 = R.id.business_hours_edit_close_time_row;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                        if (linearLayout != null) {
                            i2 = R.id.business_hours_edit_open_time;
                            MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText3 != null) {
                                i2 = R.id.business_hours_edit_open_time_row;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                if (linearLayout2 != null) {
                                    i2 = R.id.business_hours_edit_save_button;
                                    MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                                    if (meridianButton != null) {
                                        i2 = R.id.business_hours_open_time_divider;
                                        MeridianDivider meridianDivider2 = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
                                        if (meridianDivider2 != null) {
                                            i2 = R.id.footer;
                                            RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
                                            if (rDSFooter != null) {
                                                return new ViewEditBusinessHoursBinding((LinearLayout) view, meridianDivider, meridianCheckbox, meridianText, meridianText2, linearLayout, meridianText3, linearLayout2, meridianButton, meridianDivider2, rDSFooter);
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
    public static ViewEditBusinessHoursBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewEditBusinessHoursBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_edit_business_hours, viewGroup, false);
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
