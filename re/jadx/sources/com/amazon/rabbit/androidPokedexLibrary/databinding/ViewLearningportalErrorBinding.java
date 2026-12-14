package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.androidPokedexLibrary.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes14.dex */
public final class ViewLearningportalErrorBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView errorMessage;

    @NonNull
    private final LinearLayout rootView;

    private ViewLearningportalErrorBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView) {
        this.rootView = linearLayout;
        this.errorMessage = markdownTextView;
    }

    @NonNull
    public static ViewLearningportalErrorBinding bind(@NonNull View view) {
        int i2 = R.id.errorMessage;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            return new ViewLearningportalErrorBinding((LinearLayout) view, markdownTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewLearningportalErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewLearningportalErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_learningportal_error, viewGroup, false);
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
