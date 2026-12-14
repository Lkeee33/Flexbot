package com.amazon.rabbit.chat.animation;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.amazon.rabbit.route.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypingIndicatorAnimator.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/chat/animation/TypingIndicatorAnimator;", "", "<init>", "()V", "animators", "", "Landroid/animation/ObjectAnimator;", "startAnimation", "", "container", "Landroid/view/ViewGroup;", "animateDot", "dot", "Landroid/view/View;", "delayMs", "", "stopAnimation", "Companion", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TypingIndicatorAnimator {
    private static final long ANIMATION_DURATION_MS = 600;
    private static final float BOUNCE_HEIGHT_DP = -2.0f;
    private static final long DOT_STAGGER_DELAY_MS = 200;
    private static final float MAX_ALPHA = 1.0f;
    private static final float MIN_ALPHA = 0.3f;
    private final List<ObjectAnimator> animators = new ArrayList();

    private final void animateDot(View dot, long delayMs) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dot, "alpha", 0.3f, 1.0f);
        objectAnimatorOfFloat.setDuration(ANIMATION_DURATION_MS);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setStartDelay(delayMs);
        List<ObjectAnimator> list = this.animators;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
        objectAnimatorOfFloat.start();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dot, "translationY", 0.0f, BOUNCE_HEIGHT_DP);
        objectAnimatorOfFloat2.setDuration(ANIMATION_DURATION_MS);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat2.setStartDelay(delayMs);
        List<ObjectAnimator> list2 = this.animators;
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        list2.add(objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.start();
    }

    public final void startAnimation(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        stopAnimation();
        View viewFindViewById = container.findViewById(R.id.typingDot1);
        View viewFindViewById2 = container.findViewById(R.id.typingDot2);
        View viewFindViewById3 = container.findViewById(R.id.typingDot3);
        if (viewFindViewById == null || viewFindViewById2 == null || viewFindViewById3 == null) {
            return;
        }
        for (View view : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{viewFindViewById, viewFindViewById2, viewFindViewById3})) {
            view.setAlpha(1.0f);
            view.setTranslationY(0.0f);
        }
        animateDot(viewFindViewById, 0L);
        animateDot(viewFindViewById2, 200L);
        animateDot(viewFindViewById3, 400L);
    }

    public final void stopAnimation() {
        Iterator<T> it = this.animators.iterator();
        while (it.hasNext()) {
            ((ObjectAnimator) it.next()).cancel();
        }
        this.animators.clear();
    }
}
