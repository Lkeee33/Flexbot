package com.amazon.rabbit.returns.business.revy.persistence;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevyADOLConfirmationStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u0011J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLConfirmationStoreImpl;", "Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLConfirmationStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "gson", "Lcom/google/gson/Gson;", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "sessionId", "", "returnByEpochMillis", "", "locationName", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "load", "Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLConfirmationStore$ScheduledConfirmation;", "clear", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RevyADOLConfirmationStoreImpl implements RevyADOLConfirmationStore {
    private static final String KEY_CONFIRMATION = "confirmed_reservation";
    private static final String PREFS_NAME = "com.amazon.rabbit.returns.revy.adolConfirmation";
    private final Gson gson;
    private final SharedPreferences prefs;
    private static final RevyADOLConfirmationStoreImpl$Companion$RECORD_TYPE_TOKEN$1 RECORD_TYPE_TOKEN = new TypeToken<RevyADOLConfirmationStore.ScheduledConfirmation>() { // from class: com.amazon.rabbit.returns.business.revy.persistence.RevyADOLConfirmationStoreImpl$Companion$RECORD_TYPE_TOKEN$1
    };

    @Inject
    public RevyADOLConfirmationStoreImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        this.gson = new Gson();
    }

    @Override // com.amazon.rabbit.returns.business.revy.persistence.RevyADOLConfirmationStore
    public void clear() {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.remove(KEY_CONFIRMATION);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.returns.business.revy.persistence.RevyADOLConfirmationStore
    public RevyADOLConfirmationStore.ScheduledConfirmation load() {
        String string = this.prefs.getString(KEY_CONFIRMATION, null);
        if (string == null) {
            return null;
        }
        try {
            RevyADOLConfirmationStore.ScheduledConfirmation scheduledConfirmation = (RevyADOLConfirmationStore.ScheduledConfirmation) this.gson.fromJson(string, RECORD_TYPE_TOKEN.getType());
            if (scheduledConfirmation != null && scheduledConfirmation.getSessionId() != null && scheduledConfirmation.getLocationName() != null) {
                return scheduledConfirmation;
            }
            RLog.e("RevyADOLConfirmationStoreImpl", "[Revy] RevyADOLConfirmationStore: corrupt/incomplete record, treating as no confirmation", new IllegalStateException("null field after Gson deserialization"));
            return null;
        } catch (Exception e2) {
            RLog.e("RevyADOLConfirmationStoreImpl", "[Revy] RevyADOLConfirmationStore: corrupt JSON, treating as no confirmation", e2);
            return null;
        }
    }

    @Override // com.amazon.rabbit.returns.business.revy.persistence.RevyADOLConfirmationStore
    public void save(String sessionId, Long returnByEpochMillis, String locationName) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(locationName, "locationName");
        RevyADOLConfirmationStore.ScheduledConfirmation scheduledConfirmation = new RevyADOLConfirmationStore.ScheduledConfirmation(sessionId, returnByEpochMillis, locationName);
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(KEY_CONFIRMATION, this.gson.toJson(scheduledConfirmation));
        editorEdit.apply();
    }
}
