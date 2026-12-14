package com.amazon.rabbit.android.onroad.core.wayfinding;

import android.content.Context;
import com.amazon.rds.alert.RDSAlertType;
import kotlin.Metadata;

/* JADX INFO: compiled from: WayfindingToastData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0011R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/wayfinding/WayfindingToastData;", "", "type", "Lcom/amazon/rds/alert/RDSAlertType;", "getType", "()Lcom/amazon/rds/alert/RDSAlertType;", "autoDismiss", "", "getAutoDismiss", "()Z", "getTitle", "", "context", "Landroid/content/Context;", "getMessage", "getThumbnail", "", "()Ljava/lang/Integer;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WayfindingToastData {

    /* JADX INFO: compiled from: WayfindingToastData.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Integer getThumbnail(WayfindingToastData wayfindingToastData) {
            return WayfindingToastData.super.getThumbnail();
        }
    }

    boolean getAutoDismiss();

    String getMessage(Context context);

    default Integer getThumbnail() {
        return null;
    }

    String getTitle(Context context);

    RDSAlertType getType();
}
