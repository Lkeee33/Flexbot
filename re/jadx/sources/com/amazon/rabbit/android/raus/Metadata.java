package com.amazon.rabbit.android.raus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetadataStorage.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/raus/Metadata;", "", "name", "", "completeVersion", "Lcom/amazon/rabbit/android/raus/CompleteVersion;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/raus/CompleteVersion;)V", "getName", "()Ljava/lang/String;", "getCompleteVersion", "()Lcom/amazon/rabbit/android/raus/CompleteVersion;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Metadata {
    private final CompleteVersion completeVersion;
    private final String name;

    public Metadata(String name, CompleteVersion completeVersion) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(completeVersion, "completeVersion");
        this.name = name;
        this.completeVersion = completeVersion;
    }

    public static /* synthetic */ Metadata copy$default(Metadata metadata, String str, CompleteVersion completeVersion, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metadata.name;
        }
        if ((i2 & 2) != 0) {
            completeVersion = metadata.completeVersion;
        }
        return metadata.copy(str, completeVersion);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CompleteVersion getCompleteVersion() {
        return this.completeVersion;
    }

    public final Metadata copy(String name, CompleteVersion completeVersion) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(completeVersion, "completeVersion");
        return new Metadata(name, completeVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Metadata)) {
            return false;
        }
        Metadata metadata = (Metadata) other;
        return Intrinsics.areEqual(this.name, metadata.name) && Intrinsics.areEqual(this.completeVersion, metadata.completeVersion);
    }

    public final CompleteVersion getCompleteVersion() {
        return this.completeVersion;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.completeVersion.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "Metadata(name=" + this.name + ", completeVersion=" + this.completeVersion + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
