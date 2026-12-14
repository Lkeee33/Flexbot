package com.amazon.rabbit.android.breaks.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.breaks.R;
import com.amazon.rds.list.RDSList;

/* JADX INFO: loaded from: classes28.dex */
public final class ViewPlannedBreaksBinding implements ViewBinding {

    @NonNull
    public final MeridianText plannedBreaksHeader;

    @NonNull
    public final RDSList plannedBreaksRdsList;

    @NonNull
    public final MeridianText plannedBreaksSubtitle;

    @NonNull
    private final View rootView;

    private ViewPlannedBreaksBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull RDSList rDSList, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.plannedBreaksHeader = meridianText;
        this.plannedBreaksRdsList = rDSList;
        this.plannedBreaksSubtitle = meridianText2;
    }

    @NonNull
    public static ViewPlannedBreaksBinding bind(@NonNull View view) {
        int i2 = R.id.planned_breaks_header;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.planned_breaks_rds_list;
            RDSList rDSList = (RDSList) ViewBindings.findChildViewById(view, i2);
            if (rDSList != null) {
                i2 = R.id.planned_breaks_subtitle;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new ViewPlannedBreaksBinding(view, meridianText, rDSList, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewPlannedBreaksBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_planned_breaks, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
