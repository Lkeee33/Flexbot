package com.amazon.visualnav.internal.ui;

import android.content.Context;
import android.view.View;
import com.amazon.geo.routing.R;
import com.amazon.geospatial.ui.MapViewWidget;
import com.amazon.maps.visual.OnMapButton;
import com.amazon.maps.visual.ThemeableOnMapButton;
import com.amazon.meridian.alert.MeridianAlert$$ExternalSyntheticLambda23;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOverviewButton.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0018J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001aJ\b\u0010 \u001a\u00020\u001cH\u0002J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0016J\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0016R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/amazon/visualnav/internal/ui/RouteOverviewButton;", "Lcom/amazon/geospatial/ui/MapViewWidget;", "Lcom/amazon/maps/visual/OnMapButton;", "Lcom/amazon/maps/visual/ThemeableOnMapButton;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "buttonId", "", "getButtonId", "()Ljava/lang/String;", "setButtonId", "(Ljava/lang/String;)V", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "routeOverviewButtonClickListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/amazon/visualnav/internal/ui/RouteOverviewButtonClickListener;", "mEnabled", "", "mRequestedVisibility", "", "enable", "", "enabled", "updateVisibility", "visibility", "onRouteOverviewButtonClicked", "setRouteOverviewButtonClickListener", "listener", "removeRouteOverviewButtonClickListener", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteOverviewButton extends MapViewWidget implements OnMapButton, ThemeableOnMapButton {
    private String buttonId;
    private boolean mEnabled;
    private int mRequestedVisibility;
    private CopyOnWriteArrayList<RouteOverviewButtonClickListener> routeOverviewButtonClickListeners;
    private View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteOverviewButton(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.buttonId = "RouteOverviewOnMapButton";
        this.view = this;
        this.routeOverviewButtonClickListeners = new CopyOnWriteArrayList<>();
        this.mEnabled = true;
        this.mRequestedVisibility = 8;
        setIcon(R.drawable.route_overview_button_icon);
        enableHighlight();
        setOnClickListener(new MeridianAlert$$ExternalSyntheticLambda23(this, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRouteOverviewButtonClicked() {
        setSelected(!isSelected());
        for (RouteOverviewButtonClickListener routeOverviewButtonClickListener : this.routeOverviewButtonClickListeners) {
            if (routeOverviewButtonClickListener != null) {
                routeOverviewButtonClickListener.onRouteOverviewButtonClicked();
            }
        }
    }

    public final void enable(boolean enabled) {
        if (enabled != this.mEnabled) {
            this.mEnabled = enabled;
            updateVisibility(enabled ? this.mRequestedVisibility : 8);
        }
    }

    @Override // com.amazon.maps.visual.OnMapButton
    public String getButtonId() {
        return this.buttonId;
    }

    @Override // com.amazon.maps.visual.OnMapButton
    public View getView() {
        return this.view;
    }

    public final void removeRouteOverviewButtonClickListener(RouteOverviewButtonClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.routeOverviewButtonClickListeners.remove(listener);
    }

    public void setButtonId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.buttonId = str;
    }

    public final void setRouteOverviewButtonClickListener(RouteOverviewButtonClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.routeOverviewButtonClickListeners.contains(listener)) {
            return;
        }
        this.routeOverviewButtonClickListeners.add(listener);
    }

    public void setView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    public final void updateVisibility(int visibility) {
        boolean z2 = this.mEnabled;
        if (z2) {
            this.mRequestedVisibility = visibility;
        }
        if (!z2) {
            visibility = 8;
        }
        setVisibility(visibility);
    }
}
