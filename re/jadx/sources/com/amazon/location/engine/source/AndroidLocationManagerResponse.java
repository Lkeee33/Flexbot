package com.amazon.location.engine.source;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidLocationManagerResponse.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/location/engine/source/AndroidLocationManagerResponse;", "", "provider", "", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "getProvider", "()Ljava/lang/String;", "getError", "()Ljava/lang/Exception;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AndroidLocationManagerResponse {
    private final Exception error;
    private final String provider;

    public AndroidLocationManagerResponse(String provider, Exception exc) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
        this.error = exc;
    }

    public /* synthetic */ AndroidLocationManagerResponse(String str, Exception exc, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : exc);
    }

    public static /* synthetic */ AndroidLocationManagerResponse copy$default(AndroidLocationManagerResponse androidLocationManagerResponse, String str, Exception exc, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = androidLocationManagerResponse.provider;
        }
        if ((i2 & 2) != 0) {
            exc = androidLocationManagerResponse.error;
        }
        return androidLocationManagerResponse.copy(str, exc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Exception getError() {
        return this.error;
    }

    public final AndroidLocationManagerResponse copy(String provider, Exception error) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AndroidLocationManagerResponse(provider, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidLocationManagerResponse)) {
            return false;
        }
        AndroidLocationManagerResponse androidLocationManagerResponse = (AndroidLocationManagerResponse) other;
        return Intrinsics.areEqual(this.provider, androidLocationManagerResponse.provider) && Intrinsics.areEqual(this.error, androidLocationManagerResponse.error);
    }

    public final Exception getError() {
        return this.error;
    }

    public final String getProvider() {
        return this.provider;
    }

    public int hashCode() {
        int iHashCode = this.provider.hashCode() * 31;
        Exception exc = this.error;
        return iHashCode + (exc == null ? 0 : exc.hashCode());
    }

    public String toString() {
        return "AndroidLocationManagerResponse(provider=" + this.provider + ", error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
