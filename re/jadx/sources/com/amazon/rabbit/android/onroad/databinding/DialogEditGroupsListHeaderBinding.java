package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class DialogEditGroupsListHeaderBinding implements ViewBinding {

    @NonNull
    public final MeridianText dialogEditGroupsCurrentAddress;

    @NonNull
    public final MeridianText editGroupsAddOrRemoveNearbyLocationsLabel;

    @NonNull
    public final MeridianText editGroupsCurrentStopLabel;

    @NonNull
    public final MeridianText editGroupsManageLocationsLabel;

    @NonNull
    public final MeridianText editGroupsNearbyLabel;

    @NonNull
    public final MeridianDivider editGroupsStopRowDivider;

    @NonNull
    private final LinearLayout rootView;

    private DialogEditGroupsListHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull MeridianText meridianText5, @NonNull MeridianDivider meridianDivider) {
        this.rootView = linearLayout;
        this.dialogEditGroupsCurrentAddress = meridianText;
        this.editGroupsAddOrRemoveNearbyLocationsLabel = meridianText2;
        this.editGroupsCurrentStopLabel = meridianText3;
        this.editGroupsManageLocationsLabel = meridianText4;
        this.editGroupsNearbyLabel = meridianText5;
        this.editGroupsStopRowDivider = meridianDivider;
    }

    @NonNull
    public static DialogEditGroupsListHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.dialog_edit_groups_current_address;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.edit_groups_add_or_remove_nearby_locations_label;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.edit_groups_current_stop_label;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    i2 = R.id.edit_groups_manage_locations_label;
                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText4 != null) {
                        i2 = R.id.edit_groups_nearby_label;
                        MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText5 != null) {
                            i2 = R.id.edit_groups_stop_row_divider;
                            MeridianDivider meridianDivider = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
                            if (meridianDivider != null) {
                                return new DialogEditGroupsListHeaderBinding((LinearLayout) view, meridianText, meridianText2, meridianText3, meridianText4, meridianText5, meridianDivider);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogEditGroupsListHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogEditGroupsListHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_edit_groups_list_header, viewGroup, false);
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
