package com.amazon.rabbit.android.raus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Updater.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/raus/AssetSource;", "", "name", "", "version", "Lcom/amazon/rabbit/android/raus/CompleteVersion;", "readable", "Lcom/amazon/rabbit/android/raus/AssetReader;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/raus/CompleteVersion;Lcom/amazon/rabbit/android/raus/AssetReader;)V", "getName", "()Ljava/lang/String;", "getVersion", "()Lcom/amazon/rabbit/android/raus/CompleteVersion;", "getReadable", "()Lcom/amazon/rabbit/android/raus/AssetReader;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AssetSource {
    private final String name;
    private final AssetReader readable;
    private final CompleteVersion version;

    public AssetSource(String name, CompleteVersion version, AssetReader readable) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(readable, "readable");
        this.name = name;
        this.version = version;
        this.readable = readable;
    }

    public static /* synthetic */ AssetSource copy$default(AssetSource assetSource, String str, CompleteVersion completeVersion, AssetReader assetReader, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = assetSource.name;
        }
        if ((i2 & 2) != 0) {
            completeVersion = assetSource.version;
        }
        if ((i2 & 4) != 0) {
            assetReader = assetSource.readable;
        }
        return assetSource.copy(str, completeVersion, assetReader);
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
    public final AssetReader getReadable() {
        return this.readable;
    }

    public final AssetSource copy(String name, CompleteVersion version, AssetReader readable) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(readable, "readable");
        return new AssetSource(name, version, readable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetSource)) {
            return false;
        }
        AssetSource assetSource = (AssetSource) other;
        return Intrinsics.areEqual(this.name, assetSource.name) && Intrinsics.areEqual(this.version, assetSource.version) && Intrinsics.areEqual(this.readable, assetSource.readable);
    }

    public final String getName() {
        return this.name;
    }

    public final AssetReader getReadable() {
        return this.readable;
    }

    public final CompleteVersion getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.readable.hashCode() + ((this.version.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "AssetSource(name=" + this.name + ", version=" + this.version + ", readable=" + this.readable + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
