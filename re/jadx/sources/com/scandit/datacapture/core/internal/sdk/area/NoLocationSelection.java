package com.scandit.datacapture.core.internal.sdk.area;

import com.scandit.datacapture.core.area.LocationSelection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/area/NoLocationSelection;", "", "<init>", "()V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NoLocationSelection implements LocationSelection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NoLocationSelectionProxyAdapter f6955a;

    public NoLocationSelection() {
        NativeNoLocationSelection impl = NativeNoLocationSelection.create();
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f6955a = new NoLocationSelectionProxyAdapter(impl);
    }

    @Override // com.scandit.datacapture.core.area.LocationSelection
    public final NativeLocationSelection _locationSelectionImpl() {
        return this.f6955a.f6957c;
    }
}
