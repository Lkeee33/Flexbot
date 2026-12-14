package com.amazon.rabbit.android.business.pickup;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickupPreRequisiteController.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/pickup/PickupPreRequisiteController;", "", "executePickupRequisites", "", "context", "Landroid/content/Context;", "sessionId", "", "defaultToPickup", "", "executeDSPLiteWaitScreen", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PickupPreRequisiteController {
    void defaultToPickup(Context context, String sessionId);

    void executeDSPLiteWaitScreen(Context context);

    boolean executePickupRequisites(Context context);

    boolean executePickupRequisites(Context context, String sessionId);
}
