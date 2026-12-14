package com.scandit.datacapture.core.internal.sdk.extensions;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Looper;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.camera.video.internal.audio.AudioSource$$ExternalSyntheticLambda8;
import com.scandit.datacapture.core.R$color;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ViewExtensionsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 block, View this_runOnMainThread) {
        Intrinsics.checkNotNullParameter(block, "$block");
        Intrinsics.checkNotNullParameter(this_runOnMainThread, "$this_runOnMainThread");
        block.invoke(this_runOnMainThread);
    }

    public static final void addRippleForeground(View view, Drawable drawable) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(view.getContext().getColor(R$color.sc_default_ripple));
        if (drawable == null) {
            drawable = view.getBackground();
        }
        view.setForeground(new RippleDrawable(colorStateListValueOf, null, drawable));
    }

    public static /* synthetic */ void addRippleForeground$default(View view, Drawable drawable, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            drawable = null;
        }
        addRippleForeground(view, drawable);
    }

    public static final Iterable<View> getChildren(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        return new ViewExtensionsKt$special$$inlined$Iterable$1(viewGroup);
    }

    public static final Size getCorrectedViewSize(View view, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return z2 ? new Size(Math.min(view.getWidth(), view.getHeight()), Math.max(view.getWidth(), view.getHeight())) : new Size(Math.max(view.getWidth(), view.getHeight()), Math.min(view.getWidth(), view.getHeight()));
    }

    public static final int getOrientation(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return ContextExtensionsKt.getOrientation(context);
    }

    public static final boolean isGone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 8;
    }

    public static final boolean isInvisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 4;
    }

    public static final boolean isVisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static final void removeAllRules(RelativeLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "<this>");
        int length = layoutParams.getRules().length;
        for (int i2 = 0; i2 < length; i2++) {
            layoutParams.removeRule(i2);
        }
    }

    public static final void removeFromSuperview(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    public static final <T extends View> void runOnMainThread(T t2, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke(t2);
        } else {
            t2.post(new AudioSource$$ExternalSyntheticLambda8(2, block, t2));
        }
    }

    public static final void setGone(View view, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z2 ? 8 : 0);
    }

    public static final void setInvisible(View view, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z2 ? 4 : 0);
    }

    public static final void setRippleWrappedDrawable(ImageView imageView, Drawable drawable) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (drawable == null) {
            imageView.setImageDrawable(null);
        } else {
            imageView.setImageDrawable(new RippleDrawable(ColorStateList.valueOf(imageView.getContext().getColor(R$color.sc_default_ripple)), drawable, null));
        }
    }
}
