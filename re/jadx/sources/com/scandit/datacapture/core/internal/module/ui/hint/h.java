package com.scandit.datacapture.core.internal.module.ui.hint;

import com.scandit.datacapture.core.ui.animation.DynamicAnimation;
import com.scandit.datacapture.core.ui.animation.SpringAnimation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes19.dex */
public final class h implements DynamicAnimation.OnAnimationEndListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpringAnimation f6875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3162e f6876b;

    public h(SpringAnimation springAnimation, C3162e c3162e) {
        this.f6875a = springAnimation;
        this.f6876b = c3162e;
    }

    @Override // com.scandit.datacapture.core.ui.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd() {
        ArrayList arrayList = this.f6875a.f7426k;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
        this.f6876b.invoke();
    }
}
