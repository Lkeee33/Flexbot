package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes12.dex */
public interface MapFieldSchema {
    MapFieldLite forMapData(Object obj);

    MapEntryLite.Metadata<?, ?> forMapMetadata(Object obj);

    MapFieldLite forMutableMapData(Object obj);

    int getSerializedSize(int i2, Object obj, Object obj2);

    boolean isImmutable(Object obj);

    MapFieldLite mergeFrom(Object obj, Object obj2);

    MapFieldLite newMapField();

    Object toImmutable(Object obj);
}
