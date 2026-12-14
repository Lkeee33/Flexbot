package com.amazon.rabbit.returns.business.revy.adolselection.map;

import android.view.ViewGroup;
import com.amazon.rabbit.returns.business.revy.adolselection.data.ADOLLocationUiModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ADOLMapController.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\u00042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010#¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/map/ADOLMapController;", "", "Landroid/view/ViewGroup;", "container", "", "attach", "(Landroid/view/ViewGroup;)V", "", "latitude", "longitude", "showDriverLocation", "(Ljava/lang/Double;Ljava/lang/Double;)V", "showStation", "(DD)V", "", "Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationUiModel;", "locations", "showLocations", "(Ljava/util/List;)V", "", "locationId", "focusLocation", "(Ljava/lang/String;)V", "", "insetPx", "setBottomInset", "(I)V", "Lkotlin/Function1;", "listener", "setOnLocationSelectedListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "setOnStationSelectedListener", "(Lkotlin/jvm/functions/Function0;)V", "onDestroy", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ADOLMapController {

    /* JADX INFO: compiled from: ADOLMapController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void showDriverLocation$default(ADOLMapController aDOLMapController, Double d2, Double d3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDriverLocation");
        }
        if ((i2 & 1) != 0) {
            d2 = null;
        }
        if ((i2 & 2) != 0) {
            d3 = null;
        }
        aDOLMapController.showDriverLocation(d2, d3);
    }

    void attach(ViewGroup container);

    void focusLocation(String locationId);

    void onDestroy();

    void setBottomInset(int insetPx);

    void setOnLocationSelectedListener(Function1<? super String, Unit> listener);

    void setOnStationSelectedListener(Function0<Unit> listener);

    void showDriverLocation(Double latitude, Double longitude);

    void showLocations(List<ADOLLocationUiModel> locations);

    void showStation(double latitude, double longitude);
}
