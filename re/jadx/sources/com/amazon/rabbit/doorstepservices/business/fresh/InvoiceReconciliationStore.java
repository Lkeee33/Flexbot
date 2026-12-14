package com.amazon.rabbit.doorstepservices.business.fresh;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceReconciliationStore.kt */
/* JADX INFO: loaded from: classes15.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0017\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/fresh/InvoiceReconciliationStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "setViewRenderedForShowInvoiceScreen", "stopId", "", "isViewRenderedForShowInvoiceScreen", "", "setReasonCodePositionForItem", GlanceViewTracker.JSON_KEY_ITEM_ID, "reasonCodePosition", "", "getReasonCodePositionForItem", "clearReasonCodePositionForItem", "setNumberOfItemsReconciledForBag", "bagId", "numberOfItemsReconciled", "getNumberOfItemsReconciledForBag", "setInvoiceReconciliationFinished", "isInvoiceReconciliationFinished", "Companion", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class InvoiceReconciliationStore implements RabbitPreferences {
    public static final String INVOICE_RECONCILIATION_FINISHED_KEY = "INVOICE_RECONCILIATION_FINISHED_";
    public static final String SHARED_PREF_FILE = "invoice_reconciliation_shared_pref_file";
    public static final String VIEW_RENDERED_KEY = "VIEW_RENDERED_";
    private final SharedPreferences sharedPreferences;

    @Inject
    public InvoiceReconciliationStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREF_FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public void clearReasonCodePositionForItem(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.sharedPreferences.edit().remove(itemId).apply();
    }

    public int getNumberOfItemsReconciledForBag(String bagId) {
        Intrinsics.checkNotNullParameter(bagId, "bagId");
        return this.sharedPreferences.getInt(bagId, 0);
    }

    public int getReasonCodePositionForItem(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return this.sharedPreferences.getInt(itemId, -1);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public boolean isInvoiceReconciliationFinished(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return this.sharedPreferences.getBoolean(INVOICE_RECONCILIATION_FINISHED_KEY + stopId, false);
    }

    public boolean isViewRenderedForShowInvoiceScreen(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return this.sharedPreferences.getBoolean(VIEW_RENDERED_KEY + stopId, false);
    }

    public void setInvoiceReconciliationFinished(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.sharedPreferences.edit().putBoolean(INVOICE_RECONCILIATION_FINISHED_KEY + stopId, true).apply();
    }

    public void setNumberOfItemsReconciledForBag(String bagId, int numberOfItemsReconciled) {
        Intrinsics.checkNotNullParameter(bagId, "bagId");
        this.sharedPreferences.edit().putInt(bagId, numberOfItemsReconciled).apply();
    }

    public void setReasonCodePositionForItem(String itemId, int reasonCodePosition) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.sharedPreferences.edit().putInt(itemId, reasonCodePosition).apply();
    }

    public void setViewRenderedForShowInvoiceScreen(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.sharedPreferences.edit().putBoolean(VIEW_RENDERED_KEY + stopId, true).apply();
    }
}
