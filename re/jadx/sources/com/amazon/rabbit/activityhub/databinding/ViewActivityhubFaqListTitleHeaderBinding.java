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
public final class ViewActivityhubFaqListTitleHeaderBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView faqListTitleHeader;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubFaqListTitleHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView) {
        this.rootView = linearLayout;
        this.faqListTitleHeader = markdownTextView;
    }

    @NonNull
    public static ViewActivityhubFaqListTitleHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.faqListTitleHeader;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            return new ViewActivityhubFaqListTitleHeaderBinding((LinearLayout) view, markdownTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubFaqListTitleHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubFaqListTitleHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_faq_list_title_header, viewGroup, false);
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
