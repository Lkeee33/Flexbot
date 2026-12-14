package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.presentation.view.CarouselViewPager;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class DialogCarouselBinding implements ViewBinding {

    @NonNull
    public final CarouselViewPager carouselViewPager;

    @NonNull
    public final ImageView modalClose;

    @NonNull
    public final FrameLayout parentContainer;

    @NonNull
    private final FrameLayout rootView;

    private DialogCarouselBinding(@NonNull FrameLayout frameLayout, @NonNull CarouselViewPager carouselViewPager, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.carouselViewPager = carouselViewPager;
        this.modalClose = imageView;
        this.parentContainer = frameLayout2;
    }

    @NonNull
    public static DialogCarouselBinding bind(@NonNull View view) {
        int i2 = R.id.carousel_view_pager;
        CarouselViewPager carouselViewPager = (CarouselViewPager) ViewBindings.findChildViewById(view, i2);
        if (carouselViewPager != null) {
            i2 = R.id.modal_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                return new DialogCarouselBinding(frameLayout, carouselViewPager, imageView, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogCarouselBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCarouselBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_carousel, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
