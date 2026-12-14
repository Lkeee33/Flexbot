package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.androidPokedexLibrary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class LearningObjectProgressBinding implements ViewBinding {

    @NonNull
    private final ProgressBar rootView;

    private LearningObjectProgressBinding(@NonNull ProgressBar progressBar) {
        this.rootView = progressBar;
    }

    @NonNull
    public static LearningObjectProgressBinding bind(@NonNull View view) {
        if (view != null) {
            return new LearningObjectProgressBinding((ProgressBar) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LearningObjectProgressBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LearningObjectProgressBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.learning_object_progress, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ProgressBar getRoot() {
        return this.rootView;
    }
}
