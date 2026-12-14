package com.amazon.identity.auth.device.framework;

import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.env.EnvironmentUtils;
import com.amazon.identity.auth.device.mb;
import com.amazon.identity.auth.device.n2;
import com.amazon.identity.auth.device.o5;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.wc;
import com.amazon.identity.kcpsdk.common.BackoffException;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class RetryLogic {

    /* JADX INFO: compiled from: DCP */
    public enum RetryErrorMessageFromServerSide {
        InvalidJSON("Backend service returns invalid JSON"),
        ServerInternalError("Backend service returns error code 500 to 599"),
        BackoffError("Request is within backoff interval");

        private String mReason;

        static {
            Locale locale = Locale.ENGLISH;
        }

        RetryErrorMessageFromServerSide(String str) {
            this.mReason = str;
        }

        public String getReason() {
            return this.mReason;
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RetryErrorMessageFromServerSide f1690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IOException f1691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1692c = true;

        public a() {
        }

        public a(RetryErrorMessageFromServerSide retryErrorMessageFromServerSide) {
            this.f1690a = retryErrorMessageFromServerSide;
        }

        public a(IOException iOException) {
            this.f1691b = iOException;
        }

        public final IOException a() {
            return this.f1691b;
        }

        public final RetryErrorMessageFromServerSide b() {
            return this.f1690a;
        }

        public final boolean c() {
            RetryErrorMessageFromServerSide retryErrorMessageFromServerSide = this.f1690a;
            return retryErrorMessageFromServerSide != null && retryErrorMessageFromServerSide.equals(RetryErrorMessageFromServerSide.BackoffError);
        }

        public final boolean d() {
            return this.f1692c;
        }
    }

    public static void a(HttpURLConnection httpURLConnection) {
        int iB;
        n2 n2VarB = o5.b(httpURLConnection.getURL());
        if (n2VarB != null && (iB = n2VarB.b()) > 0 && EnvironmentUtils.getInstance().startWithPandaPrefix(httpURLConnection.getURL().getHost())) {
            httpURLConnection.addRequestProperty("x-amzn-identity-retry-attempt", Integer.toString(iB));
        }
    }

    public static void a(URL url) throws BackoffException {
        n2 n2VarB = o5.b(url);
        if (n2VarB == null || !n2VarB.c()) {
            return;
        }
        n2 n2VarB2 = o5.b(url);
        String str = url.getHost() + url.getPath();
        Locale locale = Locale.ENGLISH;
        o7.c("RetryLogic", "BackoffException:" + str);
        if (n2VarB2 == null) {
            throw new BackoffException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("MAP run in to a rare race condition during backoff interval, this call is backed off but ", url.getHost(), " server is back to available after this point."), n2VarB);
        }
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(n2VarB2.a() - System.currentTimeMillis(), "Service ", url.getHost(), " is unavailable and MAP is applying backoff, please retry after ");
        sbM.append(" ms.");
        throw new BackoffException(sbM.toString(), n2VarB);
    }

    public static int b(HttpURLConnection httpURLConnection) throws IOException {
        a(httpURLConnection.getURL());
        int responseCode = httpURLConnection.getResponseCode();
        o5.a(responseCode, httpURLConnection.getURL());
        return responseCode;
    }

    public abstract a a(mb mbVar, int i2, wc wcVar);
}
