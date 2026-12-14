package com.amazon.rabbit.platform.authentication.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.platform.authentication.ui.R;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes16.dex */
public final class MigrationNoticeLayoutBinding implements ViewBinding {

    @NonNull
    public final MeridianButton continueMigrationButton;

    @NonNull
    public final RDSFooter footer;

    @NonNull
    private final LinearLayout rootView;

    private MigrationNoticeLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton, @NonNull RDSFooter rDSFooter) {
        this.rootView = linearLayout;
        this.continueMigrationButton = meridianButton;
        this.footer = rDSFooter;
    }

    @NonNull
    public static MigrationNoticeLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.continue_migration_button;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            i2 = R.id.footer;
            RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
            if (rDSFooter != null) {
                return new MigrationNoticeLayoutBinding((LinearLayout) view, meridianButton, rDSFooter);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static MigrationNoticeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MigrationNoticeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.migration_notice_layout, viewGroup, false);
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
