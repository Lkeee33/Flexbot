package com.amazon.rabbit.android.dvic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.radiobutton.MeridianRadioButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.dvic.R;

/* JADX INFO: loaded from: classes4.dex */
public final class DotManualChecklistRowBinding implements ViewBinding {

    @NonNull
    public final MeridianText dotCheckListIssueDescription;

    @NonNull
    public final MeridianText dotCheckListIssueLocationAndCategory;

    @NonNull
    public final MeridianRadioButton dotRadioButtonRepairsMade;

    @NonNull
    public final MeridianRadioButton dotRadioButtonRepairsNotMade;

    @NonNull
    public final RadioGroup dotRadioGroup;

    @NonNull
    private final LinearLayout rootView;

    private DotManualChecklistRowBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianRadioButton meridianRadioButton, @NonNull MeridianRadioButton meridianRadioButton2, @NonNull RadioGroup radioGroup) {
        this.rootView = linearLayout;
        this.dotCheckListIssueDescription = meridianText;
        this.dotCheckListIssueLocationAndCategory = meridianText2;
        this.dotRadioButtonRepairsMade = meridianRadioButton;
        this.dotRadioButtonRepairsNotMade = meridianRadioButton2;
        this.dotRadioGroup = radioGroup;
    }

    @NonNull
    public static DotManualChecklistRowBinding bind(@NonNull View view) {
        int i2 = R.id.dot_checkList_issue_description;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.dot_checkList_issue_location_and_category;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.dot_radioButton_repairs_made;
                MeridianRadioButton meridianRadioButton = (MeridianRadioButton) ViewBindings.findChildViewById(view, i2);
                if (meridianRadioButton != null) {
                    i2 = R.id.dot_radioButton_repairs_not_made;
                    MeridianRadioButton meridianRadioButton2 = (MeridianRadioButton) ViewBindings.findChildViewById(view, i2);
                    if (meridianRadioButton2 != null) {
                        i2 = R.id.dot_radioGroup;
                        RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(view, i2);
                        if (radioGroup != null) {
                            return new DotManualChecklistRowBinding((LinearLayout) view, meridianText, meridianText2, meridianRadioButton, meridianRadioButton2, radioGroup);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DotManualChecklistRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DotManualChecklistRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dot_manual_checklist_row, viewGroup, false);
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
