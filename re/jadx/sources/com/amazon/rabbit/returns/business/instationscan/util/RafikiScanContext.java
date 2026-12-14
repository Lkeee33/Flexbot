package com.amazon.rabbit.returns.business.instationscan.util;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.returns.business.returnsreminderservice.RTSGetRemindersResponse;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RafikiScanContext.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/util/RafikiScanContext;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "reminders", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$Reminders;", "getReturnableReminderItems", "setReturnableReminderItems", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@VisibleForTesting
public class RafikiScanContext {
    private RTSGetRemindersResponse.Reminders reminders;

    @Inject
    public RafikiScanContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public RTSGetRemindersResponse.Reminders getReturnableReminderItems() {
        RTSGetRemindersResponse.Reminders reminders = this.reminders;
        if (reminders != null) {
            return reminders;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reminders");
        return null;
    }

    public void setReturnableReminderItems(RTSGetRemindersResponse.Reminders reminders) {
        Intrinsics.checkNotNullParameter(reminders, "reminders");
        this.reminders = reminders;
    }
}
