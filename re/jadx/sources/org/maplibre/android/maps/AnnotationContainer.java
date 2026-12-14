package org.maplibre.android.maps;

import androidx.collection.LongSparseArray;
import org.maplibre.android.annotations.Annotation;

/* JADX INFO: loaded from: classes21.dex */
public final class AnnotationContainer {
    public final LongSparseArray<Annotation> annotations;
    public final NativeMap nativeMap;

    public AnnotationContainer(NativeMap nativeMap, LongSparseArray<Annotation> longSparseArray) {
        this.nativeMap = nativeMap;
        this.annotations = longSparseArray;
    }
}
