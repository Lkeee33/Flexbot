package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestContext;", "", "requireCompression", "", "libraryContext", "", "Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestLibraryContext;", "<init>", "(ZLjava/util/List;)V", "getRequireCompression", "()Z", "getLibraryContext", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasArtifactRequestContext {
    private final List<MedasArtifactRequestLibraryContext> libraryContext;
    private final boolean requireCompression;

    public MedasArtifactRequestContext(boolean z2, List<MedasArtifactRequestLibraryContext> libraryContext) {
        Intrinsics.checkNotNullParameter(libraryContext, "libraryContext");
        this.requireCompression = z2;
        this.libraryContext = libraryContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MedasArtifactRequestContext copy$default(MedasArtifactRequestContext medasArtifactRequestContext, boolean z2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = medasArtifactRequestContext.requireCompression;
        }
        if ((i2 & 2) != 0) {
            list = medasArtifactRequestContext.libraryContext;
        }
        return medasArtifactRequestContext.copy(z2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRequireCompression() {
        return this.requireCompression;
    }

    public final List<MedasArtifactRequestLibraryContext> component2() {
        return this.libraryContext;
    }

    public final MedasArtifactRequestContext copy(boolean requireCompression, List<MedasArtifactRequestLibraryContext> libraryContext) {
        Intrinsics.checkNotNullParameter(libraryContext, "libraryContext");
        return new MedasArtifactRequestContext(requireCompression, libraryContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasArtifactRequestContext)) {
            return false;
        }
        MedasArtifactRequestContext medasArtifactRequestContext = (MedasArtifactRequestContext) other;
        return this.requireCompression == medasArtifactRequestContext.requireCompression && Intrinsics.areEqual(this.libraryContext, medasArtifactRequestContext.libraryContext);
    }

    public final List<MedasArtifactRequestLibraryContext> getLibraryContext() {
        return this.libraryContext;
    }

    public final boolean getRequireCompression() {
        return this.requireCompression;
    }

    public int hashCode() {
        return this.libraryContext.hashCode() + (Boolean.hashCode(this.requireCompression) * 31);
    }

    public String toString() {
        return "MedasArtifactRequestContext(requireCompression=" + this.requireCompression + ", libraryContext=" + this.libraryContext + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
