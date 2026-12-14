package com.amazon.rabbit.returns.business.returnsreminderservice;

import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsReminderServiceNotification.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnableItemExternal;", "", "itemType", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnableItemExternalType;", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "<init>", "(Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnableItemExternalType;Ljava/lang/String;)V", "getItemType", "()Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnableItemExternalType;", "getItemId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnableItemExternal {
    private final String itemId;
    private final ReturnableItemExternalType itemType;

    public ReturnableItemExternal(ReturnableItemExternalType itemType, String str) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.itemType = itemType;
        this.itemId = str;
    }

    public static /* synthetic */ ReturnableItemExternal copy$default(ReturnableItemExternal returnableItemExternal, ReturnableItemExternalType returnableItemExternalType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            returnableItemExternalType = returnableItemExternal.itemType;
        }
        if ((i2 & 2) != 0) {
            str = returnableItemExternal.itemId;
        }
        return returnableItemExternal.copy(returnableItemExternalType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReturnableItemExternalType getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    public final ReturnableItemExternal copy(ReturnableItemExternalType itemType, String itemId) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        return new ReturnableItemExternal(itemType, itemId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnableItemExternal)) {
            return false;
        }
        ReturnableItemExternal returnableItemExternal = (ReturnableItemExternal) other;
        return this.itemType == returnableItemExternal.itemType && Intrinsics.areEqual(this.itemId, returnableItemExternal.itemId);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final ReturnableItemExternalType getItemType() {
        return this.itemType;
    }

    public int hashCode() {
        int iHashCode = this.itemType.hashCode() * 31;
        String str = this.itemId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ReturnableItemExternal(itemType=" + this.itemType + ", itemId=" + this.itemId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
