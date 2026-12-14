package com.withpersona.sdk2.inquiry.permissions.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.withpersona.sdk2.inquiry.permissions.R$id;
import com.withpersona.sdk2.inquiry.permissions.R$layout;
import com.withpersona.sdk2.inquiry.shared.ui.PersonaMaterialButton;

/* JADX INFO: loaded from: classes19.dex */
public final class Pi2RequestPermissionRationaleBinding implements ViewBinding {

    @NonNull
    public final FrameLayout bottomSheet;

    @NonNull
    public final ConstraintLayout bottomSheetContent;

    @NonNull
    public final Flow flowLayout;

    @NonNull
    public final TextView message;

    @NonNull
    public final PersonaMaterialButton negativeButton;

    @NonNull
    public final PersonaMaterialButton positiveButton;

    @NonNull
    public final CoordinatorLayout rootView;

    @NonNull
    public final View tintScreen;

    @NonNull
    public final TextView title;

    public Pi2RequestPermissionRationaleBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FrameLayout frameLayout, @NonNull ConstraintLayout constraintLayout, @NonNull Flow flow, @NonNull TextView textView, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull PersonaMaterialButton personaMaterialButton2, @NonNull View view, @NonNull TextView textView2) {
        this.rootView = coordinatorLayout;
        this.bottomSheet = frameLayout;
        this.bottomSheetContent = constraintLayout;
        this.flowLayout = flow;
        this.message = textView;
        this.negativeButton = personaMaterialButton;
        this.positiveButton = personaMaterialButton2;
        this.tintScreen = view;
        this.title = textView2;
    }

    @NonNull
    public static Pi2RequestPermissionRationaleBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R$id.bottom_sheet;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R$id.bottom_sheet_content;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
            if (constraintLayout != null) {
                i2 = R$id.flow_layout;
                Flow flow = (Flow) ViewBindings.findChildViewById(view, i2);
                if (flow != null) {
                    i2 = R$id.message;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView != null) {
                        i2 = R$id.negative_button;
                        PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) ViewBindings.findChildViewById(view, i2);
                        if (personaMaterialButton != null) {
                            i2 = R$id.positive_button;
                            PersonaMaterialButton personaMaterialButton2 = (PersonaMaterialButton) ViewBindings.findChildViewById(view, i2);
                            if (personaMaterialButton2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R$id.tint_screen))) != null) {
                                i2 = R$id.title;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                                if (textView2 != null) {
                                    return new Pi2RequestPermissionRationaleBinding((CoordinatorLayout) view, frameLayout, constraintLayout, flow, textView, personaMaterialButton, personaMaterialButton2, viewFindChildViewById, textView2);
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
    public static Pi2RequestPermissionRationaleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static Pi2RequestPermissionRationaleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R$layout.pi2_request_permission_rationale, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.rootView;
    }
}
