package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubObjectiveDetailsComplimentNumberComponentBinding implements ViewBinding {

    @NonNull
    public final LinearLayout objectiveDetailsComplementHolder;

    @NonNull
    public final MarkdownTextView objectiveDetailsComplementNumber;

    @NonNull
    public final MarkdownTextView objectiveDetailsComplementText;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubObjectiveDetailsComplimentNumberComponentBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2) {
        this.rootView = linearLayout;
        this.objectiveDetailsComplementHolder = linearLayout2;
        this.objectiveDetailsComplementNumber = markdownTextView;
        this.objectiveDetailsComplementText = markdownTextView2;
    }

    @NonNull
    public static ViewActivityhubObjectiveDetailsComplimentNumberComponentBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.objectiveDetails_complementNumber;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.objectiveDetails_complementText;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                return new ViewActivityhubObjectiveDetailsComplimentNumberComponentBinding(linearLayout, linearLayout, markdownTextView, markdownTextView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubObjectiveDetailsComplimentNumberComponentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubObjectiveDetailsComplimentNumberComponentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_objective_details_compliment_number_component, viewGroup, false);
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
