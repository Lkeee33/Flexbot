package com.amazon.rabbit.android.raus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetadataStorage.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/raus/Info;", "", "name", "", "version", "Lcom/amazon/rabbit/android/raus/CompleteVersion;", Constants.URL_ENCODING, "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/raus/CompleteVersion;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getVersion", "()Lcom/amazon/rabbit/android/raus/CompleteVersion;", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Info {
    private final String name;
    private final String url;
    private final CompleteVersion version;

    public Info(String name, CompleteVersion version, String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(url, "url");
        this.name = name;
        this.version = version;
        this.url = url;
    }

    public static /* synthetic */ Info copy$default(Info info, String str, CompleteVersion completeVersion, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = info.name;
        }
        if ((i2 & 2) != 0) {
            completeVersion = info.version;
        }
        if ((i2 & 4) != 0) {
            str2 = info.url;
        }
        return info.copy(str, completeVersion, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CompleteVersion getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final Info copy(String name, CompleteVersion version, String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(url, "url");
        return new Info(name, version, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Info)) {
            return false;
        }
        Info info = (Info) other;
        return Intrinsics.areEqual(this.name, info.name) && Intrinsics.areEqual(this.version, info.version) && Intrinsics.areEqual(this.url, info.url);
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final CompleteVersion getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.url.hashCode() + ((this.version.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.name;
        CompleteVersion completeVersion = this.version;
        String str2 = this.url;
        StringBuilder sb = new StringBuilder("Info(name=");
        sb.append(str);
        sb.append(", version=");
        sb.append(completeVersion);
        sb.append(", url=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
