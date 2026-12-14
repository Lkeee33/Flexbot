package com.scandit.datacapture.core.ui.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes19.dex */
public final class SpringAnimation extends DynamicAnimation<SpringAnimation> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SpringForce f7428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f7429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7430o;

    public SpringAnimation(TextView textView, DynamicAnimation.ViewProperty viewProperty) {
        super(textView, viewProperty);
        this.f7428m = null;
        this.f7429n = Float.MAX_VALUE;
        this.f7430o = false;
    }

    public final void animateToFinalPosition(float f2) {
        if (this.f7423f) {
            this.f7429n = f2;
            return;
        }
        if (this.f7428m == null) {
            this.f7428m = new SpringForce(f2);
        }
        SpringForce springForce = this.f7428m;
        double d2 = f2;
        springForce.f7439i = d2;
        double d3 = (float) d2;
        if (d3 > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d3 < -3.4028235E38f) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.f7425j * 0.75f);
        springForce.f7434d = dAbs;
        springForce.f7435e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z2 = this.f7423f;
        if (z2 || z2) {
            return;
        }
        this.f7423f = true;
        if (!this.f7420c) {
            this.f7419b = this.f7422e.getValue(this.f7421d);
        }
        float f3 = this.f7419b;
        if (f3 > Float.MAX_VALUE || f3 < -3.4028235E38f) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = d.f7445g;
        if (threadLocal.get() == null) {
            threadLocal.set(new d());
        }
        d dVar = (d) threadLocal.get();
        ArrayList arrayList = dVar.f7447b;
        if (arrayList.size() == 0) {
            if (dVar.f7449d == null) {
                dVar.f7449d = new c(dVar.f7448c);
            }
            c cVar = dVar.f7449d;
            cVar.f7443b.postFrameCallback(cVar.f7444c);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void skipToEnd() {
        if (this.f7428m.f7432b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f7423f) {
            this.f7430o = true;
        }
    }
}
