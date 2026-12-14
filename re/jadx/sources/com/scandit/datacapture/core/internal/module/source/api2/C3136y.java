package com.scandit.datacapture.core.internal.module.source.api2;

import android.util.Rational;
import android.util.Size;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.api2.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3136y implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f6630a;

    public C3136y(float f2) {
        this.f6630a = f2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Size size = (Size) obj;
        float fFloatValue = new Rational(size.getWidth(), size.getHeight()).floatValue();
        float f2 = this.f6630a;
        Size size2 = (Size) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(Math.abs(f2 - fFloatValue)), Float.valueOf(Math.abs(f2 - new Rational(size2.getWidth(), size2.getHeight()).floatValue())));
    }
}
