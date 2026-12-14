package com.amazon.rabbit.android.presentation.safety;

import com.amazon.rabbit.instruction.client.kotlin.SafetyNotification;
import com.amazon.rabbit.instruction.client.kotlin.SafetyNotificationContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyCheckLifecycleManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0003¨\u0006\u0005"}, d2 = {"isValid", "", "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotification;", "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotificationContent;", "consolidate", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SafetyCheckLifecycleManagerKt {
    public static final SafetyNotificationContent consolidate(SafetyNotificationContent safetyNotificationContent) {
        SafetyNotificationContent safetyNotificationContentBuild;
        Intrinsics.checkNotNullParameter(safetyNotificationContent, "<this>");
        List<SafetyNotification> messages = safetyNotificationContent.getMessages();
        if (messages != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : messages) {
                if (isValid((SafetyNotification) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null && (safetyNotificationContentBuild = new SafetyNotificationContent.Builder().messages(arrayList).startOfDayMins(safetyNotificationContent.getStartOfDayMins()).messagesPerDay(safetyNotificationContent.getMessagesPerDay()).build()) != null) {
                return safetyNotificationContentBuild;
            }
        }
        return new SafetyNotificationContent.Builder().messages(null).startOfDayMins(safetyNotificationContent.getStartOfDayMins()).messagesPerDay(safetyNotificationContent.getMessagesPerDay()).build();
    }

    public static final boolean isValid(SafetyNotification safetyNotification) {
        Intrinsics.checkNotNullParameter(safetyNotification, "<this>");
        return (safetyNotification.getTitleText() == null || safetyNotification.getMessageText() == null || safetyNotification.getButtonText() == null) ? false : true;
    }

    public static final boolean isValid(SafetyNotificationContent safetyNotificationContent) {
        boolean z2;
        Intrinsics.checkNotNullParameter(safetyNotificationContent, "<this>");
        List<SafetyNotification> messages = safetyNotificationContent.getMessages();
        if (messages != null && messages.size() > 0) {
            Iterator<T> it = messages.iterator();
            loop0: while (true) {
                z2 = true;
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    SafetyNotification safetyNotification = (SafetyNotification) it.next();
                    if (!z2 || !isValid(safetyNotification)) {
                        z2 = false;
                    }
                }
            }
            if (z2 && safetyNotificationContent.getStartOfDayMins() != null && safetyNotificationContent.getMessagesPerDay() != null) {
                return true;
            }
        }
        return false;
    }
}
