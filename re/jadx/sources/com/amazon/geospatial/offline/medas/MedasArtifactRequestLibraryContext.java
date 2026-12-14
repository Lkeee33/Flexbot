package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestLibraryContext;", "", "libraryName", "Lcom/amazon/geospatial/offline/medas/MedasArtifactLibraryName;", "libraryVersion", "", "<init>", "(Lcom/amazon/geospatial/offline/medas/MedasArtifactLibraryName;Ljava/lang/String;)V", "getLibraryName", "()Lcom/amazon/geospatial/offline/medas/MedasArtifactLibraryName;", "getLibraryVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasArtifactRequestLibraryContext {
    private final MedasArtifactLibraryName libraryName;
    private final String libraryVersion;

    public MedasArtifactRequestLibraryContext(MedasArtifactLibraryName libraryName, String libraryVersion) {
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        Intrinsics.checkNotNullParameter(libraryVersion, "libraryVersion");
        this.libraryName = libraryName;
        this.libraryVersion = libraryVersion;
    }

    public static /* synthetic */ MedasArtifactRequestLibraryContext copy$default(MedasArtifactRequestLibraryContext medasArtifactRequestLibraryContext, MedasArtifactLibraryName medasArtifactLibraryName, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            medasArtifactLibraryName = medasArtifactRequestLibraryContext.libraryName;
        }
        if ((i2 & 2) != 0) {
            str = medasArtifactRequestLibraryContext.libraryVersion;
        }
        return medasArtifactRequestLibraryContext.copy(medasArtifactLibraryName, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MedasArtifactLibraryName getLibraryName() {
        return this.libraryName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLibraryVersion() {
        return this.libraryVersion;
    }

    public final MedasArtifactRequestLibraryContext copy(MedasArtifactLibraryName libraryName, String libraryVersion) {
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        Intrinsics.checkNotNullParameter(libraryVersion, "libraryVersion");
        return new MedasArtifactRequestLibraryContext(libraryName, libraryVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasArtifactRequestLibraryContext)) {
            return false;
        }
        MedasArtifactRequestLibraryContext medasArtifactRequestLibraryContext = (MedasArtifactRequestLibraryContext) other;
        return this.libraryName == medasArtifactRequestLibraryContext.libraryName && Intrinsics.areEqual(this.libraryVersion, medasArtifactRequestLibraryContext.libraryVersion);
    }

    public final MedasArtifactLibraryName getLibraryName() {
        return this.libraryName;
    }

    public final String getLibraryVersion() {
        return this.libraryVersion;
    }

    public int hashCode() {
        return this.libraryVersion.hashCode() + (this.libraryName.hashCode() * 31);
    }

    public String toString() {
        return "MedasArtifactRequestLibraryContext(libraryName=" + this.libraryName + ", libraryVersion=" + this.libraryVersion + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
