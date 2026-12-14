package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rds.list.item.RDSCustomListItemContent;

/* JADX INFO: loaded from: classes26.dex */
public final class RowLocalRushRetailReturnPackageBinding implements ViewBinding {

    @NonNull
    public final MeridianText packageDescription;

    @NonNull
    private final RDSCustomListItemContent rootView;

    private RowLocalRushRetailReturnPackageBinding(@NonNull RDSCustomListItemContent rDSCustomListItemContent, @NonNull MeridianText meridianText) {
        this.rootView = rDSCustomListItemContent;
        this.packageDescription = meridianText;
    }

    @NonNull
    public static RowLocalRushRetailReturnPackageBinding bind(@NonNull View view) {
        int i2 = R.id.package_description;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new RowLocalRushRetailReturnPackageBinding((RDSCustomListItemContent) view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowLocalRushRetailReturnPackageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowLocalRushRetailReturnPackageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_local_rush_retail_return_package, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSCustomListItemContent getRoot() {
        return this.rootView;
    }
}
