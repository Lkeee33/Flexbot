package com.amazon.geospatial.offline.visualtile;

import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ResourceMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/ResourceType;", "", "kind", "", "<init>", "(Ljava/lang/String;II)V", "getKind", "()I", "STYLE", "TILE_SOURCE", "SPRITE_IMAGE", "SPRITE_JSON", "GLYPH", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ResourceType {
    STYLE(1),
    TILE_SOURCE(2),
    SPRITE_IMAGE(5),
    SPRITE_JSON(6),
    GLYPH(4);

    private final int kind;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ResourceMetadata.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/ResourceType$Companion;", "", "<init>", "()V", "fromInt", "Lcom/amazon/geospatial/offline/visualtile/ResourceType;", "value", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ResourceType fromInt(int value) {
            ResourceType next;
            Iterator<ResourceType> it = ResourceType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.getKind() == value) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    ResourceType(int i2) {
        this.kind = i2;
    }

    public static EnumEntries<ResourceType> getEntries() {
        return $ENTRIES;
    }

    public final int getKind() {
        return this.kind;
    }
}
