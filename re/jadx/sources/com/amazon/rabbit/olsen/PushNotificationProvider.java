package com.amazon.rabbit.olsen;

import com.amazon.rabbit.android.data.instructions.OffroadDocumentType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: PushNotificationProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/olsen/PushNotificationProvider;", "", OffroadDocumentType.NOTIFICATIONS, "Lkotlinx/coroutines/flow/Flow;", "", "getNotifications", "()Lkotlinx/coroutines/flow/Flow;", "client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PushNotificationProvider {
    Flow<Unit> getNotifications();
}
