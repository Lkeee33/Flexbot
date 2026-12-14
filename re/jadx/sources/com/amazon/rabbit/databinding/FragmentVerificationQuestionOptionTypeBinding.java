package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.ItemVerificationQuestionView;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentVerificationQuestionOptionTypeBinding implements ViewBinding {

    @NonNull
    public final FrameLayout imageVerificationContainer;

    @NonNull
    public final RelativeLayout itemVerificationBooleanTypeAnswerLayout;

    @NonNull
    public final LinearLayout itemVerificationOptionContainer;

    @NonNull
    public final ItemVerificationQuestionView itemVerificationQuestionView;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentVerificationQuestionOptionTypeBinding(@NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout, @NonNull RelativeLayout relativeLayout2, @NonNull LinearLayout linearLayout, @NonNull ItemVerificationQuestionView itemVerificationQuestionView) {
        this.rootView = relativeLayout;
        this.imageVerificationContainer = frameLayout;
        this.itemVerificationBooleanTypeAnswerLayout = relativeLayout2;
        this.itemVerificationOptionContainer = linearLayout;
        this.itemVerificationQuestionView = itemVerificationQuestionView;
    }

    @NonNull
    public static FragmentVerificationQuestionOptionTypeBinding bind(@NonNull View view) {
        int i2 = R.id.image_verification_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i2 = R.id.item_verification_option_container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.item_verification_question_view;
                ItemVerificationQuestionView itemVerificationQuestionView = (ItemVerificationQuestionView) ViewBindings.findChildViewById(view, i2);
                if (itemVerificationQuestionView != null) {
                    return new FragmentVerificationQuestionOptionTypeBinding(relativeLayout, frameLayout, relativeLayout, linearLayout, itemVerificationQuestionView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentVerificationQuestionOptionTypeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentVerificationQuestionOptionTypeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_verification_question_option_type, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
