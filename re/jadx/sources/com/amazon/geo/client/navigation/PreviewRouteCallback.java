package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class PreviewRouteCallback {
    public abstract void onPreviewDiscarded(String str);

    public abstract void onPreviewFailed(String str, NavigationFetchError navigationFetchError);

    public abstract void onPreviewPromoted(String str, Route route);

    public abstract void onPreviewReady(PreviewRouteResult previewRouteResult);
}
