package com.scandit.datacapture.core.internal.sdk.extensions;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes19.dex */
public final class ViewExtensionsKt$special$$inlined$Iterable$1 implements Iterable<View>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f7041a;

    public ViewExtensionsKt$special$$inlined$Iterable$1(ViewGroup viewGroup) {
        this.f7041a = viewGroup;
    }

    @Override // java.lang.Iterable
    public final Iterator<View> iterator() {
        ViewGroup viewGroup = this.f7041a;
        return new ViewExtensionsKt$children$1$1(new Ref$IntRef(), viewGroup.getChildCount(), viewGroup);
    }
}
