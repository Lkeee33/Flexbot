package com.amazon.rabbit.android.raus.model;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RausRequest.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/raus/model/RausResponse;", "", "name", "", "version", Constants.URL_ENCODING, "statusCode", "", "errorMessage", "etag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getVersion", "getUrl", "getStatusCode", "()I", "getErrorMessage", "getEtag", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RausResponse {
    private final String errorMessage;
    private final String etag;
    private final String name;
    private final int statusCode;
    private final String url;
    private final String version;

    public RausResponse(String name, String version, String str, int i2, String str2, String str3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        this.name = name;
        this.version = version;
        this.url = str;
        this.statusCode = i2;
        this.errorMessage = str2;
        this.etag = str3;
    }

    public static /* synthetic */ RausResponse copy$default(RausResponse rausResponse, String str, String str2, String str3, int i2, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = rausResponse.name;
        }
        if ((i3 & 2) != 0) {
            str2 = rausResponse.version;
        }
        if ((i3 & 4) != 0) {
            str3 = rausResponse.url;
        }
        if ((i3 & 8) != 0) {
            i2 = rausResponse.statusCode;
        }
        if ((i3 & 16) != 0) {
            str4 = rausResponse.errorMessage;
        }
        if ((i3 & 32) != 0) {
            str5 = rausResponse.etag;
        }
        String str6 = str4;
        String str7 = str5;
        return rausResponse.copy(str, str2, str3, i2, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    public final RausResponse copy(String name, String version, String url, int statusCode, String errorMessage, String etag) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        return new RausResponse(name, version, url, statusCode, errorMessage, etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RausResponse)) {
            return false;
        }
        RausResponse rausResponse = (RausResponse) other;
        return Intrinsics.areEqual(this.name, rausResponse.name) && Intrinsics.areEqual(this.version, rausResponse.version) && Intrinsics.areEqual(this.url, rausResponse.url) && this.statusCode == rausResponse.statusCode && Intrinsics.areEqual(this.errorMessage, rausResponse.errorMessage) && Intrinsics.areEqual(this.etag, rausResponse.etag);
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final String getName() {
        return this.name;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.version);
        String str = this.url;
        int iM2 = F$$ExternalSyntheticOutline0.m(this.statusCode, (iM + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.errorMessage;
        int iHashCode = (iM2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.etag;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.version;
        String str3 = this.url;
        int i2 = this.statusCode;
        String str4 = this.errorMessage;
        String str5 = this.etag;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RausResponse(name=", str, ", version=", str2, ", url=");
        F$$ExternalSyntheticOutline3.m(i2, str3, ", statusCode=", ", errorMessage=", sbM);
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str4, ", etag=", str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
