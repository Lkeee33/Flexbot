package com.amazon.geostudio.sdk.gateway;

import a.B$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaUploading.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/MediaUploadContext;", "", "mimeType", "", "tags", "", "clientContext", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "getMimeType", "()Ljava/lang/String;", "getTags", "()Ljava/util/List;", "getClientContext", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MediaUploadContext {
    private final Map<String, String> clientContext;
    private final String mimeType;
    private final List<String> tags;

    public MediaUploadContext(String mimeType, List<String> tags, Map<String, String> clientContext) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        this.mimeType = mimeType;
        this.tags = tags;
        this.clientContext = clientContext;
    }

    public /* synthetic */ MediaUploadContext(String str, List list, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaUploadContext copy$default(MediaUploadContext mediaUploadContext, String str, List list, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaUploadContext.mimeType;
        }
        if ((i2 & 2) != 0) {
            list = mediaUploadContext.tags;
        }
        if ((i2 & 4) != 0) {
            map = mediaUploadContext.clientContext;
        }
        return mediaUploadContext.copy(str, list, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final List<String> component2() {
        return this.tags;
    }

    public final Map<String, String> component3() {
        return this.clientContext;
    }

    public final MediaUploadContext copy(String mimeType, List<String> tags, Map<String, String> clientContext) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        return new MediaUploadContext(mimeType, tags, clientContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaUploadContext)) {
            return false;
        }
        MediaUploadContext mediaUploadContext = (MediaUploadContext) other;
        return Intrinsics.areEqual(this.mimeType, mediaUploadContext.mimeType) && Intrinsics.areEqual(this.tags, mediaUploadContext.tags) && Intrinsics.areEqual(this.clientContext, mediaUploadContext.clientContext);
    }

    public final Map<String, String> getClientContext() {
        return this.clientContext;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public int hashCode() {
        return this.clientContext.hashCode() + B$$ExternalSyntheticOutline0.m(this.mimeType.hashCode() * 31, 31, this.tags);
    }

    public String toString() {
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.clientContext, V$$ExternalSyntheticOutline0.m("MediaUploadContext(mimeType=", this.mimeType, ", tags=", ", clientContext=", this.tags));
    }
}
