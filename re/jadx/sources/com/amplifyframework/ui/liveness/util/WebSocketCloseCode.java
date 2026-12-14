package com.amplifyframework.ui.liveness.util;

import androidx.media3.common.PlaybackException;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WebSocketCloseCode.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amplifyframework/ui/liveness/util/WebSocketCloseCode;", "", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "TIMEOUT", "CANCELED", "RUNTIME_ERROR", "DISPOSED", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum WebSocketCloseCode {
    TIMEOUT(4001),
    CANCELED(4003),
    RUNTIME_ERROR(PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED),
    DISPOSED(4008);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int code;

    WebSocketCloseCode(int i2) {
        this.code = i2;
    }

    public static EnumEntries<WebSocketCloseCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
