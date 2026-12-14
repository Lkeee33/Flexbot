package io.ktor.http;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ContentTypes.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BadContentTypeFormatException extends Exception {
    public BadContentTypeFormatException(String str) {
        super(CursorUtil$$ExternalSyntheticOutline0.m(str, "value", "Bad Content-Type format: ", str));
    }
}
