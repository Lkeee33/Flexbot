package com.scandit.datacapture.core.internal.module.https.scandit.client;

import com.scandit.datacapture.core.internal.module.https.scandit.C3112v;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes19.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3112v f6370a;

    public j(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(message, "message");
        C3112v error = new C3112v(new IOException(message));
        Intrinsics.checkNotNullParameter(error, "error");
        this.f6370a = error;
    }

    public final String toString() {
        return "Block{error=" + this.f6370a.getMessage() + AbstractJsonLexerKt.END_OBJ;
    }
}
