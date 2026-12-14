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
public final class ViewActivityhubStandingsV3WorkHistoryGraphBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout workHistoryGraphContainer;

    @NonNull
    public final MarkdownTextView workHistoryGraphDescription;

    @NonNull
    public final MarkdownTextView workHistoryGraphTitle;

    private ViewActivityhubStandingsV3WorkHistoryGraphBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2) {
        this.rootView = linearLayout;
        this.workHistoryGraphContainer = linearLayout2;
        this.workHistoryGraphDescription = markdownTextView;
        this.workHistoryGraphTitle = markdownTextView2;
    }

    @NonNull
    public static ViewActivityhubStandingsV3WorkHistoryGraphBinding bind(@NonNull View view) {
        int i2 = R.id.workHistoryGraphContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            i2 = R.id.workHistoryGraphDescription;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                i2 = R.id.workHistoryGraphTitle;
                MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView2 != null) {
                    return new ViewActivityhubStandingsV3WorkHistoryGraphBinding((LinearLayout) view, linearLayout, markdownTextView, markdownTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubStandingsV3WorkHistoryGraphBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubStandingsV3WorkHistoryGraphBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_standings_v3_work_history_graph, viewGroup, false);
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
