package io.ktor.websocket;

import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeLaserlineViewfinder;
import com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeViewfinder;
import com.scandit.datacapture.core.ui.viewfinder.Viewfinder;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebSocketExtensionHeader.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class WebSocketExtensionHeader implements Viewfinder {
    public final /* synthetic */ int $r8$classId = 1;
    public final Object name;
    public final Object parameters;

    public WebSocketExtensionHeader(NativeLaserlineViewfinder _NativeLaserlineViewfinder) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeLaserlineViewfinder, "_NativeLaserlineViewfinder");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.name = _NativeLaserlineViewfinder;
        NativeViewfinder nativeViewfinderAsViewfinder = _NativeLaserlineViewfinder.asViewfinder();
        Intrinsics.checkNotNullExpressionValue(nativeViewfinderAsViewfinder, "asViewfinder(...)");
        this.parameters = nativeViewfinderAsViewfinder;
    }

    public WebSocketExtensionHeader(String name, ArrayList parameters) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.name = name;
        this.parameters = parameters;
    }

    @Override // com.scandit.datacapture.core.ui.viewfinder.Viewfinder
    public NativeViewfinder _viewfinderImpl() {
        return (NativeViewfinder) this.parameters;
    }

    public String toString() {
        String str;
        switch (this.$r8$classId) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append((String) this.name);
                sb.append(' ');
                ArrayList arrayList = (ArrayList) this.parameters;
                if (arrayList.isEmpty()) {
                    str = "";
                } else {
                    str = ", " + CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
                }
                sb.append(str);
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
