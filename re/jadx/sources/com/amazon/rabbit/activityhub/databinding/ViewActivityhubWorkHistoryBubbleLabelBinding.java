package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubWorkHistoryBubbleLabelBinding implements ViewBinding {

    @NonNull
    private final MarkdownTextView rootView;

    @NonNull
    public final MarkdownTextView workHistoryGraphBubbleLabel;

    private ViewActivityhubWorkHistoryBubbleLabelBinding(@NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2) {
        this.rootView = markdownTextView;
        this.workHistoryGraphBubbleLabel = markdownTextView2;
    }

    @NonNull
    public static ViewActivityhubWorkHistoryBubbleLabelBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MarkdownTextView markdownTextView = (MarkdownTextView) view;
        return new ViewActivityhubWorkHistoryBubbleLabelBinding(markdownTextView, markdownTextView);
    }

    @NonNull
    public static ViewActivityhubWorkHistoryBubbleLabelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubWorkHistoryBubbleLabelBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_work_history_bubble_label, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MarkdownTextView getRoot() {
        return this.rootView;
    }
}
