package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopEnhancedVisibility.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013J<\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/StopEnhancedVisibilityConfig;", "", "shouldHideTimeWindow", "", "deliveryTimeMessaging", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryTimeMessaging;", "deliveryTimeMessagingUrgency", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryTimeMessagingUrgency;", EnrichmentsDaoConstants.COL_DUESOONOFFSET, "", "<init>", "(ZLcom/amazon/rabbit/lasthundredyards/models/DeliveryTimeMessaging;Lcom/amazon/rabbit/lasthundredyards/models/DeliveryTimeMessagingUrgency;Ljava/lang/Integer;)V", "getShouldHideTimeWindow", "()Z", "getDeliveryTimeMessaging", "()Lcom/amazon/rabbit/lasthundredyards/models/DeliveryTimeMessaging;", "getDeliveryTimeMessagingUrgency", "()Lcom/amazon/rabbit/lasthundredyards/models/DeliveryTimeMessagingUrgency;", "getDueSoonOffsetInSec", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(ZLcom/amazon/rabbit/lasthundredyards/models/DeliveryTimeMessaging;Lcom/amazon/rabbit/lasthundredyards/models/DeliveryTimeMessagingUrgency;Ljava/lang/Integer;)Lcom/amazon/rabbit/lasthundredyards/models/StopEnhancedVisibilityConfig;", "equals", "other", "hashCode", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopEnhancedVisibilityConfig {
    private final DeliveryTimeMessaging deliveryTimeMessaging;
    private final DeliveryTimeMessagingUrgency deliveryTimeMessagingUrgency;
    private final Integer dueSoonOffsetInSec;
    private final boolean shouldHideTimeWindow;

    public StopEnhancedVisibilityConfig() {
        this(false, null, null, null, 15, null);
    }

    public StopEnhancedVisibilityConfig(boolean z2, DeliveryTimeMessaging deliveryTimeMessaging, DeliveryTimeMessagingUrgency deliveryTimeMessagingUrgency, Integer num) {
        this.shouldHideTimeWindow = z2;
        this.deliveryTimeMessaging = deliveryTimeMessaging;
        this.deliveryTimeMessagingUrgency = deliveryTimeMessagingUrgency;
        this.dueSoonOffsetInSec = num;
    }

    public /* synthetic */ StopEnhancedVisibilityConfig(boolean z2, DeliveryTimeMessaging deliveryTimeMessaging, DeliveryTimeMessagingUrgency deliveryTimeMessagingUrgency, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? null : deliveryTimeMessaging, (i2 & 4) != 0 ? null : deliveryTimeMessagingUrgency, (i2 & 8) != 0 ? null : num);
    }

    public static /* synthetic */ StopEnhancedVisibilityConfig copy$default(StopEnhancedVisibilityConfig stopEnhancedVisibilityConfig, boolean z2, DeliveryTimeMessaging deliveryTimeMessaging, DeliveryTimeMessagingUrgency deliveryTimeMessagingUrgency, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = stopEnhancedVisibilityConfig.shouldHideTimeWindow;
        }
        if ((i2 & 2) != 0) {
            deliveryTimeMessaging = stopEnhancedVisibilityConfig.deliveryTimeMessaging;
        }
        if ((i2 & 4) != 0) {
            deliveryTimeMessagingUrgency = stopEnhancedVisibilityConfig.deliveryTimeMessagingUrgency;
        }
        if ((i2 & 8) != 0) {
            num = stopEnhancedVisibilityConfig.dueSoonOffsetInSec;
        }
        return stopEnhancedVisibilityConfig.copy(z2, deliveryTimeMessaging, deliveryTimeMessagingUrgency, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldHideTimeWindow() {
        return this.shouldHideTimeWindow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeliveryTimeMessaging getDeliveryTimeMessaging() {
        return this.deliveryTimeMessaging;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeliveryTimeMessagingUrgency getDeliveryTimeMessagingUrgency() {
        return this.deliveryTimeMessagingUrgency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDueSoonOffsetInSec() {
        return this.dueSoonOffsetInSec;
    }

    public final StopEnhancedVisibilityConfig copy(boolean shouldHideTimeWindow, DeliveryTimeMessaging deliveryTimeMessaging, DeliveryTimeMessagingUrgency deliveryTimeMessagingUrgency, Integer dueSoonOffsetInSec) {
        return new StopEnhancedVisibilityConfig(shouldHideTimeWindow, deliveryTimeMessaging, deliveryTimeMessagingUrgency, dueSoonOffsetInSec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopEnhancedVisibilityConfig)) {
            return false;
        }
        StopEnhancedVisibilityConfig stopEnhancedVisibilityConfig = (StopEnhancedVisibilityConfig) other;
        return this.shouldHideTimeWindow == stopEnhancedVisibilityConfig.shouldHideTimeWindow && this.deliveryTimeMessaging == stopEnhancedVisibilityConfig.deliveryTimeMessaging && this.deliveryTimeMessagingUrgency == stopEnhancedVisibilityConfig.deliveryTimeMessagingUrgency && Intrinsics.areEqual(this.dueSoonOffsetInSec, stopEnhancedVisibilityConfig.dueSoonOffsetInSec);
    }

    public final DeliveryTimeMessaging getDeliveryTimeMessaging() {
        return this.deliveryTimeMessaging;
    }

    public final DeliveryTimeMessagingUrgency getDeliveryTimeMessagingUrgency() {
        return this.deliveryTimeMessagingUrgency;
    }

    public final Integer getDueSoonOffsetInSec() {
        return this.dueSoonOffsetInSec;
    }

    public final boolean getShouldHideTimeWindow() {
        return this.shouldHideTimeWindow;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.shouldHideTimeWindow) * 31;
        DeliveryTimeMessaging deliveryTimeMessaging = this.deliveryTimeMessaging;
        int iHashCode2 = (iHashCode + (deliveryTimeMessaging == null ? 0 : deliveryTimeMessaging.hashCode())) * 31;
        DeliveryTimeMessagingUrgency deliveryTimeMessagingUrgency = this.deliveryTimeMessagingUrgency;
        int iHashCode3 = (iHashCode2 + (deliveryTimeMessagingUrgency == null ? 0 : deliveryTimeMessagingUrgency.hashCode())) * 31;
        Integer num = this.dueSoonOffsetInSec;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "StopEnhancedVisibilityConfig(shouldHideTimeWindow=" + this.shouldHideTimeWindow + ", deliveryTimeMessaging=" + this.deliveryTimeMessaging + ", deliveryTimeMessagingUrgency=" + this.deliveryTimeMessagingUrgency + ", dueSoonOffsetInSec=" + this.dueSoonOffsetInSec + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
