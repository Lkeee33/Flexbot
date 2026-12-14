package com.amazon.maps.visual.internal;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: IMapViewDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u000fH&J\u0012\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\u001a\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\u0012\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\b\u0010\u0018\u001a\u00020\u000fH&J\b\u0010\u0019\u001a\u00020\u000fH&J\b\u0010\u001a\u001a\u00020\u000fH&J\b\u0010\u001b\u001a\u00020\u000fH&J\b\u0010\u001c\u001a\u00020\u000fH&J\b\u0010\u001d\u001a\u00020\u000fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/internal/IMapViewDelegate;", "", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "viewContext", "Landroid/content/Context;", "getViewContext", "()Landroid/content/Context;", "map", "Lcom/amazon/maps/visual/internal/IMapDelegate;", "getMap", "()Lcom/amazon/maps/visual/internal/IMapDelegate;", "getMapAsync", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/maps/visual/internal/IOnMapReadyCallback;", "onLowMemory", "onSaveInstanceState", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "onCreate", "onStart", "onPause", "onResume", "onStop", "onDestroyView", "onDestroy", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMapViewDelegate {
    IMapDelegate getMap();

    void getMapAsync(IOnMapReadyCallback callback);

    View getView();

    Context getViewContext();

    void onCreate(Bundle savedInstanceState);

    void onDestroy();

    void onDestroyView();

    void onLowMemory();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle savedInstanceState);

    void onStart();

    void onStop();

    void onViewCreated(View view, Bundle savedInstanceState);
}
