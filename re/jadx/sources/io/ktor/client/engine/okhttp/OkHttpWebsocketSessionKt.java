package io.ktor.client.engine.okhttp;

import io.ktor.websocket.CloseReason;

/* JADX INFO: compiled from: OkHttpWebsocketSession.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OkHttpWebsocketSessionKt {
    private static final CloseReason DEFAULT_CLOSE_REASON_ERROR = new CloseReason(CloseReason.Codes.INTERNAL_ERROR, "Client failure");

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isReserved(CloseReason closeReason) {
        CloseReason.Codes.Companion companion = CloseReason.Codes.INSTANCE;
        short s2 = closeReason.code;
        companion.getClass();
        CloseReason.Codes codes = (CloseReason.Codes) CloseReason.Codes.byCodeMap.get(Short.valueOf(s2));
        return codes == null || codes == CloseReason.Codes.CLOSED_ABNORMALLY;
    }
}
