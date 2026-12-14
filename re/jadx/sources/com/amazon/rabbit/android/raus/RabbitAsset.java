package com.amazon.rabbit.android.raus;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.common.util.UriUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SqlRausRepositoryImpl.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/raus/RabbitAsset;", "", "name", "", "major_version", "", UriUtil.LOCAL_ASSET_SCHEME, "etag", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getMajor_version", "()I", "getAsset", "getEtag", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RabbitAsset {
    private final String asset;
    private final String etag;
    private final int major_version;
    private final String name;

    public RabbitAsset(String name, int i2, String asset, String etag) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(etag, "etag");
        this.name = name;
        this.major_version = i2;
        this.asset = asset;
        this.etag = etag;
    }

    public static /* synthetic */ RabbitAsset copy$default(RabbitAsset rabbitAsset, String str, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = rabbitAsset.name;
        }
        if ((i3 & 2) != 0) {
            i2 = rabbitAsset.major_version;
        }
        if ((i3 & 4) != 0) {
            str2 = rabbitAsset.asset;
        }
        if ((i3 & 8) != 0) {
            str3 = rabbitAsset.etag;
        }
        return rabbitAsset.copy(str, i2, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMajor_version() {
        return this.major_version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAsset() {
        return this.asset;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    public final RabbitAsset copy(String name, int major_version, String asset, String etag) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(etag, "etag");
        return new RabbitAsset(name, major_version, asset, etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RabbitAsset)) {
            return false;
        }
        RabbitAsset rabbitAsset = (RabbitAsset) other;
        return Intrinsics.areEqual(this.name, rabbitAsset.name) && this.major_version == rabbitAsset.major_version && Intrinsics.areEqual(this.asset, rabbitAsset.asset) && Intrinsics.areEqual(this.etag, rabbitAsset.etag);
    }

    public final String getAsset() {
        return this.asset;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final int getMajor_version() {
        return this.major_version;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.etag.hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.major_version, this.name.hashCode() * 31, 31), 31, this.asset);
    }

    public String toString() {
        String str = this.name;
        int i2 = this.major_version;
        return C0742g$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "RabbitAsset(name=", str, ", major_version=", ", asset="), this.asset, ", etag=", this.etag, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
