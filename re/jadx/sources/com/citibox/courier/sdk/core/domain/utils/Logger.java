package com.citibox.courier.sdk.core.domain.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\u00020\u0006*\u00020\u0006H\u0002J\f\u0010\f\u001a\u00020\u0006*\u00020\u0006H\u0002J\f\u0010\r\u001a\u00020\u0006*\u00020\u0006H\u0002J\f\u0010\u000e\u001a\u00020\u0006*\u00020\u0006H\u0002¨\u0006\u000f"}, d2 = {"Lcom/citibox/courier/sdk/core/domain/utils/Logger;", "", "()V", "log", "", "message", "", "exception", "", "sensitive", "", "anonymize", "removePhoneNumbers", "removeTokens", "removeUUID", "android-sdk-couriers-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Logger {
    public static final Logger INSTANCE = new Logger();

    private Logger() {
    }

    private final String anonymize(String str) {
        return removeUUID(removeTokens(removePhoneNumbers(str)));
    }

    public static /* synthetic */ void log$default(Logger logger, String str, Throwable th, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        logger.log(str, th, z2);
    }

    private final String removePhoneNumbers(String str) {
        return ExternalValue$$ExternalSyntheticOutline0.m("\\+[0-9]*", str, "+XXXXXXXXXXX");
    }

    private final String removeTokens(String str) {
        return ExternalValue$$ExternalSyntheticOutline0.m("eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9\\.[A-Za-z0-9._-]*", str, "XXXXXXX-XXXXXXX-XXXXXXX-XXXXXXX");
    }

    private final String removeUUID(String str) {
        return ExternalValue$$ExternalSyntheticOutline0.m("[a-f0-9]{8}-[a-f0-9]{4}-4[a-f0-9]{3}-[89aAbB][a-f0-9]{3}-[a-f0-9]{12}", str, "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx");
    }

    public final void log(String message, Throwable exception, boolean sensitive) {
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
