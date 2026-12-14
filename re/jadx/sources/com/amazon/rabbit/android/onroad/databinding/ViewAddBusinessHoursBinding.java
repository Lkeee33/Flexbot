package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewAddBusinessHoursBinding implements ViewBinding {

    @NonNull
    public final ViewEditBusinessHoursBinding businessHoursEdit;

    @NonNull
    public final ViewBusinessHoursOverviewBinding businessHoursOverview;

    @NonNull
    private final View rootView;

    private ViewAddBusinessHoursBinding(@NonNull View view, @NonNull ViewEditBusinessHoursBinding viewEditBusinessHoursBinding, @NonNull ViewBusinessHoursOverviewBinding viewBusinessHoursOverviewBinding) {
        this.rootView = view;
        this.businessHoursEdit = viewEditBusinessHoursBinding;
        this.businessHoursOverview = viewBusinessHoursOverviewBinding;
    }

    @NonNull
    public static ViewAddBusinessHoursBinding bind(@NonNull View view) {
        int i2 = R.id.business_hours_edit;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            ViewEditBusinessHoursBinding viewEditBusinessHoursBindingBind = ViewEditBusinessHoursBinding.bind(viewFindChildViewById);
            int i3 = R.id.business_hours_overview;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById2 != null) {
                return new ViewAddBusinessHoursBinding(view, viewEditBusinessHoursBindingBind, ViewBusinessHoursOverviewBinding.bind(viewFindChildViewById2));
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewAddBusinessHoursBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_add_business_hours, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
