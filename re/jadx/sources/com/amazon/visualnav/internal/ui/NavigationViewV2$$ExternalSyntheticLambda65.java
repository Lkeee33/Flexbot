package com.amazon.visualnav.internal.ui;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.amazon.flex.scheduling.ui.refresh.SwipeRefreshWidget;
import com.amazon.maps.visual.SpriteResolver;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewV2$$ExternalSyntheticLambda65 implements SwipeRefreshLayout.OnRefreshListener, SpriteResolver {
    public final /* synthetic */ ViewGroup f$0;

    public /* synthetic */ NavigationViewV2$$ExternalSyntheticLambda65(ViewGroup viewGroup) {
        this.f$0 = viewGroup;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        SwipeRefreshWidget._init_$lambda$0((SwipeRefreshWidget) this.f$0);
    }

    @Override // com.amazon.maps.visual.SpriteResolver
    public Bitmap resolve(String str) {
        return NavigationViewV2.subscribeViews$lambda$0$8((NavigationViewV2) this.f$0, str);
    }
}
