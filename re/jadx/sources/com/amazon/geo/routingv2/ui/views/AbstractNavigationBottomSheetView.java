package com.amazon.geo.routingv2.ui.views;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractNavigationBottomSheetView.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b \u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/geo/routingv2/ui/views/AbstractNavigationBottomSheetView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAnimating", "", "mEnabled", "mAnimatingTo", "mAnimatingCancelled", "animateVisibility", "", "visibility", "enable", "enabled", "Companion", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AbstractNavigationBottomSheetView extends LinearLayout {
    public static final long ANIMATION_DURATION_MS = 300;
    private boolean mAnimating;
    private boolean mAnimatingCancelled;
    private int mAnimatingTo;
    private boolean mEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractNavigationBottomSheetView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractNavigationBottomSheetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractNavigationBottomSheetView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mEnabled = true;
        this.mAnimatingTo = 8;
    }

    public /* synthetic */ AbstractNavigationBottomSheetView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? -1 : i2);
    }

    public final void animateVisibility(final int visibility) {
        if (this.mAnimating) {
            if (this.mAnimatingTo == visibility) {
                return;
            } else {
                clearAnimation();
            }
        } else if (getVisibility() == visibility) {
            return;
        }
        this.mAnimatingTo = visibility;
        if (this.mEnabled) {
            this.mAnimating = true;
            animate().translationY(visibility != 0 ? getHeight() : 0.0f).alpha(visibility == 0 ? 1.0f : 0.0f).setDuration(300L).setListener(new Animator.AnimatorListener() { // from class: com.amazon.geo.routingv2.ui.views.AbstractNavigationBottomSheetView.animateVisibility.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AbstractNavigationBottomSheetView.this.mAnimatingCancelled = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AbstractNavigationBottomSheetView.this.setVisibility(visibility);
                    if (AbstractNavigationBottomSheetView.this.mAnimatingCancelled) {
                        return;
                    }
                    AbstractNavigationBottomSheetView.this.mAnimating = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AbstractNavigationBottomSheetView.this.setVisibility(0);
                    AbstractNavigationBottomSheetView.this.mAnimatingCancelled = false;
                }
            });
        }
    }

    public final void enable(boolean enabled) {
        if (this.mEnabled != enabled) {
            MLog.i$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("enable: ", enabled), null, null, 12, null);
            setVisibility(enabled ? this.mAnimatingTo : 8);
            this.mEnabled = enabled;
        }
    }
}
