package com.amazon.rabbit.returns.business.revy.adolselection.map;

import android.view.ViewGroup;
import com.amazon.rabbit.returns.business.revy.adolselection.data.ADOLLocationUiModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ADOLMapController.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u00062\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0003¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/map/NoOpADOLMapController;", "Lcom/amazon/rabbit/returns/business/revy/adolselection/map/ADOLMapController;", "<init>", "()V", "Landroid/view/ViewGroup;", "container", "", "attach", "(Landroid/view/ViewGroup;)V", "", "latitude", "longitude", "showDriverLocation", "(Ljava/lang/Double;Ljava/lang/Double;)V", "showStation", "(DD)V", "", "Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationUiModel;", "locations", "showLocations", "(Ljava/util/List;)V", "", "locationId", "focusLocation", "(Ljava/lang/String;)V", "", "insetPx", "setBottomInset", "(I)V", "Lkotlin/Function1;", "listener", "setOnLocationSelectedListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "setOnStationSelectedListener", "(Lkotlin/jvm/functions/Function0;)V", "onDestroy", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoOpADOLMapController implements ADOLMapController {
    public static final NoOpADOLMapController INSTANCE = new NoOpADOLMapController();

    private NoOpADOLMapController() {
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void attach(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void focusLocation(String locationId) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void onDestroy() {
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void setBottomInset(int insetPx) {
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void setOnLocationSelectedListener(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void setOnStationSelectedListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void showDriverLocation(Double latitude, Double longitude) {
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void showLocations(List<ADOLLocationUiModel> locations) {
        Intrinsics.checkNotNullParameter(locations, "locations");
    }

    @Override // com.amazon.rabbit.returns.business.revy.adolselection.map.ADOLMapController
    public void showStation(double latitude, double longitude) {
    }
}
