package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.amazon.rabbit.R;
import org.apache.commons.lang3.NotImplementedException;

/* JADX INFO: loaded from: classes27.dex */
public class LoaderView extends FrameLayout {
    public static final int COLOR_BLACK = 1;
    public static final int COLOR_WHITE = 0;
    public static final int SIZE_LARGE = 1;
    public static final int SIZE_SMALL = 0;
    private final AttributeSet attributeSet;
    private final Context context;
    private boolean initialized;

    public LoaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.initialized = false;
        this.context = context;
        this.attributeSet = attributeSet;
        initializeView();
    }

    private void initializeView() {
        int i2;
        int i3;
        if (getVisibility() != 0 || this.initialized) {
            return;
        }
        this.initialized = true;
        ImageView imageView = new ImageView(this.context);
        ImageView imageView2 = new ImageView(this.context);
        TypedArray typedArrayObtainStyledAttributes = this.context.getTheme().obtainStyledAttributes(this.attributeSet, R.styleable.LoaderView, 0, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.LoaderView_loaderColor, 0);
        int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.LoaderView_loaderSize, 1);
        if (i4 != 1) {
            if (i5 == 0) {
                throw new NotImplementedException("There is currently no UX spec for small-white LoaderView style.");
            }
            i2 = R.drawable.loader_large_white_inner;
            i3 = R.drawable.loader_large_white_outer;
        } else if (i5 != 0) {
            i2 = R.drawable.loader_large_black_inner;
            i3 = R.drawable.loader_large_black_outer;
        } else {
            i2 = R.drawable.loader_small_black_inner;
            i3 = R.drawable.loader_small_black_outer;
        }
        imageView.setImageDrawable(getResources().getDrawable(i2));
        imageView2.setImageDrawable(getResources().getDrawable(i3));
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        RotateAnimation rotateAnimation2 = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setDuration(750L);
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        rotateAnimation2.setRepeatCount(-1);
        rotateAnimation2.setDuration(750L);
        imageView.startAnimation(rotateAnimation);
        imageView2.startAnimation(rotateAnimation2);
        addView(imageView);
        addView(imageView2);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        initializeView();
    }
}
