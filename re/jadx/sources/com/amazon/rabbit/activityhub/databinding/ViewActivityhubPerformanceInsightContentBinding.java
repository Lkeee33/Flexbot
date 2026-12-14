package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubPerformanceInsightContentBinding implements ViewBinding {

    @NonNull
    public final MeridianText performanceInsightCardDescription;

    @NonNull
    public final ImageView performanceInsightCardIcon;

    @NonNull
    public final LinearLayout performanceInsightCardImageContainer;

    @NonNull
    public final MeridianText performanceInsightCardTitle;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout showModalsTriggerContainer;

    @NonNull
    public final MeridianIcon showModalsTriggerIcon;

    private ViewActivityhubPerformanceInsightContentBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText2, @NonNull LinearLayout linearLayout3, @NonNull MeridianIcon meridianIcon) {
        this.rootView = linearLayout;
        this.performanceInsightCardDescription = meridianText;
        this.performanceInsightCardIcon = imageView;
        this.performanceInsightCardImageContainer = linearLayout2;
        this.performanceInsightCardTitle = meridianText2;
        this.showModalsTriggerContainer = linearLayout3;
        this.showModalsTriggerIcon = meridianIcon;
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContentBinding bind(@NonNull View view) {
        int i2 = R.id.performanceInsightCardDescription;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.performanceInsightCardIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.performanceInsightCardImageContainer;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    i2 = R.id.performanceInsightCardTitle;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        i2 = R.id.showModalsTriggerContainer;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                        if (linearLayout2 != null) {
                            i2 = R.id.showModalsTriggerIcon;
                            MeridianIcon meridianIcon = (MeridianIcon) ViewBindings.findChildViewById(view, i2);
                            if (meridianIcon != null) {
                                return new ViewActivityhubPerformanceInsightContentBinding((LinearLayout) view, meridianText, imageView, linearLayout, meridianText2, linearLayout2, meridianIcon);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubPerformanceInsightContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_performance_insight_content, viewGroup, false);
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
