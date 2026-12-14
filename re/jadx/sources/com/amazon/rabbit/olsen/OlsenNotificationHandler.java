package com.amazon.rabbit.olsen;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: OlsenNotificationHandler.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/olsen/OlsenNotificationHandler;", "", "onNotification", "", "parts", "", "Lcom/amazon/rabbit/olsen/Part;", "conversation", "Lkotlin/Function0;", "Lcom/amazon/rabbit/olsen/OlsenConversation;", "client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OlsenNotificationHandler {
    void onNotification(List<? extends Part> parts, Function0<? extends OlsenConversation> conversation);
}
