package com.amazon.rabbit.android.accessinformation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.accessinformation.R;
import com.amazon.rds.list.RDSList;

/* JADX INFO: loaded from: classes27.dex */
public final class AmazonAccessSecureFloorSectionBinding implements ViewBinding {

    @NonNull
    public final RDSList amazonAccessSecureFloorList;

    @NonNull
    private final LinearLayout rootView;

    private AmazonAccessSecureFloorSectionBinding(@NonNull LinearLayout linearLayout, @NonNull RDSList rDSList) {
        this.rootView = linearLayout;
        this.amazonAccessSecureFloorList = rDSList;
    }

    @NonNull
    public static AmazonAccessSecureFloorSectionBinding bind(@NonNull View view) {
        int i2 = R.id.amazon_access_secure_floor_list;
        RDSList rDSList = (RDSList) ViewBindings.findChildViewById(view, i2);
        if (rDSList != null) {
            return new AmazonAccessSecureFloorSectionBinding((LinearLayout) view, rDSList);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static AmazonAccessSecureFloorSectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AmazonAccessSecureFloorSectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.amazon_access_secure_floor_section, viewGroup, false);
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
