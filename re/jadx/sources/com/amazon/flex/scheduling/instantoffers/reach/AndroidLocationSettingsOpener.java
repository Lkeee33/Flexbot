package com.amazon.flex.scheduling.instantoffers.reach;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationSettingsOpener.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/AndroidLocationSettingsOpener;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationSettingsOpener;", "<init>", "()V", "openAppSettings", "", "context", "Landroid/content/Context;", "openLocationSettings", "start", "intent", "Landroid/content/Intent;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidLocationSettingsOpener implements LocationSettingsOpener {
    public static final int $stable = 0;

    private final void start(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e2) {
            RLog.e("AndroidLocationSettingsOpener", "No activity for " + intent.getAction(), e2);
        }
    }

    @Override // com.amazon.flex.scheduling.instantoffers.reach.LocationSettingsOpener
    public /* bridge */ void open(LocationHealthFixAction locationHealthFixAction, Context context) {
        super.open(locationHealthFixAction, context);
    }

    @Override // com.amazon.flex.scheduling.instantoffers.reach.LocationSettingsOpener
    public void openAppSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        start(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)));
    }

    @Override // com.amazon.flex.scheduling.instantoffers.reach.LocationSettingsOpener
    public void openLocationSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        start(context, new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }
}
