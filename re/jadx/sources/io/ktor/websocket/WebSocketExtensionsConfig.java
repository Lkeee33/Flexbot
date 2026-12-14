package io.ktor.websocket;

import com.scandit.datacapture.barcode.count.ui.overlay.h;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebSocketExtension.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/WebSocketExtensionsConfig;", "", "<init>", "()V", "ktor-websockets"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WebSocketExtensionsConfig {
    public final ArrayList installers = new ArrayList();
    public final Boolean[] rcv;

    public WebSocketExtensionsConfig() {
        Boolean bool = Boolean.FALSE;
        this.rcv = new Boolean[]{bool, bool, bool};
    }

    public static void install$default(WebSocketExtensionsConfig webSocketExtensionsConfig, WebSocketExtensionFactory extension, Function1 config, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            config = new Function1() { // from class: io.ktor.websocket.WebSocketExtensionsConfig$install$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "$this$null");
                    return Unit.INSTANCE;
                }
            };
        }
        webSocketExtensionsConfig.getClass();
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(config, "config");
        Boolean[] boolArr = webSocketExtensionsConfig.rcv;
        if ((extension.getRsv1() && boolArr[1].booleanValue()) || ((extension.getRsv2() && boolArr[2].booleanValue()) || (extension.getRsv3() && boolArr[3].booleanValue()))) {
            throw new IllegalStateException("Failed to install extension. Please check configured extensions for conflicts.");
        }
        webSocketExtensionsConfig.installers.add(new h(config, 1));
    }
}
