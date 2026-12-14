package coil3.size;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import coil3.RealImageLoader$execute$3;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: ViewSizeResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface ViewSizeResolver<T extends View> extends SizeResolver {
    static void access$removePreDrawListenerSafe(ViewSizeResolver viewSizeResolver, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        viewSizeResolver.getClass();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            viewSizeResolver.getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    static Dimension getDimension(int i2, int i3, int i4) {
        if (i2 == -2) {
            return Dimension.Undefined.INSTANCE;
        }
        int i5 = i2 - i4;
        if (i5 > 0) {
            return Dimension.Pixels.m10593boximpl(DimensionKt.Dimension(i5));
        }
        int i6 = i3 - i4;
        if (i6 > 0) {
            return Dimension.Pixels.m10593boximpl(DimensionKt.Dimension(i6));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.ViewTreeObserver$OnPreDrawListener, coil3.size.ViewSizeResolver$size$3$preDrawListener$1] */
    static /* synthetic */ <T extends View> Object size$suspendImpl(final ViewSizeResolver<T> viewSizeResolver, Continuation<? super Size> continuation) {
        Size size = viewSizeResolver.getSize();
        if (size != null) {
            return size;
        }
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        final ViewTreeObserver viewTreeObserver = viewSizeResolver.getView().getViewTreeObserver();
        final ?? r2 = new ViewTreeObserver.OnPreDrawListener() { // from class: coil3.size.ViewSizeResolver$size$3$preDrawListener$1
            public boolean isResumed;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                ViewSizeResolver<T> viewSizeResolver2 = this.this$0;
                Size size2 = viewSizeResolver2.getSize();
                if (size2 != null) {
                    ViewSizeResolver.access$removePreDrawListenerSafe(viewSizeResolver2, viewTreeObserver, this);
                    if (!this.isResumed) {
                        this.isResumed = true;
                        cancellableContinuationImpl.resumeWith(Result.m21538constructorimpl(size2));
                    }
                }
                return true;
            }
        };
        viewTreeObserver.addOnPreDrawListener(r2);
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>(viewSizeResolver) { // from class: coil3.size.ViewSizeResolver$size$3$1
            public final /* synthetic */ ViewSizeResolver<T> this$0;

            {
                this.this$0 = viewSizeResolver;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Throwable th) {
                ViewSizeResolver.access$removePreDrawListenerSafe(this.this$0, viewTreeObserver, r2);
                return Unit.INSTANCE;
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    default Size getSize() {
        int paddingRight;
        int paddingBottom;
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        int i2 = layoutParams != null ? layoutParams.width : -1;
        int width = getView().getWidth();
        if (getSubtractPadding()) {
            paddingRight = getView().getPaddingRight() + getView().getPaddingLeft();
        } else {
            paddingRight = 0;
        }
        Dimension dimension = getDimension(i2, width, paddingRight);
        if (dimension == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = getView().getLayoutParams();
        int i3 = layoutParams2 != null ? layoutParams2.height : -1;
        int height = getView().getHeight();
        if (getSubtractPadding()) {
            paddingBottom = getView().getPaddingBottom() + getView().getPaddingTop();
        } else {
            paddingBottom = 0;
        }
        Dimension dimension2 = getDimension(i3, height, paddingBottom);
        if (dimension2 == null) {
            return null;
        }
        return new Size(dimension, dimension2);
    }

    default boolean getSubtractPadding() {
        return true;
    }

    T getView();

    @Override // coil3.size.SizeResolver
    default Object size(RealImageLoader$execute$3 realImageLoader$execute$3) {
        return size$suspendImpl(this, realImageLoader$execute$3);
    }
}
