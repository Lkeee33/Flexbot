package com.scandit.datacapture.core.ui.animation;

import android.view.View;
import com.scandit.datacapture.core.ui.animation.DynamicAnimation;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes19.dex */
public abstract class DynamicAnimation<T extends DynamicAnimation<T>> implements b {
    public static final float MIN_VISIBLE_CHANGE_ALPHA = 0.00390625f;
    public static final float MIN_VISIBLE_CHANGE_PIXELS = 1.0f;
    public static final float MIN_VISIBLE_CHANGE_ROTATION_DEGREES = 0.1f;
    public static final float MIN_VISIBLE_CHANGE_SCALE = 0.002f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FloatPropertyCompat f7422e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f7425j;
    public static final ViewProperty TRANSLATION_X = new k();
    public static final ViewProperty TRANSLATION_Y = new l();
    public static final ViewProperty TRANSLATION_Z = new m();
    public static final ViewProperty SCALE_X = new n();
    public static final ViewProperty SCALE_Y = new o();
    public static final ViewProperty ROTATION = new p();
    public static final ViewProperty ROTATION_X = new q();
    public static final ViewProperty ROTATION_Y = new r();
    public static final ViewProperty X = new s();
    public static final ViewProperty Y = new e();
    public static final ViewProperty Z = new f();
    public static final ViewProperty ALPHA = new g();
    public static final ViewProperty SCROLL_X = new h();
    public static final ViewProperty SCROLL_Y = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7418a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7419b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7420c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7423f = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7424i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f7426k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f7427l = new ArrayList();

    public interface OnAnimationEndListener {
        void onAnimationEnd();
    }

    public interface OnAnimationUpdateListener {
        void onAnimationUpdate();
    }

    public static abstract class ViewProperty extends FloatPropertyCompat<View> {
    }

    public DynamicAnimation(Object obj, FloatPropertyCompat floatPropertyCompat) {
        this.f7421d = obj;
        this.f7422e = floatPropertyCompat;
        if (floatPropertyCompat == ROTATION || floatPropertyCompat == ROTATION_X || floatPropertyCompat == ROTATION_Y) {
            this.f7425j = 0.1f;
            return;
        }
        if (floatPropertyCompat == ALPHA) {
            this.f7425j = 0.00390625f;
        } else if (floatPropertyCompat == SCALE_X || floatPropertyCompat == SCALE_Y) {
            this.f7425j = 0.00390625f;
        } else {
            this.f7425j = 1.0f;
        }
    }

    @Override // com.scandit.datacapture.core.ui.animation.b
    public final boolean doAnimationFrame(long j2) {
        ArrayList arrayList;
        long j3 = this.f7424i;
        Object obj = this.f7421d;
        FloatPropertyCompat floatPropertyCompat = this.f7422e;
        boolean z2 = true;
        ArrayList arrayList2 = this.f7427l;
        if (j3 == 0) {
            this.f7424i = j2;
            floatPropertyCompat.setValue(obj, this.f7419b);
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                if (arrayList2.get(i2) != null) {
                    ((OnAnimationUpdateListener) arrayList2.get(i2)).onAnimationUpdate();
                }
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                if (arrayList2.get(size) == null) {
                    arrayList2.remove(size);
                }
            }
            return false;
        }
        long j4 = j2 - j3;
        this.f7424i = j2;
        SpringAnimation springAnimation = (SpringAnimation) this;
        if (springAnimation.f7430o) {
            float f2 = springAnimation.f7429n;
            if (f2 != Float.MAX_VALUE) {
                springAnimation.f7428m.f7439i = f2;
                springAnimation.f7429n = Float.MAX_VALUE;
            }
            springAnimation.f7419b = (float) springAnimation.f7428m.f7439i;
            springAnimation.f7418a = 0.0f;
            springAnimation.f7430o = false;
            z2 = true;
        } else {
            if (springAnimation.f7429n != Float.MAX_VALUE) {
                springAnimation.f7428m.getClass();
                long j5 = j4 / 2;
                t tVarA = springAnimation.f7428m.a(springAnimation.f7419b, springAnimation.f7418a, j5);
                SpringForce springForce = springAnimation.f7428m;
                springForce.f7439i = springAnimation.f7429n;
                springAnimation.f7429n = Float.MAX_VALUE;
                t tVarA2 = springForce.a(tVarA.f7452a, tVarA.f7453b, j5);
                springAnimation.f7419b = tVarA2.f7452a;
                springAnimation.f7418a = tVarA2.f7453b;
            } else {
                t tVarA3 = springAnimation.f7428m.a(springAnimation.f7419b, springAnimation.f7418a, j4);
                springAnimation.f7419b = tVarA3.f7452a;
                springAnimation.f7418a = tVarA3.f7453b;
            }
            float fMax = Math.max(springAnimation.f7419b, -3.4028235E38f);
            springAnimation.f7419b = fMax;
            float fMin = Math.min(fMax, Float.MAX_VALUE);
            springAnimation.f7419b = fMin;
            float f3 = springAnimation.f7418a;
            SpringForce springForce2 = springAnimation.f7428m;
            springForce2.getClass();
            if (Math.abs(f3) >= springForce2.f7435e || Math.abs(fMin - ((float) springForce2.f7439i)) >= springForce2.f7434d) {
                z2 = false;
            } else {
                springAnimation.f7419b = (float) springAnimation.f7428m.f7439i;
                springAnimation.f7418a = 0.0f;
                z2 = z2;
            }
        }
        float fMin2 = Math.min(this.f7419b, Float.MAX_VALUE);
        this.f7419b = fMin2;
        float fMax2 = Math.max(fMin2, -3.4028235E38f);
        this.f7419b = fMax2;
        floatPropertyCompat.setValue(obj, fMax2);
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            if (arrayList2.get(i3) != null) {
                ((OnAnimationUpdateListener) arrayList2.get(i3)).onAnimationUpdate();
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            if (arrayList2.get(size2) == null) {
                arrayList2.remove(size2);
            }
        }
        if (z2) {
            this.f7423f = false;
            ThreadLocal threadLocal = d.f7445g;
            if (threadLocal.get() == null) {
                threadLocal.set(new d());
            }
            d dVar = (d) threadLocal.get();
            HashMap map = dVar.f7446a;
            ArrayList arrayList3 = dVar.f7447b;
            map.remove(this);
            int iIndexOf = arrayList3.indexOf(this);
            if (iIndexOf >= 0) {
                arrayList3.set(iIndexOf, null);
                dVar.f7451f = z2;
            }
            this.f7424i = 0L;
            this.f7420c = false;
            int i4 = 0;
            while (true) {
                arrayList = this.f7426k;
                if (i4 >= arrayList.size()) {
                    break;
                }
                if (arrayList.get(i4) != null) {
                    ((OnAnimationEndListener) arrayList.get(i4)).onAnimationEnd();
                }
                i4++;
            }
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                if (arrayList.get(size3) == null) {
                    arrayList.remove(size3);
                }
            }
        }
        return z2;
    }
}
