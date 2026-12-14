package com.amazon.rabbit.android.data.swa;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupDataStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \n*\u0004\u0018\u00010\u000e0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/data/swa/ShipperPickupDataStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "preferencesName", "", "kotlin.jvm.PlatformType", "swaShipperPickupContainerDialogKey", "swaStationDeliveryContainerDialogKey", "sharedPreferences", "Landroid/content/SharedPreferences;", "getIsShipperPickupContainerDialogShown", "", "getIsStationDeliveryContainerDialogShown", "setIsShipperPickupContainerDialogShown", "", "setIsStationDeliveryContainerDialogShown", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ShipperPickupDataStore implements RabbitPreferences {
    public static final int $stable = 8;
    private final Context context;
    private final String preferencesName;
    private SharedPreferences sharedPreferences;
    private final String swaShipperPickupContainerDialogKey;
    private final String swaStationDeliveryContainerDialogKey;

    @Inject
    public ShipperPickupDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.preferencesName = "ShipperPickupDataStore";
        this.swaShipperPickupContainerDialogKey = "SWA_SHIPPER_PICKUP_CONTAINER_DIALOG_KEY";
        this.swaStationDeliveryContainerDialogKey = "SWA_STATION_DELIVERY_CONTAINER_DIALOG_KEY";
        this.sharedPreferences = context.getSharedPreferences("ShipperPickupDataStore", 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public final Context getContext() {
        return this.context;
    }

    public boolean getIsShipperPickupContainerDialogShown() {
        return this.sharedPreferences.getBoolean(this.swaShipperPickupContainerDialogKey, false);
    }

    public boolean getIsStationDeliveryContainerDialogShown() {
        return this.sharedPreferences.getBoolean(this.swaStationDeliveryContainerDialogKey, false);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.LOGIN;
    }

    public void setIsShipperPickupContainerDialogShown() {
        this.sharedPreferences.edit().putBoolean(this.swaShipperPickupContainerDialogKey, true).apply();
    }

    public void setIsStationDeliveryContainerDialogShown() {
        this.sharedPreferences.edit().putBoolean(this.swaStationDeliveryContainerDialogKey, true).apply();
    }
}
