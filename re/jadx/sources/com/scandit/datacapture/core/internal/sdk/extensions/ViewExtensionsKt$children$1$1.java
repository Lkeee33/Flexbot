package com.scandit.datacapture.core.internal.sdk.extensions;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes19.dex */
public final class ViewExtensionsKt$children$1$1 implements Iterator<View>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f7038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f7040c;

    public ViewExtensionsKt$children$1$1(Ref$IntRef ref$IntRef, int i2, ViewGroup viewGroup) {
        this.f7038a = ref$IntRef;
        this.f7039b = i2;
        this.f7040c = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7038a.element < this.f7039b;
    }

    @Override // java.util.Iterator
    public final View next() {
        Ref$IntRef ref$IntRef = this.f7038a;
        try {
            View childAt = this.f7040c.getChildAt(ref$IntRef.element);
            ref$IntRef.element++;
            Intrinsics.checkNotNull(childAt);
            return childAt;
        } catch (Throwable unused) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
