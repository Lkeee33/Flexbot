package com.amazon.lastmile.routepause.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.compose.expander.PreviewsKt$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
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

/* JADX INFO: compiled from: RoutePauseRecordItineraryActionData.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseRecordItineraryActionData;", "", "enforcement", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;", "itineraryActionEventType", "Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionEventType;", "<init>", "(Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionEventType;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionEventType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEnforcement", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;", "getItineraryActionEventType", "()Lcom/amazon/lastmile/routepause/models/RoutePauseItineraryActionEventType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$route_pause_business_public_release", "$serializer", "Companion", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RoutePauseRecordItineraryActionData {
    private final RoutePauseEnforcement enforcement;
    private final RoutePauseItineraryActionEventType itineraryActionEventType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new PreviewsKt$$ExternalSyntheticLambda2(5))};

    /* JADX INFO: compiled from: RoutePauseRecordItineraryActionData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseRecordItineraryActionData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/routepause/models/RoutePauseRecordItineraryActionData;", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<RoutePauseRecordItineraryActionData> serializer() {
            return RoutePauseRecordItineraryActionData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RoutePauseRecordItineraryActionData(int i2, RoutePauseEnforcement routePauseEnforcement, RoutePauseItineraryActionEventType routePauseItineraryActionEventType, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, RoutePauseRecordItineraryActionData$$serializer.INSTANCE.getDescriptor());
        }
        this.enforcement = routePauseEnforcement;
        this.itineraryActionEventType = routePauseItineraryActionEventType;
    }

    public RoutePauseRecordItineraryActionData(RoutePauseEnforcement enforcement, RoutePauseItineraryActionEventType itineraryActionEventType) {
        Intrinsics.checkNotNullParameter(enforcement, "enforcement");
        Intrinsics.checkNotNullParameter(itineraryActionEventType, "itineraryActionEventType");
        this.enforcement = enforcement;
        this.itineraryActionEventType = itineraryActionEventType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return RoutePauseItineraryActionEventType.INSTANCE.serializer();
    }

    public static /* synthetic */ RoutePauseRecordItineraryActionData copy$default(RoutePauseRecordItineraryActionData routePauseRecordItineraryActionData, RoutePauseEnforcement routePauseEnforcement, RoutePauseItineraryActionEventType routePauseItineraryActionEventType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            routePauseEnforcement = routePauseRecordItineraryActionData.enforcement;
        }
        if ((i2 & 2) != 0) {
            routePauseItineraryActionEventType = routePauseRecordItineraryActionData.itineraryActionEventType;
        }
        return routePauseRecordItineraryActionData.copy(routePauseEnforcement, routePauseItineraryActionEventType);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$route_pause_business_public_release(RoutePauseRecordItineraryActionData self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, RoutePauseEnforcement$$serializer.INSTANCE, self.enforcement);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.itineraryActionEventType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RoutePauseEnforcement getEnforcement() {
        return this.enforcement;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoutePauseItineraryActionEventType getItineraryActionEventType() {
        return this.itineraryActionEventType;
    }

    public final RoutePauseRecordItineraryActionData copy(RoutePauseEnforcement enforcement, RoutePauseItineraryActionEventType itineraryActionEventType) {
        Intrinsics.checkNotNullParameter(enforcement, "enforcement");
        Intrinsics.checkNotNullParameter(itineraryActionEventType, "itineraryActionEventType");
        return new RoutePauseRecordItineraryActionData(enforcement, itineraryActionEventType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutePauseRecordItineraryActionData)) {
            return false;
        }
        RoutePauseRecordItineraryActionData routePauseRecordItineraryActionData = (RoutePauseRecordItineraryActionData) other;
        return Intrinsics.areEqual(this.enforcement, routePauseRecordItineraryActionData.enforcement) && this.itineraryActionEventType == routePauseRecordItineraryActionData.itineraryActionEventType;
    }

    public final RoutePauseEnforcement getEnforcement() {
        return this.enforcement;
    }

    public final RoutePauseItineraryActionEventType getItineraryActionEventType() {
        return this.itineraryActionEventType;
    }

    public int hashCode() {
        return this.itineraryActionEventType.hashCode() + (this.enforcement.hashCode() * 31);
    }

    public String toString() {
        return "RoutePauseRecordItineraryActionData(enforcement=" + this.enforcement + ", itineraryActionEventType=" + this.itineraryActionEventType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
