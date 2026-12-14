package com.amazon.rabbit.android.onroad.core.wayfinding;

import android.content.Context;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rds.alert.RDSAlertType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingToastData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/wayfinding/SimultaneousDeliveryToastData;", "Lcom/amazon/rabbit/android/onroad/core/wayfinding/WayfindingToastData;", "<init>", "()V", "type", "Lcom/amazon/rds/alert/RDSAlertType;", "getType", "()Lcom/amazon/rds/alert/RDSAlertType;", "autoDismiss", "", "getAutoDismiss", "()Z", "getTitle", "", "context", "Landroid/content/Context;", "getMessage", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimultaneousDeliveryToastData implements WayfindingToastData {
    public static final SimultaneousDeliveryToastData INSTANCE = new SimultaneousDeliveryToastData();
    private static final RDSAlertType type = RDSAlertType.Warning;
    private static final boolean autoDismiss = true;

    private SimultaneousDeliveryToastData() {
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public boolean getAutoDismiss() {
        return autoDismiss;
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public String getMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.stop_detail_select_simultaneous_delivery_toast_message);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public /* bridge */ Integer getThumbnail() {
        return super.getThumbnail();
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public String getTitle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.stop_detail_select_simultaneous_delivery_toast_title);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public RDSAlertType getType() {
        return type;
    }
}
