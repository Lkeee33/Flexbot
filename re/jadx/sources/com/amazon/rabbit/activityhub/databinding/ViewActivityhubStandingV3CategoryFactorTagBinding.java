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
public final class ViewActivityhubStandingV3CategoryFactorTagBinding implements ViewBinding {

    @NonNull
    private final MarkdownTextView rootView;

    private ViewActivityhubStandingV3CategoryFactorTagBinding(@NonNull MarkdownTextView markdownTextView) {
        this.rootView = markdownTextView;
    }

    @NonNull
    public static ViewActivityhubStandingV3CategoryFactorTagBinding bind(@NonNull View view) {
        if (view != null) {
            return new ViewActivityhubStandingV3CategoryFactorTagBinding((MarkdownTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ViewActivityhubStandingV3CategoryFactorTagBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubStandingV3CategoryFactorTagBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_standing_v3_category_factor_tag, viewGroup, false);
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
