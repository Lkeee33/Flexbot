package com.amazon.rabbit.android.data;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.routeassignment.business.RouteData;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentDataStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \n*\u0004\u0018\u00010\u000e0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/data/RouteAssignmentDataStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "logTag", "", "kotlin.jvm.PlatformType", "routeId", "routeLength", "sharedPreferences", "Landroid/content/SharedPreferences;", "storeRouteMetadataForCurrentSession", "", "routeData", "Lcom/amazon/rabbit/routeassignment/business/RouteData;", "getRouteMetadataForCurrentSession", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RouteAssignmentDataStore implements RabbitPreferences {
    public static final int $stable = 8;
    private final Context context;
    private final String logTag;
    private final String routeId;
    private final String routeLength;
    private SharedPreferences sharedPreferences;

    @Inject
    public RouteAssignmentDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.logTag = "RouteAssignmentDataStore";
        this.routeId = "ROUTE_ID";
        this.routeLength = "ROUTE_LENGTH";
        this.sharedPreferences = context.getSharedPreferences("RouteAssignmentDataStore", 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public final Context getContext() {
        return this.context;
    }

    public RouteData getRouteMetadataForCurrentSession() {
        String string = this.sharedPreferences.getString(this.routeId, null);
        long j2 = this.sharedPreferences.getLong(this.routeLength, -1L);
        if (string == null || j2 == -1) {
            return null;
        }
        return new RouteData(string, j2);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public void storeRouteMetadataForCurrentSession(RouteData routeData) {
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        this.sharedPreferences.edit().putString(this.routeId, routeData.getRouteId()).apply();
        this.sharedPreferences.edit().putLong(this.routeLength, routeData.getRouteLength()).apply();
    }
}
