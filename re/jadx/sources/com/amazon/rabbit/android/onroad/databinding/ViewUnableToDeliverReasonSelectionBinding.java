package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewUnableToDeliverReasonSelectionBinding implements ViewBinding {

    @NonNull
    public final FrameLayout childContainer;

    @NonNull
    public final MeridianButton reasonContinueButton;

    @NonNull
    public final RDSFooter reasonContinueFooter;

    @NonNull
    public final LinearLayout reasonListRoot;

    @NonNull
    public final ScrollView reasonScroll;

    @NonNull
    public final LinearLayout reasonSectionsContainer;

    @NonNull
    private final FrameLayout rootView;

    private ViewUnableToDeliverReasonSelectionBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull MeridianButton meridianButton, @NonNull RDSFooter rDSFooter, @NonNull LinearLayout linearLayout, @NonNull ScrollView scrollView, @NonNull LinearLayout linearLayout2) {
        this.rootView = frameLayout;
        this.childContainer = frameLayout2;
        this.reasonContinueButton = meridianButton;
        this.reasonContinueFooter = rDSFooter;
        this.reasonListRoot = linearLayout;
        this.reasonScroll = scrollView;
        this.reasonSectionsContainer = linearLayout2;
    }

    @NonNull
    public static ViewUnableToDeliverReasonSelectionBinding bind(@NonNull View view) {
        int i2 = R.id.child_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            i2 = R.id.reason_continue_button;
            MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton != null) {
                i2 = R.id.reason_continue_footer;
                RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
                if (rDSFooter != null) {
                    i2 = R.id.reason_list_root;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout != null) {
                        i2 = R.id.reason_scroll;
                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i2);
                        if (scrollView != null) {
                            i2 = R.id.reason_sections_container;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                            if (linearLayout2 != null) {
                                return new ViewUnableToDeliverReasonSelectionBinding((FrameLayout) view, frameLayout, meridianButton, rDSFooter, linearLayout, scrollView, linearLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewUnableToDeliverReasonSelectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewUnableToDeliverReasonSelectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_unable_to_deliver_reason_selection, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
