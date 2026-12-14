package aws.smithy.kotlin.runtime.client.endpoints.functions;

import a.c$$ExternalSyntheticOutline0;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Functions.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Url {
    public final String authority;
    public final boolean isIp;
    public final String normalizedPath;
    public final String path;
    public final String scheme;

    public Url(String scheme, String authority, String path, String normalizedPath, boolean z2) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(normalizedPath, "normalizedPath");
        this.scheme = scheme;
        this.authority = authority;
        this.path = path;
        this.normalizedPath = normalizedPath;
        this.isIp = z2;
    }

    public static Url copy$default(Url url, String scheme, String authority, String path, String normalizedPath, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scheme = url.scheme;
        }
        if ((i2 & 2) != 0) {
            authority = url.authority;
        }
        if ((i2 & 4) != 0) {
            path = url.path;
        }
        if ((i2 & 8) != 0) {
            normalizedPath = url.normalizedPath;
        }
        if ((i2 & 16) != 0) {
            z2 = url.isIp;
        }
        boolean z3 = z2;
        url.getClass();
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(normalizedPath, "normalizedPath");
        String str = path;
        return new Url(scheme, authority, str, normalizedPath, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Url)) {
            return false;
        }
        Url url = (Url) obj;
        return Intrinsics.areEqual(this.scheme, url.scheme) && Intrinsics.areEqual(this.authority, url.authority) && Intrinsics.areEqual(this.path, url.path) && Intrinsics.areEqual(this.normalizedPath, url.normalizedPath) && this.isIp == url.isIp;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isIp) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.scheme.hashCode() * 31, 31, this.authority), 31, this.path), 31, this.normalizedPath);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Url(scheme=");
        sb.append(this.scheme);
        sb.append(", authority=");
        sb.append(this.authority);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", normalizedPath=");
        sb.append(this.normalizedPath);
        sb.append(", isIp=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.isIp);
    }
}
