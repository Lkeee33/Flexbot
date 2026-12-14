package com.amazon.rabbit.android.questionverification.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.presentation.view.CarouselViewPager;
import com.amazon.rabbit.android.questionverification.R;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewQuestionImageBinding implements ViewBinding {

    @NonNull
    public final ImageView leftArrow;

    @NonNull
    public final CarouselViewPager questionImageViewPager;

    @NonNull
    public final ImageView rightArrow;

    @NonNull
    private final ConstraintLayout rootView;

    private ViewQuestionImageBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull CarouselViewPager carouselViewPager, @NonNull ImageView imageView2) {
        this.rootView = constraintLayout;
        this.leftArrow = imageView;
        this.questionImageViewPager = carouselViewPager;
        this.rightArrow = imageView2;
    }

    @NonNull
    public static ViewQuestionImageBinding bind(@NonNull View view) {
        int i2 = R.id.left_arrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.question_image_view_pager;
            CarouselViewPager carouselViewPager = (CarouselViewPager) ViewBindings.findChildViewById(view, i2);
            if (carouselViewPager != null) {
                i2 = R.id.right_arrow;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView2 != null) {
                    return new ViewQuestionImageBinding((ConstraintLayout) view, imageView, carouselViewPager, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewQuestionImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewQuestionImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_question_image, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
