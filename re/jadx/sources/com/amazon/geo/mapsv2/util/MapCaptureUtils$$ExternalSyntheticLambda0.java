package com.amazon.geo.mapsv2.util;

import android.graphics.Bitmap;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.amazon.maps.visual.events.OnSnapshotReadyCallback;
import com.amazon.rabbit.android.shared.view.SwipeRefreshWidget;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapCaptureUtils$$ExternalSyntheticLambda0 implements OnSnapshotReadyCallback, SwipeRefreshLayout.OnRefreshListener {
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MapCaptureUtils$$ExternalSyntheticLambda0(Object obj, Object obj2) {
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        SwipeRefreshWidget.setOnRefreshListener$lambda$0((SwipeRefreshWidget) this.f$0, (SwipeRefreshLayout.OnRefreshListener) this.f$1);
    }

    @Override // com.amazon.maps.visual.events.OnSnapshotReadyCallback
    public void onSnapshotReady(Bitmap bitmap) {
        MapCaptureUtils.createMapCapture$lambda$0((Ref$ObjectRef) this.f$0, (MapCaptureUtils) this.f$1, bitmap);
    }
}
