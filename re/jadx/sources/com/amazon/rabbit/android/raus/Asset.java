package com.amazon.rabbit.android.raus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetReader.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/raus/Asset;", "", "name", "", "version", "Lcom/amazon/rabbit/android/raus/CompleteVersion;", "data", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/raus/CompleteVersion;[B)V", "getName", "()Ljava/lang/String;", "getVersion", "()Lcom/amazon/rabbit/android/raus/CompleteVersion;", "getData", "()[B", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Asset {
    private final byte[] data;
    private final String name;
    private final CompleteVersion version;

    public Asset(String name, CompleteVersion version, byte[] data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(data, "data");
        this.name = name;
        this.version = version;
        this.data = data;
    }

    public static /* synthetic */ Asset copy$default(Asset asset, String str, CompleteVersion completeVersion, byte[] bArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = asset.name;
        }
        if ((i2 & 2) != 0) {
            completeVersion = asset.version;
        }
        if ((i2 & 4) != 0) {
            bArr = asset.data;
        }
        return asset.copy(str, completeVersion, bArr);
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
    public final byte[] getData() {
        return this.data;
    }

    public final Asset copy(String name, CompleteVersion version, byte[] data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(data, "data");
        return new Asset(name, version, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Asset)) {
            return false;
        }
        Asset asset = (Asset) other;
        return Intrinsics.areEqual(this.name, asset.name) && Intrinsics.areEqual(this.version, asset.version) && Intrinsics.areEqual(this.data, asset.data);
    }

    public final byte[] getData() {
        return this.data;
    }

    public final String getName() {
        return this.name;
    }

    public final CompleteVersion getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Arrays.hashCode(this.data) + ((this.version.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.name;
        CompleteVersion completeVersion = this.version;
        String string = Arrays.toString(this.data);
        StringBuilder sb = new StringBuilder("Asset(name=");
        sb.append(str);
        sb.append(", version=");
        sb.append(completeVersion);
        sb.append(", data=");
        return G$$ExternalSyntheticOutline0.m(sb, string, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
