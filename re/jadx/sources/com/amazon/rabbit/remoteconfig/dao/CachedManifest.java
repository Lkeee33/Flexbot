package com.amazon.rabbit.remoteconfig.dao;

import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CachedManifest.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/dao/CachedManifest;", "", "id", "", "version", "", "<init>", "(JLjava/lang/String;)V", "getId", "()J", "getVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CachedManifest {
    private final long id;
    private final String version;

    public CachedManifest(long j2, String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.id = j2;
        this.version = version;
    }

    public static /* synthetic */ CachedManifest copy$default(CachedManifest cachedManifest, long j2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = cachedManifest.id;
        }
        if ((i2 & 2) != 0) {
            str = cachedManifest.version;
        }
        return cachedManifest.copy(j2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final CachedManifest copy(long id, String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new CachedManifest(id, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedManifest)) {
            return false;
        }
        CachedManifest cachedManifest = (CachedManifest) other;
        return this.id == cachedManifest.id && Intrinsics.areEqual(this.version, cachedManifest.version);
    }

    public final long getId() {
        return this.id;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.version.hashCode() + (Long.hashCode(this.id) * 31);
    }

    public String toString() {
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(this.id, "CachedManifest(id=", ", version=", this.version);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
