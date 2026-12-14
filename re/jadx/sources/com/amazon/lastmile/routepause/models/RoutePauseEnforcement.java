package com.amazon.lastmile.routepause.models;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.material3.ShapesKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import kotlinx.datetime.serializers.InstantIso8601Serializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import r.z0$$ExternalSyntheticLambda0;
import r.z0$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: RoutePauseEnforcement.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002FGBa\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016B\u0083\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0015\u0010\u001aJ\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00104\u001a\u00020\rHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\u0011HÆ\u0003J\t\u00107\u001a\u00020\u0013HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003Jy\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001J\u0014\u0010:\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010<\u001a\u00020\rHÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bER\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,¨\u0006H"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;", "", "id", "", "name", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentName;", "type", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementType;", Extras.INSTANT_OFFER_START_TIME, "Lkotlinx/datetime/Instant;", "endTime", "enforcedEndTime", ExtendedNewsfeedRow.PRIORITY, "", "metadata", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentMetadata;", "status", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementStatus;", "recordStartAction", "", "recordEndAction", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentName;Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementType;Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;ILcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentMetadata;Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementStatus;ZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentName;Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementType;Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;ILcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentMetadata;Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementStatus;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentName;", "getType", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementType;", "getStartTime", "()Lkotlinx/datetime/Instant;", "getEndTime", "getEnforcedEndTime", "getPriority", "()I", "getMetadata", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentMetadata;", "getStatus", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementStatus;", "getRecordStartAction", "()Z", "getRecordEndAction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$route_pause_business_public_release", "$serializer", "Companion", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RoutePauseEnforcement {
    private static final Lazy<KSerializer<Object>>[] $childSerializers;
    private final Instant endTime;
    private final Instant enforcedEndTime;
    private final String id;
    private final RoutePauseEnrichmentMetadata metadata;
    private final RoutePauseEnrichmentName name;
    private final int priority;
    private final boolean recordEndAction;
    private final boolean recordStartAction;
    private final Instant startTime;
    private final RoutePauseEnforcementStatus status;
    private final RoutePauseEnforcementType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RoutePauseEnforcement.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<RoutePauseEnforcement> serializer() {
            return RoutePauseEnforcement$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        int i2 = 5;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new z0$$ExternalSyntheticLambda0(4)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new z0$$ExternalSyntheticLambda1(i2)), null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new ShapesKt$$ExternalSyntheticLambda0(i2)), null, null};
    }

    public /* synthetic */ RoutePauseEnforcement(int i2, String str, RoutePauseEnrichmentName routePauseEnrichmentName, RoutePauseEnforcementType routePauseEnforcementType, Instant instant, Instant instant2, Instant instant3, int i3, RoutePauseEnrichmentMetadata routePauseEnrichmentMetadata, RoutePauseEnforcementStatus routePauseEnforcementStatus, boolean z2, boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        if (2047 != (i2 & 2047)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 2047, RoutePauseEnforcement$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = routePauseEnrichmentName;
        this.type = routePauseEnforcementType;
        this.startTime = instant;
        this.endTime = instant2;
        this.enforcedEndTime = instant3;
        this.priority = i3;
        this.metadata = routePauseEnrichmentMetadata;
        this.status = routePauseEnforcementStatus;
        this.recordStartAction = z2;
        this.recordEndAction = z3;
    }

    public RoutePauseEnforcement(String id, RoutePauseEnrichmentName name, RoutePauseEnforcementType type, Instant startTime, Instant endTime, Instant instant, int i2, RoutePauseEnrichmentMetadata metadata, RoutePauseEnforcementStatus status, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.name = name;
        this.type = type;
        this.startTime = startTime;
        this.endTime = endTime;
        this.enforcedEndTime = instant;
        this.priority = i2;
        this.metadata = metadata;
        this.status = status;
        this.recordStartAction = z2;
        this.recordEndAction = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.amazon.lastmile.routepause.models.RoutePauseEnrichmentName", RoutePauseEnrichmentName.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return RoutePauseEnforcementType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return RoutePauseEnforcementStatus.INSTANCE.serializer();
    }

    public static /* synthetic */ RoutePauseEnforcement copy$default(RoutePauseEnforcement routePauseEnforcement, String str, RoutePauseEnrichmentName routePauseEnrichmentName, RoutePauseEnforcementType routePauseEnforcementType, Instant instant, Instant instant2, Instant instant3, int i2, RoutePauseEnrichmentMetadata routePauseEnrichmentMetadata, RoutePauseEnforcementStatus routePauseEnforcementStatus, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = routePauseEnforcement.id;
        }
        if ((i3 & 2) != 0) {
            routePauseEnrichmentName = routePauseEnforcement.name;
        }
        if ((i3 & 4) != 0) {
            routePauseEnforcementType = routePauseEnforcement.type;
        }
        if ((i3 & 8) != 0) {
            instant = routePauseEnforcement.startTime;
        }
        if ((i3 & 16) != 0) {
            instant2 = routePauseEnforcement.endTime;
        }
        if ((i3 & 32) != 0) {
            instant3 = routePauseEnforcement.enforcedEndTime;
        }
        if ((i3 & 64) != 0) {
            i2 = routePauseEnforcement.priority;
        }
        if ((i3 & 128) != 0) {
            routePauseEnrichmentMetadata = routePauseEnforcement.metadata;
        }
        if ((i3 & 256) != 0) {
            routePauseEnforcementStatus = routePauseEnforcement.status;
        }
        if ((i3 & 512) != 0) {
            z2 = routePauseEnforcement.recordStartAction;
        }
        if ((i3 & 1024) != 0) {
            z3 = routePauseEnforcement.recordEndAction;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        RoutePauseEnrichmentMetadata routePauseEnrichmentMetadata2 = routePauseEnrichmentMetadata;
        RoutePauseEnforcementStatus routePauseEnforcementStatus2 = routePauseEnforcementStatus;
        Instant instant4 = instant3;
        int i4 = i2;
        Instant instant5 = instant2;
        RoutePauseEnforcementType routePauseEnforcementType2 = routePauseEnforcementType;
        return routePauseEnforcement.copy(str, routePauseEnrichmentName, routePauseEnforcementType2, instant, instant5, instant4, i4, routePauseEnrichmentMetadata2, routePauseEnforcementStatus2, z4, z5);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$route_pause_business_public_release(RoutePauseEnforcement self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.name);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.type);
        InstantIso8601Serializer instantIso8601Serializer = InstantIso8601Serializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 3, instantIso8601Serializer, self.startTime);
        output.encodeSerializableElement(serialDesc, 4, instantIso8601Serializer, self.endTime);
        output.encodeNullableSerializableElement(serialDesc, 5, instantIso8601Serializer, self.enforcedEndTime);
        output.encodeIntElement(serialDesc, 6, self.priority);
        output.encodeSerializableElement(serialDesc, 7, RoutePauseEnrichmentMetadata$$serializer.INSTANCE, self.metadata);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.status);
        output.encodeBooleanElement(serialDesc, 9, self.recordStartAction);
        output.encodeBooleanElement(serialDesc, 10, self.recordEndAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getRecordStartAction() {
        return this.recordStartAction;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getRecordEndAction() {
        return this.recordEndAction;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoutePauseEnrichmentName getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RoutePauseEnforcementType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Instant getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Instant getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Instant getEnforcedEndTime() {
        return this.enforcedEndTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RoutePauseEnrichmentMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RoutePauseEnforcementStatus getStatus() {
        return this.status;
    }

    public final RoutePauseEnforcement copy(String id, RoutePauseEnrichmentName name, RoutePauseEnforcementType type, Instant startTime, Instant endTime, Instant enforcedEndTime, int priority, RoutePauseEnrichmentMetadata metadata, RoutePauseEnforcementStatus status, boolean recordStartAction, boolean recordEndAction) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(status, "status");
        return new RoutePauseEnforcement(id, name, type, startTime, endTime, enforcedEndTime, priority, metadata, status, recordStartAction, recordEndAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutePauseEnforcement)) {
            return false;
        }
        RoutePauseEnforcement routePauseEnforcement = (RoutePauseEnforcement) other;
        return Intrinsics.areEqual(this.id, routePauseEnforcement.id) && this.name == routePauseEnforcement.name && this.type == routePauseEnforcement.type && Intrinsics.areEqual(this.startTime, routePauseEnforcement.startTime) && Intrinsics.areEqual(this.endTime, routePauseEnforcement.endTime) && Intrinsics.areEqual(this.enforcedEndTime, routePauseEnforcement.enforcedEndTime) && this.priority == routePauseEnforcement.priority && Intrinsics.areEqual(this.metadata, routePauseEnforcement.metadata) && this.status == routePauseEnforcement.status && this.recordStartAction == routePauseEnforcement.recordStartAction && this.recordEndAction == routePauseEnforcement.recordEndAction;
    }

    public final Instant getEndTime() {
        return this.endTime;
    }

    public final Instant getEnforcedEndTime() {
        return this.enforcedEndTime;
    }

    public final String getId() {
        return this.id;
    }

    public final RoutePauseEnrichmentMetadata getMetadata() {
        return this.metadata;
    }

    public final RoutePauseEnrichmentName getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getRecordEndAction() {
        return this.recordEndAction;
    }

    public final boolean getRecordStartAction() {
        return this.recordStartAction;
    }

    public final Instant getStartTime() {
        return this.startTime;
    }

    public final RoutePauseEnforcementStatus getStatus() {
        return this.status;
    }

    public final RoutePauseEnforcementType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.endTime.hashCode() + ((this.startTime.hashCode() + ((this.type.hashCode() + ((this.name.hashCode() + (this.id.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        Instant instant = this.enforcedEndTime;
        return Boolean.hashCode(this.recordEndAction) + J$$ExternalSyntheticOutline0.m((this.status.hashCode() + ((this.metadata.hashCode() + F$$ExternalSyntheticOutline0.m(this.priority, (iHashCode + (instant == null ? 0 : instant.hashCode())) * 31, 31)) * 31)) * 31, 31, this.recordStartAction);
    }

    public String toString() {
        String str = this.id;
        RoutePauseEnrichmentName routePauseEnrichmentName = this.name;
        RoutePauseEnforcementType routePauseEnforcementType = this.type;
        Instant instant = this.startTime;
        Instant instant2 = this.endTime;
        Instant instant3 = this.enforcedEndTime;
        int i2 = this.priority;
        RoutePauseEnrichmentMetadata routePauseEnrichmentMetadata = this.metadata;
        RoutePauseEnforcementStatus routePauseEnforcementStatus = this.status;
        boolean z2 = this.recordStartAction;
        boolean z3 = this.recordEndAction;
        StringBuilder sb = new StringBuilder("RoutePauseEnforcement(id=");
        sb.append(str);
        sb.append(", name=");
        sb.append(routePauseEnrichmentName);
        sb.append(", type=");
        sb.append(routePauseEnforcementType);
        sb.append(", startTime=");
        sb.append(instant);
        sb.append(", endTime=");
        sb.append(instant2);
        sb.append(", enforcedEndTime=");
        sb.append(instant3);
        sb.append(", priority=");
        sb.append(i2);
        sb.append(", metadata=");
        sb.append(routePauseEnrichmentMetadata);
        sb.append(", status=");
        sb.append(routePauseEnforcementStatus);
        sb.append(", recordStartAction=");
        sb.append(z2);
        sb.append(", recordEndAction=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
