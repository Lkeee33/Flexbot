package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rabbit.android.shared.view.DialogToolbar;

/* JADX INFO: loaded from: classes11.dex */
public final class DialogHeaderHeroBinding implements ViewBinding {

    @NonNull
    private final DialogToolbar rootView;

    private DialogHeaderHeroBinding(@NonNull DialogToolbar dialogToolbar) {
        this.rootView = dialogToolbar;
    }

    @NonNull
    public static DialogHeaderHeroBinding bind(@NonNull View view) {
        if (view != null) {
            return new DialogHeaderHeroBinding((DialogToolbar) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static DialogHeaderHeroBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogHeaderHeroBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_header_hero, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public DialogToolbar getRoot() {
        return this.rootView;
    }
}
