package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewPresentInstructionsBinding implements ViewBinding {

    @NonNull
    public final RDSFooter footer;

    @NonNull
    public final FrameLayout headerContainer;

    @NonNull
    public final LinearLayout instructionsContainer;

    @NonNull
    public final MeridianButton primaryButton;

    @NonNull
    private final View rootView;

    @NonNull
    public final MeridianButton secondaryButton;

    private ViewPresentInstructionsBinding(@NonNull View view, @NonNull RDSFooter rDSFooter, @NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton, @NonNull MeridianButton meridianButton2) {
        this.rootView = view;
        this.footer = rDSFooter;
        this.headerContainer = frameLayout;
        this.instructionsContainer = linearLayout;
        this.primaryButton = meridianButton;
        this.secondaryButton = meridianButton2;
    }

    @NonNull
    public static ViewPresentInstructionsBinding bind(@NonNull View view) {
        int i2 = R.id.footer;
        RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
        if (rDSFooter != null) {
            i2 = R.id.header_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
            if (frameLayout != null) {
                i2 = R.id.instructions_container;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    i2 = R.id.primary_button;
                    MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                    if (meridianButton != null) {
                        i2 = R.id.secondary_button;
                        MeridianButton meridianButton2 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                        if (meridianButton2 != null) {
                            return new ViewPresentInstructionsBinding(view, rDSFooter, frameLayout, linearLayout, meridianButton, meridianButton2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewPresentInstructionsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_present_instructions, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
