package io.fotoapparat.view;

import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import io.fotoapparat.hardware.metering.FocalRequest;
import io.fotoapparat.hardware.metering.PointF;
import io.fotoapparat.parameter.Resolution;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FocusView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/fotoapparat/view/FocusView;", "Landroid/widget/FrameLayout;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "Lio/fotoapparat/hardware/metering/FocalRequest;", "", "listener", "setFocalPointListener", "(Lkotlin/jvm/functions/Function1;)V", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class FocusView extends FrameLayout {
    public Function1<? super FocalRequest, Unit> focusMeteringListener;
    public final GestureDetector tapDetector;
    public final FeedbackCircleView visualFeedbackCircle;

    public FocusView(Context context) {
        this(context, null, 6, 0);
    }

    public FocusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkParameterIsNotNull(context, "context");
        FeedbackCircleView feedbackCircleView = new FeedbackCircleView(context, attributeSet, i2);
        this.visualFeedbackCircle = feedbackCircleView;
        setClipToPadding(false);
        setClipChildren(false);
        addView(feedbackCircleView);
        this.tapDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: io.fotoapparat.view.FocusView$gestureDetectorListener$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e2) {
                Intrinsics.checkParameterIsNotNull(e2, "e");
                FocusView focusView = this.this$0;
                Function1 function1 = focusView.focusMeteringListener;
                if (function1 == null) {
                    return super.onSingleTapUp(e2);
                }
                function1.invoke(new FocalRequest(new PointF(e2.getX(), e2.getY()), new Resolution(focusView.getWidth(), focusView.getHeight())));
                FeedbackCircleView feedbackCircleView2 = focusView.visualFeedbackCircle;
                float x2 = e2.getX() - (focusView.visualFeedbackCircle.getWidth() / 2);
                float y2 = e2.getY() - (focusView.visualFeedbackCircle.getHeight() / 2);
                feedbackCircleView2.setTranslationX(x2);
                feedbackCircleView2.setTranslationY(y2);
                AnimatorSet animatorSet = feedbackCircleView2.animatorSet;
                animatorSet.cancel();
                animatorSet.start();
                focusView.performClick();
                return true;
            }
        });
    }

    public /* synthetic */ FocusView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.tapDetector.onTouchEvent(event);
        return true;
    }

    public void setFocalPointListener(Function1<? super FocalRequest, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.focusMeteringListener = listener;
    }
}
