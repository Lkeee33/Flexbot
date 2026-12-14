package io.ktor.http;

import androidx.room.InvalidationTracker$Companion$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CookieUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class InvalidCookieDateException extends IllegalStateException {
    /* JADX WARN: Illegal instructions before constructor call */
    public InvalidCookieDateException(String str, String str2) {
        StringBuilder sbM = InvalidationTracker$Companion$$ExternalSyntheticOutline0.m(str, "data", str2, "reason", "Failed to parse date string: \"");
        sbM.append(str);
        sbM.append("\". Reason: \"");
        sbM.append(str2);
        sbM.append('\"');
        super(sbM.toString());
    }
}
