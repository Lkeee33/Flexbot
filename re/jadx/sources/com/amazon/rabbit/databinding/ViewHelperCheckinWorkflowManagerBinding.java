package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.loader.MeridianLoader;
import com.amazon.rabbit.R;
import com.amazon.rds.scrim.RDSScrim;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewHelperCheckinWorkflowManagerBinding implements ViewBinding {

    @NonNull
    public final MeridianLoader helperCheckinWorkflowLoader;

    @NonNull
    public final RDSScrim helperCheckinWorkflowScrim;

    @NonNull
    private final View rootView;

    private ViewHelperCheckinWorkflowManagerBinding(@NonNull View view, @NonNull MeridianLoader meridianLoader, @NonNull RDSScrim rDSScrim) {
        this.rootView = view;
        this.helperCheckinWorkflowLoader = meridianLoader;
        this.helperCheckinWorkflowScrim = rDSScrim;
    }

    @NonNull
    public static ViewHelperCheckinWorkflowManagerBinding bind(@NonNull View view) {
        int i2 = R.id.helper_checkin_workflow_loader;
        MeridianLoader meridianLoader = (MeridianLoader) ViewBindings.findChildViewById(view, i2);
        if (meridianLoader != null) {
            i2 = R.id.helper_checkin_workflow_scrim;
            RDSScrim rDSScrim = (RDSScrim) ViewBindings.findChildViewById(view, i2);
            if (rDSScrim != null) {
                return new ViewHelperCheckinWorkflowManagerBinding(view, meridianLoader, rDSScrim);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewHelperCheckinWorkflowManagerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_helper_checkin_workflow_manager, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
