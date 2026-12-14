package io.ktor.http;

import a.F$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.HttpVersion;

/* JADX INFO: compiled from: HttpProtocolVersion.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HttpProtocolVersion {
    public final int major;
    public final int minor;
    public final String name;
    public static final Companion Companion = new Companion(0);
    private static final HttpProtocolVersion HTTP_2_0 = new HttpProtocolVersion(HttpVersion.HTTP, 2, 0);
    private static final HttpProtocolVersion HTTP_1_1 = new HttpProtocolVersion(HttpVersion.HTTP, 1, 1);
    private static final HttpProtocolVersion HTTP_1_0 = new HttpProtocolVersion(HttpVersion.HTTP, 1, 0);
    private static final HttpProtocolVersion SPDY_3 = new HttpProtocolVersion("SPDY", 3, 0);
    private static final HttpProtocolVersion QUIC = new HttpProtocolVersion("QUIC", 1, 0);

    /* JADX INFO: compiled from: HttpProtocolVersion.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/HttpProtocolVersion$Companion;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public HttpProtocolVersion(String name, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.major = i2;
        this.minor = i3;
    }

    public static HttpProtocolVersion copy$default(HttpProtocolVersion httpProtocolVersion, String name, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            name = httpProtocolVersion.name;
        }
        if ((i4 & 2) != 0) {
            i2 = httpProtocolVersion.major;
        }
        if ((i4 & 4) != 0) {
            i3 = httpProtocolVersion.minor;
        }
        httpProtocolVersion.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new HttpProtocolVersion(name, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpProtocolVersion)) {
            return false;
        }
        HttpProtocolVersion httpProtocolVersion = (HttpProtocolVersion) obj;
        return Intrinsics.areEqual(this.name, httpProtocolVersion.name) && this.major == httpProtocolVersion.major && this.minor == httpProtocolVersion.minor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.minor) + F$$ExternalSyntheticOutline0.m(this.major, this.name.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.name + '/' + this.major + '.' + this.minor;
    }
}
