package com.scandit.datacapture.core.internal.module.source;

import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData;
import java.util.LinkedHashMap;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Stack f6419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f6420c;

    public K(int i2) {
        this.f6418a = i2;
        Stack stack = new Stack();
        this.f6419b = stack;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f6420c = linkedHashMap;
        stack.clear();
        linkedHashMap.clear();
        for (int i3 = 0; i3 < i2; i3++) {
            NativeCameraFrameData nativeCameraFrameDataCreateEmpty = NativeCameraFrameData.createEmpty();
            this.f6419b.push(nativeCameraFrameDataCreateEmpty);
            LinkedHashMap linkedHashMap2 = this.f6420c;
            Intrinsics.checkNotNull(nativeCameraFrameDataCreateEmpty);
            NativeFrameData nativeFrameDataAsFrameData = nativeCameraFrameDataCreateEmpty.asFrameData();
            Intrinsics.checkNotNullExpressionValue(nativeFrameDataAsFrameData, "asFrameData(...)");
            linkedHashMap2.put(nativeCameraFrameDataCreateEmpty, nativeFrameDataAsFrameData);
        }
    }
}
