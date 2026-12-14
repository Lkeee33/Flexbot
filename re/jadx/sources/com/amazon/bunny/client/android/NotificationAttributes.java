package com.amazon.bunny.client.android;

import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: NotificationAttributes.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0012\u0010\u0010\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/bunny/client/android/NotificationAttributes;", "", "initialize", "", "getInitialize", "()Lkotlin/Unit;", "disconnectButtonText", "", "getDisconnectButtonText", "()Ljava/lang/String;", "notificationDisconnectIcon", "", "getNotificationDisconnectIcon", "()I", "notificationIconRes", "getNotificationIconRes", "title", "getTitle", "message", "Lkotlinx/coroutines/flow/Flow;", "getMessage", "()Lkotlinx/coroutines/flow/Flow;", "BunnyClientLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NotificationAttributes {
    String getDisconnectButtonText();

    Unit getInitialize();

    Flow<String> getMessage();

    int getNotificationDisconnectIcon();

    int getNotificationIconRes();

    String getTitle();
}
