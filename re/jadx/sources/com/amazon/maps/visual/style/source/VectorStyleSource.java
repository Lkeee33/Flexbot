package com.amazon.maps.visual.style.source;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorStyleSource.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/maps/visual/style/source/VectorStyleSource;", "Lcom/amazon/maps/visual/style/source/StyleSource;", "sourceId", "", "uri", "Ljava/net/URI;", "<init>", "(Ljava/lang/String;Ljava/net/URI;)V", "getSourceId", "()Ljava/lang/String;", "getUri", "()Ljava/net/URI;", "type", "Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "getType", "()Lcom/amazon/maps/visual/style/source/StyleSource$Type;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VectorStyleSource implements StyleSource {
    private final String sourceId;
    private final StyleSource.Type type;
    private final URI uri;

    public VectorStyleSource(String sourceId, URI uri) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        this.sourceId = sourceId;
        this.uri = uri;
        this.type = StyleSource.Type.VECTOR;
    }

    public /* synthetic */ VectorStyleSource(String str, URI uri, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : uri);
    }

    public static /* synthetic */ VectorStyleSource copy$default(VectorStyleSource vectorStyleSource, String str, URI uri, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = vectorStyleSource.sourceId;
        }
        if ((i2 & 2) != 0) {
            uri = vectorStyleSource.uri;
        }
        return vectorStyleSource.copy(str, uri);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final URI getUri() {
        return this.uri;
    }

    public final VectorStyleSource copy(String sourceId, URI uri) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        return new VectorStyleSource(sourceId, uri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VectorStyleSource)) {
            return false;
        }
        VectorStyleSource vectorStyleSource = (VectorStyleSource) other;
        return Intrinsics.areEqual(this.sourceId, vectorStyleSource.sourceId) && Intrinsics.areEqual(this.uri, vectorStyleSource.uri);
    }

    @Override // com.amazon.maps.visual.style.source.StyleSource
    public String getSourceId() {
        return this.sourceId;
    }

    @Override // com.amazon.maps.visual.style.source.StyleSource
    public StyleSource.Type getType() {
        return this.type;
    }

    public final URI getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = this.sourceId.hashCode() * 31;
        URI uri = this.uri;
        return iHashCode + (uri == null ? 0 : uri.hashCode());
    }

    public String toString() {
        return "VectorStyleSource(sourceId=" + this.sourceId + ", uri=" + this.uri + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
