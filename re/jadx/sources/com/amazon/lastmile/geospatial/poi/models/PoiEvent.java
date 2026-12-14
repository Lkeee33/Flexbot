package com.amazon.lastmile.geospatial.poi.models;

import androidx.compose.ui.tooling.ComposeViewAdapter$$ExternalSyntheticLambda5;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.amazon.safeguard.speeding.Speeding$$ExternalSyntheticLambda2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PoiEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000223B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\rHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u001aHÖ\u0081\u0004J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u00064"}, d2 = {"Lcom/amazon/lastmile/geospatial/poi/models/PoiEvent;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/lastmile/geospatial/poi/models/PoiEventType;", "poi", "Lcom/amazon/lastmile/geospatial/poi/models/PoiInfo;", "navigationStopReason", "Lcom/amazon/lastmile/geospatial/poi/models/NavigationStopReason;", "<init>", "(JLcom/amazon/lastmile/geospatial/poi/models/PoiEventType;Lcom/amazon/lastmile/geospatial/poi/models/PoiInfo;Lcom/amazon/lastmile/geospatial/poi/models/NavigationStopReason;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/amazon/lastmile/geospatial/poi/models/PoiEventType;Lcom/amazon/lastmile/geospatial/poi/models/PoiInfo;Lcom/amazon/lastmile/geospatial/poi/models/NavigationStopReason;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimestamp", "()J", "getEventType", "()Lcom/amazon/lastmile/geospatial/poi/models/PoiEventType;", "getPoi", "()Lcom/amazon/lastmile/geospatial/poi/models/PoiInfo;", "getNavigationStopReason", "()Lcom/amazon/lastmile/geospatial/poi/models/NavigationStopReason;", "poiId", "", "getPoiId", "()Ljava/lang/String;", "hasCompleteIdentification", "", "hasLocation", "isNavigationEvent", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$poi_event_sync_public_release", "$serializer", "Companion", "poi-event-sync-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PoiEvent {
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PoiEventType eventType;
    private final NavigationStopReason navigationStopReason;
    private final PoiInfo poi;
    private final long timestamp;

    /* JADX INFO: compiled from: PoiEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/geospatial/poi/models/PoiEvent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/geospatial/poi/models/PoiEvent;", "poi-event-sync-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PoiEvent> serializer() {
            return PoiEvent$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Speeding$$ExternalSyntheticLambda2(5)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new ComposeViewAdapter$$ExternalSyntheticLambda5(4))};
    }

    public /* synthetic */ PoiEvent(int i2, long j2, PoiEventType poiEventType, PoiInfo poiInfo, NavigationStopReason navigationStopReason, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, PoiEvent$$serializer.INSTANCE.getDescriptor());
        }
        this.timestamp = j2;
        this.eventType = poiEventType;
        if ((i2 & 4) == 0) {
            this.poi = new PoiInfo("", (String) null, (PoiType) null, (LatLng) null, (LatLng) null, (PoiAddress) null, (Map) null, 126, (DefaultConstructorMarker) null);
        } else {
            this.poi = poiInfo;
        }
        this.navigationStopReason = (i2 & 8) == 0 ? null : navigationStopReason;
        if (j2 <= 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Timestamp must be positive, but was ").toString());
        }
    }

    public PoiEvent(long j2, PoiEventType eventType, PoiInfo poi, NavigationStopReason navigationStopReason) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(poi, "poi");
        this.timestamp = j2;
        this.eventType = eventType;
        this.poi = poi;
        this.navigationStopReason = navigationStopReason;
        if (j2 <= 0) {
            throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Timestamp must be positive, but was ").toString());
        }
    }

    public /* synthetic */ PoiEvent(long j2, PoiEventType poiEventType, PoiInfo poiInfo, NavigationStopReason navigationStopReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, poiEventType, (i2 & 4) != 0 ? new PoiInfo("", (String) null, (PoiType) null, (LatLng) null, (LatLng) null, (PoiAddress) null, (Map) null, 126, (DefaultConstructorMarker) null) : poiInfo, (i2 & 8) != 0 ? null : navigationStopReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PoiEventType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return NavigationStopReason.INSTANCE.serializer();
    }

    public static /* synthetic */ PoiEvent copy$default(PoiEvent poiEvent, long j2, PoiEventType poiEventType, PoiInfo poiInfo, NavigationStopReason navigationStopReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = poiEvent.timestamp;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            poiEventType = poiEvent.eventType;
        }
        PoiEventType poiEventType2 = poiEventType;
        if ((i2 & 4) != 0) {
            poiInfo = poiEvent.poi;
        }
        PoiInfo poiInfo2 = poiInfo;
        if ((i2 & 8) != 0) {
            navigationStopReason = poiEvent.navigationStopReason;
        }
        return poiEvent.copy(j3, poiEventType2, poiInfo2, navigationStopReason);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0036  */
    @JvmStatic
    public static final /* synthetic */ void write$Self$poi_event_sync_public_release(PoiEvent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.timestamp);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.eventType);
        if (output.shouldEncodeElementDefault(serialDesc, 2)) {
            output.encodeSerializableElement(serialDesc, 2, PoiInfo$$serializer.INSTANCE, self.poi);
        } else {
            if (!Intrinsics.areEqual(self.poi, new PoiInfo("", (String) null, (PoiType) null, (LatLng) null, (LatLng) null, (PoiAddress) null, (Map) null, 126, (DefaultConstructorMarker) null))) {
                output.encodeSerializableElement(serialDesc, 2, PoiInfo$$serializer.INSTANCE, self.poi);
            }
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.navigationStopReason == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.navigationStopReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PoiEventType getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PoiInfo getPoi() {
        return this.poi;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NavigationStopReason getNavigationStopReason() {
        return this.navigationStopReason;
    }

    public final PoiEvent copy(long timestamp, PoiEventType eventType, PoiInfo poi, NavigationStopReason navigationStopReason) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(poi, "poi");
        return new PoiEvent(timestamp, eventType, poi, navigationStopReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiEvent)) {
            return false;
        }
        PoiEvent poiEvent = (PoiEvent) other;
        return this.timestamp == poiEvent.timestamp && this.eventType == poiEvent.eventType && Intrinsics.areEqual(this.poi, poiEvent.poi) && this.navigationStopReason == poiEvent.navigationStopReason;
    }

    public final PoiEventType getEventType() {
        return this.eventType;
    }

    public final NavigationStopReason getNavigationStopReason() {
        return this.navigationStopReason;
    }

    public final PoiInfo getPoi() {
        return this.poi;
    }

    public final String getPoiId() {
        return this.poi.getId();
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final boolean hasCompleteIdentification() {
        return this.poi.getId().length() > 0 && this.poi.getType() != PoiType.OTHER;
    }

    public final boolean hasLocation() {
        return this.poi.getLocation() != null;
    }

    public int hashCode() {
        int iHashCode = (this.poi.hashCode() + ((this.eventType.hashCode() + (Long.hashCode(this.timestamp) * 31)) * 31)) * 31;
        NavigationStopReason navigationStopReason = this.navigationStopReason;
        return iHashCode + (navigationStopReason == null ? 0 : navigationStopReason.hashCode());
    }

    public final boolean isNavigationEvent() {
        PoiEventType poiEventType = this.eventType;
        return poiEventType == PoiEventType.POI_NAVIGATE_CLICKED || poiEventType == PoiEventType.POI_NAVIGATION_STOPPED;
    }

    public String toString() {
        return "PoiEvent(timestamp=" + this.timestamp + ", eventType=" + this.eventType + ", poi=" + this.poi + ", navigationStopReason=" + this.navigationStopReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
