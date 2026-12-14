package com.amazon.rabbitjj.jackjack;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnss;
import com.amazon.jackjack.datamodels.events;
import com.amazon.jackjack.datamodels.phonecall.PhoneCallStateUpdate;
import com.amazon.jackjack.datamodels.stop.SubstopStateSnapshot;
import com.amazon.jjcomms.datamodels.Priority;
import com.amazon.location.model.Location;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbitjjandroid.interfaces.ConnectedDevicesNavigationEventType;
import com.amazon.rabbitjjandroid.interfaces.VehicleGearState;
import com.amazon.rabbitjjandroid.interfaces.VehicleKeyfobProximityState;
import com.amazon.rabbitjjandroid.interfaces.VehicleNavigationState;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\f\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "", ExtendedNewsfeedRow.PRIORITY, "Lcom/amazon/jjcomms/datamodels/Priority;", "<init>", "(Lcom/amazon/jjcomms/datamodels/Priority;)V", "getPriority", "()Lcom/amazon/jjcomms/datamodels/Priority;", "LocationUpdate", "PackageScanUpdate", "GearPosition", "VehicleInfo", "VehicleGnss", "Rtcm", "AbortStop", "StopCompleted", "HandoffIntentAcknowledgement", "SubstopStateUpdate", "PhoneCallInitiatedMsg", "PhoneCallStateUpdateMsg", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$AbortStop;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$GearPosition;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$HandoffIntentAcknowledgement;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$LocationUpdate;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$PackageScanUpdate;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$PhoneCallInitiatedMsg;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$PhoneCallStateUpdateMsg;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$Rtcm;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$StopCompleted;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$SubstopStateUpdate;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$VehicleGnss;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$VehicleInfo;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class JJOutgoingMessage {
    public static final int $stable = 0;
    private final Priority priority;

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$AbortStop;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "reason", "Lcom/amazon/jackjack/datamodels/events$Event$RabbitAbortStop$AbortReason;", "<init>", "(Lcom/amazon/jackjack/datamodels/events$Event$RabbitAbortStop$AbortReason;)V", "getReason", "()Lcom/amazon/jackjack/datamodels/events$Event$RabbitAbortStop$AbortReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AbortStop extends JJOutgoingMessage {
        public static final int $stable = 0;
        private final events.Event.RabbitAbortStop.AbortReason reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AbortStop(events.Event.RabbitAbortStop.AbortReason reason) {
            super(null, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ AbortStop copy$default(AbortStop abortStop, events.Event.RabbitAbortStop.AbortReason abortReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                abortReason = abortStop.reason;
            }
            return abortStop.copy(abortReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final events.Event.RabbitAbortStop.AbortReason getReason() {
            return this.reason;
        }

        public final AbortStop copy(events.Event.RabbitAbortStop.AbortReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new AbortStop(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AbortStop) && this.reason == ((AbortStop) other).reason;
        }

        public final events.Event.RabbitAbortStop.AbortReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "AbortStop(reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$GearPosition;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "gearPositionValue", "", "<init>", "(I)V", "getGearPositionValue", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GearPosition extends JJOutgoingMessage {
        public static final int $stable = 0;
        private final int gearPositionValue;

        /* JADX WARN: Multi-variable type inference failed */
        public GearPosition(int i2) {
            super(null, 1, 0 == true ? 1 : 0);
            this.gearPositionValue = i2;
        }

        public static /* synthetic */ GearPosition copy$default(GearPosition gearPosition, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = gearPosition.gearPositionValue;
            }
            return gearPosition.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getGearPositionValue() {
            return this.gearPositionValue;
        }

        public final GearPosition copy(int gearPositionValue) {
            return new GearPosition(gearPositionValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GearPosition) && this.gearPositionValue == ((GearPosition) other).gearPositionValue;
        }

        public final int getGearPositionValue() {
            return this.gearPositionValue;
        }

        public int hashCode() {
            return Integer.hashCode(this.gearPositionValue);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.gearPositionValue, "GearPosition(gearPositionValue=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$HandoffIntentAcknowledgement;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", JJHandoffIntentSimulator.EXTRA_INTENT_ID, "", "success", "", "queued", "errorMessage", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;)V", "getIntentId", "()Ljava/lang/String;", "getSuccess", "()Z", "getQueued", "getErrorMessage", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HandoffIntentAcknowledgement extends JJOutgoingMessage {
        public static final int $stable = 0;
        private final String errorMessage;
        private final String intentId;
        private final boolean queued;
        private final boolean success;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HandoffIntentAcknowledgement(String intentId, boolean z2, boolean z3, String errorMessage) {
            super(null, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(intentId, "intentId");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.intentId = intentId;
            this.success = z2;
            this.queued = z3;
            this.errorMessage = errorMessage;
        }

        public /* synthetic */ HandoffIntentAcknowledgement(String str, boolean z2, boolean z3, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z2, z3, (i2 & 8) != 0 ? "" : str2);
        }

        public static /* synthetic */ HandoffIntentAcknowledgement copy$default(HandoffIntentAcknowledgement handoffIntentAcknowledgement, String str, boolean z2, boolean z3, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = handoffIntentAcknowledgement.intentId;
            }
            if ((i2 & 2) != 0) {
                z2 = handoffIntentAcknowledgement.success;
            }
            if ((i2 & 4) != 0) {
                z3 = handoffIntentAcknowledgement.queued;
            }
            if ((i2 & 8) != 0) {
                str2 = handoffIntentAcknowledgement.errorMessage;
            }
            return handoffIntentAcknowledgement.copy(str, z2, z3, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIntentId() {
            return this.intentId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getQueued() {
            return this.queued;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final HandoffIntentAcknowledgement copy(String intentId, boolean success, boolean queued, String errorMessage) {
            Intrinsics.checkNotNullParameter(intentId, "intentId");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new HandoffIntentAcknowledgement(intentId, success, queued, errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HandoffIntentAcknowledgement)) {
                return false;
            }
            HandoffIntentAcknowledgement handoffIntentAcknowledgement = (HandoffIntentAcknowledgement) other;
            return Intrinsics.areEqual(this.intentId, handoffIntentAcknowledgement.intentId) && this.success == handoffIntentAcknowledgement.success && this.queued == handoffIntentAcknowledgement.queued && Intrinsics.areEqual(this.errorMessage, handoffIntentAcknowledgement.errorMessage);
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getIntentId() {
            return this.intentId;
        }

        public final boolean getQueued() {
            return this.queued;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            return this.errorMessage.hashCode() + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.intentId.hashCode() * 31, 31, this.success), 31, this.queued);
        }

        public String toString() {
            String str = this.intentId;
            boolean z2 = this.success;
            return L$$ExternalSyntheticOutline0.m(", errorMessage=", this.errorMessage, CrashDetailKeys.CLOSED_PARENTHESIS, AppLaunchChecker$$ExternalSyntheticOutline0.m("HandoffIntentAcknowledgement(intentId=", str, ", success=", ", queued=", z2), this.queued);
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$LocationUpdate;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "location", "Lcom/amazon/location/model/Location;", "<init>", "(Lcom/amazon/location/model/Location;)V", "getLocation", "()Lcom/amazon/location/model/Location;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LocationUpdate extends JJOutgoingMessage {
        public static final int $stable = 8;
        private final Location location;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LocationUpdate(Location location) {
            super(Priority.NORMAL, null);
            Intrinsics.checkNotNullParameter(location, "location");
            this.location = location;
        }

        public static /* synthetic */ LocationUpdate copy$default(LocationUpdate locationUpdate, Location location, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                location = locationUpdate.location;
            }
            return locationUpdate.copy(location);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        public final LocationUpdate copy(Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
            return new LocationUpdate(location);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LocationUpdate) && Intrinsics.areEqual(this.location, ((LocationUpdate) other).location);
        }

        public final Location getLocation() {
            return this.location;
        }

        public int hashCode() {
            return this.location.hashCode();
        }

        public String toString() {
            return "LocationUpdate(location=" + this.location + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$PackageScanUpdate;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", OptionalModuleUtils.BARCODE, "", "isScanned", "", "stopId", "substopId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getBarcode", "()Ljava/lang/String;", "()Z", "getStopId", "getSubstopId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PackageScanUpdate extends JJOutgoingMessage {
        public static final int $stable = 0;
        private final String barcode;
        private final boolean isScanned;
        private final String stopId;
        private final String substopId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PackageScanUpdate(String barcode, boolean z2, String str, String str2) {
            super(null, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            this.barcode = barcode;
            this.isScanned = z2;
            this.stopId = str;
            this.substopId = str2;
        }

        public /* synthetic */ PackageScanUpdate(String str, boolean z2, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z2, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
        }

        public static /* synthetic */ PackageScanUpdate copy$default(PackageScanUpdate packageScanUpdate, String str, boolean z2, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = packageScanUpdate.barcode;
            }
            if ((i2 & 2) != 0) {
                z2 = packageScanUpdate.isScanned;
            }
            if ((i2 & 4) != 0) {
                str2 = packageScanUpdate.stopId;
            }
            if ((i2 & 8) != 0) {
                str3 = packageScanUpdate.substopId;
            }
            return packageScanUpdate.copy(str, z2, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBarcode() {
            return this.barcode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsScanned() {
            return this.isScanned;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSubstopId() {
            return this.substopId;
        }

        public final PackageScanUpdate copy(String barcode, boolean isScanned, String stopId, String substopId) {
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            return new PackageScanUpdate(barcode, isScanned, stopId, substopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageScanUpdate)) {
                return false;
            }
            PackageScanUpdate packageScanUpdate = (PackageScanUpdate) other;
            return Intrinsics.areEqual(this.barcode, packageScanUpdate.barcode) && this.isScanned == packageScanUpdate.isScanned && Intrinsics.areEqual(this.stopId, packageScanUpdate.stopId) && Intrinsics.areEqual(this.substopId, packageScanUpdate.substopId);
        }

        public final String getBarcode() {
            return this.barcode;
        }

        public final String getStopId() {
            return this.stopId;
        }

        public final String getSubstopId() {
            return this.substopId;
        }

        public int hashCode() {
            int iM = J$$ExternalSyntheticOutline0.m(this.barcode.hashCode() * 31, 31, this.isScanned);
            String str = this.stopId;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.substopId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final boolean isScanned() {
            return this.isScanned;
        }

        public String toString() {
            String str = this.barcode;
            boolean z2 = this.isScanned;
            return C0742g$$ExternalSyntheticOutline0.m(AppLaunchChecker$$ExternalSyntheticOutline0.m("PackageScanUpdate(barcode=", str, ", isScanned=", ", stopId=", z2), this.stopId, ", substopId=", this.substopId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$PhoneCallInitiatedMsg;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "initiatedTimestamp", "", "<init>", "(J)V", "getInitiatedTimestamp", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PhoneCallInitiatedMsg extends JJOutgoingMessage {
        public static final int $stable = 0;
        private final long initiatedTimestamp;

        /* JADX WARN: Multi-variable type inference failed */
        public PhoneCallInitiatedMsg(long j2) {
            super(null, 1, 0 == true ? 1 : 0);
            this.initiatedTimestamp = j2;
        }

        public static /* synthetic */ PhoneCallInitiatedMsg copy$default(PhoneCallInitiatedMsg phoneCallInitiatedMsg, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = phoneCallInitiatedMsg.initiatedTimestamp;
            }
            return phoneCallInitiatedMsg.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getInitiatedTimestamp() {
            return this.initiatedTimestamp;
        }

        public final PhoneCallInitiatedMsg copy(long initiatedTimestamp) {
            return new PhoneCallInitiatedMsg(initiatedTimestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhoneCallInitiatedMsg) && this.initiatedTimestamp == ((PhoneCallInitiatedMsg) other).initiatedTimestamp;
        }

        public final long getInitiatedTimestamp() {
            return this.initiatedTimestamp;
        }

        public int hashCode() {
            return Long.hashCode(this.initiatedTimestamp);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.initiatedTimestamp, "PhoneCallInitiatedMsg(initiatedTimestamp=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$PhoneCallStateUpdateMsg;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "state", "Lcom/amazon/jackjack/datamodels/phonecall/PhoneCallStateUpdate$PhoneCallState;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "errorMessage", "", "<init>", "(Lcom/amazon/jackjack/datamodels/phonecall/PhoneCallStateUpdate$PhoneCallState;JLjava/lang/String;)V", "getState", "()Lcom/amazon/jackjack/datamodels/phonecall/PhoneCallStateUpdate$PhoneCallState;", "getTimestamp", "()J", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PhoneCallStateUpdateMsg extends JJOutgoingMessage {
        public static final int $stable = 0;
        private final String errorMessage;
        private final PhoneCallStateUpdate.PhoneCallState state;
        private final long timestamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PhoneCallStateUpdateMsg(PhoneCallStateUpdate.PhoneCallState state, long j2, String errorMessage) {
            super(null, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.state = state;
            this.timestamp = j2;
            this.errorMessage = errorMessage;
        }

        public static /* synthetic */ PhoneCallStateUpdateMsg copy$default(PhoneCallStateUpdateMsg phoneCallStateUpdateMsg, PhoneCallStateUpdate.PhoneCallState phoneCallState, long j2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                phoneCallState = phoneCallStateUpdateMsg.state;
            }
            if ((i2 & 2) != 0) {
                j2 = phoneCallStateUpdateMsg.timestamp;
            }
            if ((i2 & 4) != 0) {
                str = phoneCallStateUpdateMsg.errorMessage;
            }
            return phoneCallStateUpdateMsg.copy(phoneCallState, j2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PhoneCallStateUpdate.PhoneCallState getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final PhoneCallStateUpdateMsg copy(PhoneCallStateUpdate.PhoneCallState state, long timestamp, String errorMessage) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new PhoneCallStateUpdateMsg(state, timestamp, errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhoneCallStateUpdateMsg)) {
                return false;
            }
            PhoneCallStateUpdateMsg phoneCallStateUpdateMsg = (PhoneCallStateUpdateMsg) other;
            return this.state == phoneCallStateUpdateMsg.state && this.timestamp == phoneCallStateUpdateMsg.timestamp && Intrinsics.areEqual(this.errorMessage, phoneCallStateUpdateMsg.errorMessage);
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final PhoneCallStateUpdate.PhoneCallState getState() {
            return this.state;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            return this.errorMessage.hashCode() + F$$ExternalSyntheticOutline1.m(this.state.hashCode() * 31, 31, this.timestamp);
        }

        public String toString() {
            PhoneCallStateUpdate.PhoneCallState phoneCallState = this.state;
            long j2 = this.timestamp;
            String str = this.errorMessage;
            StringBuilder sb = new StringBuilder("PhoneCallStateUpdateMsg(state=");
            sb.append(phoneCallState);
            sb.append(", timestamp=");
            sb.append(j2);
            return MetricSchema$$ExternalSyntheticOutline1.m(sb, ", errorMessage=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$Rtcm;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "rtcm", "Lcom/amazon/jackjack/datamodels/events$Event$Rtcm;", "<init>", "(Lcom/amazon/jackjack/datamodels/events$Event$Rtcm;)V", "getRtcm", "()Lcom/amazon/jackjack/datamodels/events$Event$Rtcm;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Rtcm extends JJOutgoingMessage {
        public static final int $stable = 8;
        private final events.Event.Rtcm rtcm;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rtcm(events.Event.Rtcm rtcm) {
            super(Priority.NORMAL, null);
            Intrinsics.checkNotNullParameter(rtcm, "rtcm");
            this.rtcm = rtcm;
        }

        public static /* synthetic */ Rtcm copy$default(Rtcm rtcm, events.Event.Rtcm rtcm2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                rtcm2 = rtcm.rtcm;
            }
            return rtcm.copy(rtcm2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final events.Event.Rtcm getRtcm() {
            return this.rtcm;
        }

        public final Rtcm copy(events.Event.Rtcm rtcm) {
            Intrinsics.checkNotNullParameter(rtcm, "rtcm");
            return new Rtcm(rtcm);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Rtcm) && Intrinsics.areEqual(this.rtcm, ((Rtcm) other).rtcm);
        }

        public final events.Event.Rtcm getRtcm() {
            return this.rtcm;
        }

        public int hashCode() {
            return this.rtcm.hashCode();
        }

        public String toString() {
            return "Rtcm(rtcm=" + this.rtcm + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$StopCompleted;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StopCompleted extends JJOutgoingMessage {
        public static final int $stable = 0;
        public static final StopCompleted INSTANCE = new StopCompleted();

        /* JADX WARN: Multi-variable type inference failed */
        private StopCompleted() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StopCompleted);
        }

        public int hashCode() {
            return -2023960963;
        }

        public String toString() {
            return "StopCompleted";
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$SubstopStateUpdate;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "snapshot", "Lcom/amazon/jackjack/datamodels/stop/SubstopStateSnapshot;", "<init>", "(Lcom/amazon/jackjack/datamodels/stop/SubstopStateSnapshot;)V", "getSnapshot", "()Lcom/amazon/jackjack/datamodels/stop/SubstopStateSnapshot;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubstopStateUpdate extends JJOutgoingMessage {
        public static final int $stable = 8;
        private final SubstopStateSnapshot snapshot;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SubstopStateUpdate(SubstopStateSnapshot snapshot) {
            super(null, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.snapshot = snapshot;
        }

        public static /* synthetic */ SubstopStateUpdate copy$default(SubstopStateUpdate substopStateUpdate, SubstopStateSnapshot substopStateSnapshot, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                substopStateSnapshot = substopStateUpdate.snapshot;
            }
            return substopStateUpdate.copy(substopStateSnapshot);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SubstopStateSnapshot getSnapshot() {
            return this.snapshot;
        }

        public final SubstopStateUpdate copy(SubstopStateSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            return new SubstopStateUpdate(snapshot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubstopStateUpdate) && Intrinsics.areEqual(this.snapshot, ((SubstopStateUpdate) other).snapshot);
        }

        public final SubstopStateSnapshot getSnapshot() {
            return this.snapshot;
        }

        public int hashCode() {
            return this.snapshot.hashCode();
        }

        public String toString() {
            return "SubstopStateUpdate(snapshot=" + this.snapshot + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$VehicleGnss;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "vehicleGnss", "Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleGnss;", "<init>", "(Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleGnss;)V", "getVehicleGnss", "()Lcom/amazon/jackjack/datamodels/bunny/BunnyVehicleGnss;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VehicleGnss extends JJOutgoingMessage {
        public static final int $stable = 8;
        private final BunnyVehicleGnss vehicleGnss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VehicleGnss(BunnyVehicleGnss vehicleGnss) {
            super(Priority.NORMAL, null);
            Intrinsics.checkNotNullParameter(vehicleGnss, "vehicleGnss");
            this.vehicleGnss = vehicleGnss;
        }

        public static /* synthetic */ VehicleGnss copy$default(VehicleGnss vehicleGnss, BunnyVehicleGnss bunnyVehicleGnss, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bunnyVehicleGnss = vehicleGnss.vehicleGnss;
            }
            return vehicleGnss.copy(bunnyVehicleGnss);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BunnyVehicleGnss getVehicleGnss() {
            return this.vehicleGnss;
        }

        public final VehicleGnss copy(BunnyVehicleGnss vehicleGnss) {
            Intrinsics.checkNotNullParameter(vehicleGnss, "vehicleGnss");
            return new VehicleGnss(vehicleGnss);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VehicleGnss) && Intrinsics.areEqual(this.vehicleGnss, ((VehicleGnss) other).vehicleGnss);
        }

        public final BunnyVehicleGnss getVehicleGnss() {
            return this.vehicleGnss;
        }

        public int hashCode() {
            return this.vehicleGnss.hashCode();
        }

        public String toString() {
            return "VehicleGnss(vehicleGnss=" + this.vehicleGnss + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: JJOutgoingMessageSender.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003JS\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage$VehicleInfo;", "Lcom/amazon/rabbitjj/jackjack/JJOutgoingMessage;", "navigationState", "Lcom/amazon/rabbitjjandroid/interfaces/VehicleNavigationState;", "gearState", "Lcom/amazon/rabbitjjandroid/interfaces/VehicleGearState;", "keyfobProximityState", "Lcom/amazon/rabbitjjandroid/interfaces/VehicleKeyfobProximityState;", "vanType", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "stopId", "rabbitNavigationEventType", "Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesNavigationEventType;", "<init>", "(Lcom/amazon/rabbitjjandroid/interfaces/VehicleNavigationState;Lcom/amazon/rabbitjjandroid/interfaces/VehicleGearState;Lcom/amazon/rabbitjjandroid/interfaces/VehicleKeyfobProximityState;Ljava/lang/String;DLjava/lang/String;Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesNavigationEventType;)V", "getNavigationState", "()Lcom/amazon/rabbitjjandroid/interfaces/VehicleNavigationState;", "getGearState", "()Lcom/amazon/rabbitjjandroid/interfaces/VehicleGearState;", "getKeyfobProximityState", "()Lcom/amazon/rabbitjjandroid/interfaces/VehicleKeyfobProximityState;", "getVanType", "()Ljava/lang/String;", "getTimestamp", "()D", "getStopId", "getRabbitNavigationEventType", "()Lcom/amazon/rabbitjjandroid/interfaces/ConnectedDevicesNavigationEventType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VehicleInfo extends JJOutgoingMessage {
        public static final int $stable = 0;
        private final VehicleGearState gearState;
        private final VehicleKeyfobProximityState keyfobProximityState;
        private final VehicleNavigationState navigationState;
        private final ConnectedDevicesNavigationEventType rabbitNavigationEventType;
        private final String stopId;
        private final double timestamp;
        private final String vanType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VehicleInfo(VehicleNavigationState navigationState, VehicleGearState gearState, VehicleKeyfobProximityState keyfobProximityState, String vanType, double d2, String str, ConnectedDevicesNavigationEventType connectedDevicesNavigationEventType) {
            super(null, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(navigationState, "navigationState");
            Intrinsics.checkNotNullParameter(gearState, "gearState");
            Intrinsics.checkNotNullParameter(keyfobProximityState, "keyfobProximityState");
            Intrinsics.checkNotNullParameter(vanType, "vanType");
            this.navigationState = navigationState;
            this.gearState = gearState;
            this.keyfobProximityState = keyfobProximityState;
            this.vanType = vanType;
            this.timestamp = d2;
            this.stopId = str;
            this.rabbitNavigationEventType = connectedDevicesNavigationEventType;
        }

        public static /* synthetic */ VehicleInfo copy$default(VehicleInfo vehicleInfo, VehicleNavigationState vehicleNavigationState, VehicleGearState vehicleGearState, VehicleKeyfobProximityState vehicleKeyfobProximityState, String str, double d2, String str2, ConnectedDevicesNavigationEventType connectedDevicesNavigationEventType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleNavigationState = vehicleInfo.navigationState;
            }
            if ((i2 & 2) != 0) {
                vehicleGearState = vehicleInfo.gearState;
            }
            if ((i2 & 4) != 0) {
                vehicleKeyfobProximityState = vehicleInfo.keyfobProximityState;
            }
            if ((i2 & 8) != 0) {
                str = vehicleInfo.vanType;
            }
            if ((i2 & 16) != 0) {
                d2 = vehicleInfo.timestamp;
            }
            if ((i2 & 32) != 0) {
                str2 = vehicleInfo.stopId;
            }
            if ((i2 & 64) != 0) {
                connectedDevicesNavigationEventType = vehicleInfo.rabbitNavigationEventType;
            }
            double d3 = d2;
            VehicleKeyfobProximityState vehicleKeyfobProximityState2 = vehicleKeyfobProximityState;
            String str3 = str;
            return vehicleInfo.copy(vehicleNavigationState, vehicleGearState, vehicleKeyfobProximityState2, str3, d3, str2, connectedDevicesNavigationEventType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleNavigationState getNavigationState() {
            return this.navigationState;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VehicleGearState getGearState() {
            return this.gearState;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final VehicleKeyfobProximityState getKeyfobProximityState() {
            return this.keyfobProximityState;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getVanType() {
            return this.vanType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final ConnectedDevicesNavigationEventType getRabbitNavigationEventType() {
            return this.rabbitNavigationEventType;
        }

        public final VehicleInfo copy(VehicleNavigationState navigationState, VehicleGearState gearState, VehicleKeyfobProximityState keyfobProximityState, String vanType, double timestamp, String stopId, ConnectedDevicesNavigationEventType rabbitNavigationEventType) {
            Intrinsics.checkNotNullParameter(navigationState, "navigationState");
            Intrinsics.checkNotNullParameter(gearState, "gearState");
            Intrinsics.checkNotNullParameter(keyfobProximityState, "keyfobProximityState");
            Intrinsics.checkNotNullParameter(vanType, "vanType");
            return new VehicleInfo(navigationState, gearState, keyfobProximityState, vanType, timestamp, stopId, rabbitNavigationEventType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VehicleInfo)) {
                return false;
            }
            VehicleInfo vehicleInfo = (VehicleInfo) other;
            return this.navigationState == vehicleInfo.navigationState && this.gearState == vehicleInfo.gearState && this.keyfobProximityState == vehicleInfo.keyfobProximityState && Intrinsics.areEqual(this.vanType, vehicleInfo.vanType) && Double.compare(this.timestamp, vehicleInfo.timestamp) == 0 && Intrinsics.areEqual(this.stopId, vehicleInfo.stopId) && this.rabbitNavigationEventType == vehicleInfo.rabbitNavigationEventType;
        }

        public final VehicleGearState getGearState() {
            return this.gearState;
        }

        public final VehicleKeyfobProximityState getKeyfobProximityState() {
            return this.keyfobProximityState;
        }

        public final VehicleNavigationState getNavigationState() {
            return this.navigationState;
        }

        public final ConnectedDevicesNavigationEventType getRabbitNavigationEventType() {
            return this.rabbitNavigationEventType;
        }

        public final String getStopId() {
            return this.stopId;
        }

        public final double getTimestamp() {
            return this.timestamp;
        }

        public final String getVanType() {
            return this.vanType;
        }

        public int hashCode() {
            int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.timestamp, c$$ExternalSyntheticOutline0.m((this.keyfobProximityState.hashCode() + ((this.gearState.hashCode() + (this.navigationState.hashCode() * 31)) * 31)) * 31, 31, this.vanType), 31);
            String str = this.stopId;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            ConnectedDevicesNavigationEventType connectedDevicesNavigationEventType = this.rabbitNavigationEventType;
            return iHashCode + (connectedDevicesNavigationEventType != null ? connectedDevicesNavigationEventType.hashCode() : 0);
        }

        public String toString() {
            VehicleNavigationState vehicleNavigationState = this.navigationState;
            VehicleGearState vehicleGearState = this.gearState;
            VehicleKeyfobProximityState vehicleKeyfobProximityState = this.keyfobProximityState;
            String str = this.vanType;
            double d2 = this.timestamp;
            String str2 = this.stopId;
            ConnectedDevicesNavigationEventType connectedDevicesNavigationEventType = this.rabbitNavigationEventType;
            StringBuilder sb = new StringBuilder("VehicleInfo(navigationState=");
            sb.append(vehicleNavigationState);
            sb.append(", gearState=");
            sb.append(vehicleGearState);
            sb.append(", keyfobProximityState=");
            sb.append(vehicleKeyfobProximityState);
            sb.append(", vanType=");
            sb.append(str);
            sb.append(", timestamp=");
            ExitToAppKt$$ExternalSyntheticOutline0.m(d2, ", stopId=", str2, sb);
            sb.append(", rabbitNavigationEventType=");
            sb.append(connectedDevicesNavigationEventType);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    private JJOutgoingMessage(Priority priority) {
        this.priority = priority;
    }

    public /* synthetic */ JJOutgoingMessage(Priority priority, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Priority.HIGH : priority, null);
    }

    public /* synthetic */ JJOutgoingMessage(Priority priority, DefaultConstructorMarker defaultConstructorMarker) {
        this(priority);
    }

    public final Priority getPriority() {
        return this.priority;
    }
}
