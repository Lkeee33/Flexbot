package io.ktor.client.plugins;

import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: HttpRedirect.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HttpRedirectKt {
    private static final Set<HttpMethod> ALLOWED_FOR_REDIRECT;
    private static final Logger LOGGER;

    static {
        HttpMethod.Companion companion = HttpMethod.Companion;
        companion.getClass();
        HttpMethod httpMethod = HttpMethod.Get;
        companion.getClass();
        ALLOWED_FOR_REDIRECT = SetsKt__SetsKt.setOf((Object[]) new HttpMethod[]{httpMethod, HttpMethod.Head});
        LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpRedirect");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isRedirect(HttpStatusCode httpStatusCode) {
        int i2 = httpStatusCode.value;
        HttpStatusCode.Companion companion = HttpStatusCode.Companion;
        companion.getClass();
        if (i2 == HttpStatusCode.MovedPermanently.value) {
            return true;
        }
        companion.getClass();
        if (i2 == HttpStatusCode.Found.value) {
            return true;
        }
        companion.getClass();
        if (i2 == HttpStatusCode.TemporaryRedirect.value) {
            return true;
        }
        companion.getClass();
        if (i2 == HttpStatusCode.PermanentRedirect.value) {
            return true;
        }
        companion.getClass();
        return i2 == HttpStatusCode.SeeOther.value;
    }
}
