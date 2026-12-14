package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentTreatmentOverridesBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianButton treatmentAddBulkOverrideButton;

    @NonNull
    public final MeridianButton treatmentAddOverrideButton;

    @NonNull
    public final MeridianButton treatmentCopyOverrideJsonButton;

    @NonNull
    public final ListView treatmentList;

    @NonNull
    public final MeridianButton treatmentResetOverrideButton;

    @NonNull
    public final MeridianButton treatmentRestartAppButton;

    private FragmentTreatmentOverridesBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton, @NonNull MeridianButton meridianButton2, @NonNull MeridianButton meridianButton3, @NonNull ListView listView, @NonNull MeridianButton meridianButton4, @NonNull MeridianButton meridianButton5) {
        this.rootView = linearLayout;
        this.treatmentAddBulkOverrideButton = meridianButton;
        this.treatmentAddOverrideButton = meridianButton2;
        this.treatmentCopyOverrideJsonButton = meridianButton3;
        this.treatmentList = listView;
        this.treatmentResetOverrideButton = meridianButton4;
        this.treatmentRestartAppButton = meridianButton5;
    }

    @NonNull
    public static FragmentTreatmentOverridesBinding bind(@NonNull View view) {
        int i2 = R.id.treatment_add_bulk_override_button;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            i2 = R.id.treatment_add_override_button;
            MeridianButton meridianButton2 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton2 != null) {
                i2 = R.id.treatment_copy_override_json_button;
                MeridianButton meridianButton3 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                if (meridianButton3 != null) {
                    i2 = R.id.treatment_list;
                    ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
                    if (listView != null) {
                        i2 = R.id.treatment_reset_override_button;
                        MeridianButton meridianButton4 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                        if (meridianButton4 != null) {
                            i2 = R.id.treatment_restart_app_button;
                            MeridianButton meridianButton5 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                            if (meridianButton5 != null) {
                                return new FragmentTreatmentOverridesBinding((LinearLayout) view, meridianButton, meridianButton2, meridianButton3, listView, meridianButton4, meridianButton5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentTreatmentOverridesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentTreatmentOverridesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_treatment_overrides, viewGroup, false);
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
