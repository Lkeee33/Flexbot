package com.amazon.rabbit.returns.business.revy.persistence;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevyADOLNotificationStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLNotificationStoreImpl;", "Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLNotificationStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "gson", "Lcom/google/gson/Gson;", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "locationName", "", "load", "Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLNotificationStore$ScheduledNotification;", "clear", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RevyADOLNotificationStoreImpl implements RevyADOLNotificationStore {
    private static final String KEY_SCHEDULED_NOTIFICATION = "scheduled_notification";
    private static final String PREFS_NAME = "com.amazon.rabbit.returns.revy.adolNotification";
    private final Gson gson;
    private final SharedPreferences prefs;
    private static final RevyADOLNotificationStoreImpl$Companion$RECORD_TYPE_TOKEN$1 RECORD_TYPE_TOKEN = new TypeToken<RevyADOLNotificationStore.ScheduledNotification>() { // from class: com.amazon.rabbit.returns.business.revy.persistence.RevyADOLNotificationStoreImpl$Companion$RECORD_TYPE_TOKEN$1
    };

    @Inject
    public RevyADOLNotificationStoreImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        this.gson = new Gson();
    }

    @Override // com.amazon.rabbit.returns.business.revy.persistence.RevyADOLNotificationStore
    public void clear() {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.remove(KEY_SCHEDULED_NOTIFICATION);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.returns.business.revy.persistence.RevyADOLNotificationStore
    public RevyADOLNotificationStore.ScheduledNotification load() {
        String string = this.prefs.getString(KEY_SCHEDULED_NOTIFICATION, null);
        if (string == null) {
            return null;
        }
        try {
            RevyADOLNotificationStore.ScheduledNotification scheduledNotification = (RevyADOLNotificationStore.ScheduledNotification) this.gson.fromJson(string, RECORD_TYPE_TOKEN.getType());
            if (scheduledNotification != null && scheduledNotification.getReturnableItems() != null && scheduledNotification.getLocationName() != null) {
                return scheduledNotification;
            }
            RLog.e("RevyADOLNotificationStoreImpl", "[Revy] RevyADOLNotificationStore: corrupt/incomplete record, treating as no schedule", new IllegalStateException("null field after Gson deserialization"));
            return null;
        } catch (Exception e2) {
            RLog.e("RevyADOLNotificationStoreImpl", "[Revy] RevyADOLNotificationStore: corrupt JSON, treating as no schedule", e2);
            return null;
        }
    }

    @Override // com.amazon.rabbit.returns.business.revy.persistence.RevyADOLNotificationStore
    public void save(List<ReturnablesListItem> returnableItems, String locationName) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(locationName, "locationName");
        RevyADOLNotificationStore.ScheduledNotification scheduledNotification = new RevyADOLNotificationStore.ScheduledNotification(returnableItems, locationName);
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(KEY_SCHEDULED_NOTIFICATION, this.gson.toJson(scheduledNotification));
        editorEdit.apply();
    }
}
