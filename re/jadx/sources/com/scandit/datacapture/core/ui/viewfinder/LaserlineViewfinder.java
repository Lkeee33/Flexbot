package com.scandit.datacapture.core.ui.viewfinder;

import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeLaserlineViewfinder;
import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeViewfinder;
import io.ktor.websocket.WebSocketExtensionHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/scandit/datacapture/core/ui/viewfinder/LaserlineViewfinder;", "Lcom/scandit/datacapture/core/ui/viewfinder/Viewfinder;", "", "<init>", "()V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LaserlineViewfinder implements Viewfinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebSocketExtensionHeader f7563a;

    public LaserlineViewfinder() {
        NativeLaserlineViewfinder impl = NativeLaserlineViewfinder.create();
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f7563a = new WebSocketExtensionHeader(impl);
    }

    @Override // com.scandit.datacapture.core.ui.viewfinder.Viewfinder
    public final NativeViewfinder _viewfinderImpl() {
        return (NativeViewfinder) this.f7563a.parameters;
    }
}
