package com.amazon.flex.rabbit.sentinel.takeSelfie.decider.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.dao.SentinelDataStore;
import com.amazon.rabbit.android.data.stops.StopsDao;
import com.amazon.rabbit.android.data.transporter.TransporterAttributeStore;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelTakeSelfieDeciderData.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/data/SentinelTakeSelfieDeciderData;", "", "rabbitWorkflowName", "Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/data/RabbitWorkflowName;", "transporterDataStore", "Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "sentinelDataStore", "Lcom/amazon/flex/rabbit/sentinel/dao/SentinelDataStore;", "stopsDataStore", "Lcom/amazon/rabbit/android/data/stops/StopsDao;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/data/RabbitWorkflowName;Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;Lcom/amazon/flex/rabbit/sentinel/dao/SentinelDataStore;Lcom/amazon/rabbit/android/data/stops/StopsDao;)V", "getRabbitWorkflowName", "()Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/data/RabbitWorkflowName;", "getTransporterDataStore", "()Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "getSentinelDataStore", "()Lcom/amazon/flex/rabbit/sentinel/dao/SentinelDataStore;", "getStopsDataStore", "()Lcom/amazon/rabbit/android/data/stops/StopsDao;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SentinelTakeSelfieDeciderData {
    public static final int $stable = 8;
    private final RabbitWorkflowName rabbitWorkflowName;
    private final SentinelDataStore sentinelDataStore;
    private final StopsDao stopsDataStore;
    private final TransporterAttributeStore transporterDataStore;

    public SentinelTakeSelfieDeciderData(RabbitWorkflowName rabbitWorkflowName, TransporterAttributeStore transporterDataStore, SentinelDataStore sentinelDataStore, StopsDao stopsDataStore) {
        Intrinsics.checkNotNullParameter(rabbitWorkflowName, "rabbitWorkflowName");
        Intrinsics.checkNotNullParameter(transporterDataStore, "transporterDataStore");
        Intrinsics.checkNotNullParameter(sentinelDataStore, "sentinelDataStore");
        Intrinsics.checkNotNullParameter(stopsDataStore, "stopsDataStore");
        this.rabbitWorkflowName = rabbitWorkflowName;
        this.transporterDataStore = transporterDataStore;
        this.sentinelDataStore = sentinelDataStore;
        this.stopsDataStore = stopsDataStore;
    }

    public static /* synthetic */ SentinelTakeSelfieDeciderData copy$default(SentinelTakeSelfieDeciderData sentinelTakeSelfieDeciderData, RabbitWorkflowName rabbitWorkflowName, TransporterAttributeStore transporterAttributeStore, SentinelDataStore sentinelDataStore, StopsDao stopsDao, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rabbitWorkflowName = sentinelTakeSelfieDeciderData.rabbitWorkflowName;
        }
        if ((i2 & 2) != 0) {
            transporterAttributeStore = sentinelTakeSelfieDeciderData.transporterDataStore;
        }
        if ((i2 & 4) != 0) {
            sentinelDataStore = sentinelTakeSelfieDeciderData.sentinelDataStore;
        }
        if ((i2 & 8) != 0) {
            stopsDao = sentinelTakeSelfieDeciderData.stopsDataStore;
        }
        return sentinelTakeSelfieDeciderData.copy(rabbitWorkflowName, transporterAttributeStore, sentinelDataStore, stopsDao);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RabbitWorkflowName getRabbitWorkflowName() {
        return this.rabbitWorkflowName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TransporterAttributeStore getTransporterDataStore() {
        return this.transporterDataStore;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SentinelDataStore getSentinelDataStore() {
        return this.sentinelDataStore;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StopsDao getStopsDataStore() {
        return this.stopsDataStore;
    }

    public final SentinelTakeSelfieDeciderData copy(RabbitWorkflowName rabbitWorkflowName, TransporterAttributeStore transporterDataStore, SentinelDataStore sentinelDataStore, StopsDao stopsDataStore) {
        Intrinsics.checkNotNullParameter(rabbitWorkflowName, "rabbitWorkflowName");
        Intrinsics.checkNotNullParameter(transporterDataStore, "transporterDataStore");
        Intrinsics.checkNotNullParameter(sentinelDataStore, "sentinelDataStore");
        Intrinsics.checkNotNullParameter(stopsDataStore, "stopsDataStore");
        return new SentinelTakeSelfieDeciderData(rabbitWorkflowName, transporterDataStore, sentinelDataStore, stopsDataStore);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentinelTakeSelfieDeciderData)) {
            return false;
        }
        SentinelTakeSelfieDeciderData sentinelTakeSelfieDeciderData = (SentinelTakeSelfieDeciderData) other;
        return this.rabbitWorkflowName == sentinelTakeSelfieDeciderData.rabbitWorkflowName && Intrinsics.areEqual(this.transporterDataStore, sentinelTakeSelfieDeciderData.transporterDataStore) && Intrinsics.areEqual(this.sentinelDataStore, sentinelTakeSelfieDeciderData.sentinelDataStore) && Intrinsics.areEqual(this.stopsDataStore, sentinelTakeSelfieDeciderData.stopsDataStore);
    }

    public final RabbitWorkflowName getRabbitWorkflowName() {
        return this.rabbitWorkflowName;
    }

    public final SentinelDataStore getSentinelDataStore() {
        return this.sentinelDataStore;
    }

    public final StopsDao getStopsDataStore() {
        return this.stopsDataStore;
    }

    public final TransporterAttributeStore getTransporterDataStore() {
        return this.transporterDataStore;
    }

    public int hashCode() {
        return this.stopsDataStore.hashCode() + ((this.sentinelDataStore.hashCode() + ((this.transporterDataStore.hashCode() + (this.rabbitWorkflowName.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "SentinelTakeSelfieDeciderData(rabbitWorkflowName=" + this.rabbitWorkflowName + ", transporterDataStore=" + this.transporterDataStore + ", sentinelDataStore=" + this.sentinelDataStore + ", stopsDataStore=" + this.stopsDataStore + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
