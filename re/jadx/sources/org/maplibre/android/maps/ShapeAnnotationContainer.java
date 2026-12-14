package org.maplibre.android.maps;

import androidx.collection.LongSparseArray;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes21.dex */
public final class ShapeAnnotationContainer {
    public final Object annotations;
    public final Object nativeMapView;

    public ShapeAnnotationContainer() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.nativeMapView = MutableStateFlow;
        this.annotations = FlowKt.drop(MutableStateFlow, 1);
    }

    public ShapeAnnotationContainer(NativeMap nativeMap, LongSparseArray longSparseArray) {
        this.nativeMapView = nativeMap;
        this.annotations = longSparseArray;
    }
}
