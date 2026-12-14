package com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.lastmile.itinerary.models.bundles.StopBundle;
import com.amazon.lastmile.itinerary.models.bundles.SubstopBundle;
import com.amazon.rabbit.android.accessinformation.api.model.AccessPointStatusActionSource;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.FollowTurnByTurn;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdatePreCheckStatusContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0002\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/updateprecheckstatus/UpdatePreCheckStatusContract;", "", "<init>", "()V", "actionSource", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatusActionSource;", "getActionSource", "()Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatusActionSource;", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "", "getSubstopIds", "()Ljava/util/List;", "stopId", "getStopId", "()Ljava/lang/String;", "stopAddressHasSecureAccess", "", "getStopAddressHasSecureAccess", "()Z", "destinationType", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "getDestinationType", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, "FromStopBundle", "Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/updateprecheckstatus/UpdatePreCheckStatusContract$Default;", "Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/updateprecheckstatus/UpdatePreCheckStatusContract$FromStopBundle;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UpdatePreCheckStatusContract {

    /* JADX INFO: compiled from: UpdatePreCheckStatusContract.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0006HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/updateprecheckstatus/UpdatePreCheckStatusContract$Default;", "Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/updateprecheckstatus/UpdatePreCheckStatusContract;", "actionSource", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatusActionSource;", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "", "stopId", "stopAddressHasSecureAccess", "", "destinationType", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatusActionSource;Ljava/util/List;Ljava/lang/String;ZLcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;)V", "getActionSource", "()Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatusActionSource;", "getSubstopIds", "()Ljava/util/List;", "getStopId", "()Ljava/lang/String;", "getStopAddressHasSecureAccess", "()Z", "getDestinationType", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Default extends UpdatePreCheckStatusContract {
        private final AccessPointStatusActionSource actionSource;
        private final FollowTurnByTurn.DestinationType destinationType;
        private final boolean stopAddressHasSecureAccess;
        private final String stopId;
        private final List<String> substopIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Default(AccessPointStatusActionSource actionSource, List<String> substopIds, String stopId, boolean z2, FollowTurnByTurn.DestinationType destinationType) {
            super(null);
            Intrinsics.checkNotNullParameter(actionSource, "actionSource");
            Intrinsics.checkNotNullParameter(substopIds, "substopIds");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(destinationType, "destinationType");
            this.actionSource = actionSource;
            this.substopIds = substopIds;
            this.stopId = stopId;
            this.stopAddressHasSecureAccess = z2;
            this.destinationType = destinationType;
        }

        public /* synthetic */ Default(AccessPointStatusActionSource accessPointStatusActionSource, List list, String str, boolean z2, FollowTurnByTurn.DestinationType destinationType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(accessPointStatusActionSource, list, str, (i2 & 8) != 0 ? true : z2, (i2 & 16) != 0 ? FollowTurnByTurn.DestinationType.DELIVERY : destinationType);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Default copy$default(Default r0, AccessPointStatusActionSource accessPointStatusActionSource, List list, String str, boolean z2, FollowTurnByTurn.DestinationType destinationType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                accessPointStatusActionSource = r0.actionSource;
            }
            if ((i2 & 2) != 0) {
                list = r0.substopIds;
            }
            if ((i2 & 4) != 0) {
                str = r0.stopId;
            }
            if ((i2 & 8) != 0) {
                z2 = r0.stopAddressHasSecureAccess;
            }
            if ((i2 & 16) != 0) {
                destinationType = r0.destinationType;
            }
            FollowTurnByTurn.DestinationType destinationType2 = destinationType;
            String str2 = str;
            return r0.copy(accessPointStatusActionSource, list, str2, z2, destinationType2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessPointStatusActionSource getActionSource() {
            return this.actionSource;
        }

        public final List<String> component2() {
            return this.substopIds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getStopAddressHasSecureAccess() {
            return this.stopAddressHasSecureAccess;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final FollowTurnByTurn.DestinationType getDestinationType() {
            return this.destinationType;
        }

        public final Default copy(AccessPointStatusActionSource actionSource, List<String> substopIds, String stopId, boolean stopAddressHasSecureAccess, FollowTurnByTurn.DestinationType destinationType) {
            Intrinsics.checkNotNullParameter(actionSource, "actionSource");
            Intrinsics.checkNotNullParameter(substopIds, "substopIds");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(destinationType, "destinationType");
            return new Default(actionSource, substopIds, stopId, stopAddressHasSecureAccess, destinationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Default)) {
                return false;
            }
            Default r5 = (Default) other;
            return this.actionSource == r5.actionSource && Intrinsics.areEqual(this.substopIds, r5.substopIds) && Intrinsics.areEqual(this.stopId, r5.stopId) && this.stopAddressHasSecureAccess == r5.stopAddressHasSecureAccess && this.destinationType == r5.destinationType;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public AccessPointStatusActionSource getActionSource() {
            return this.actionSource;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public FollowTurnByTurn.DestinationType getDestinationType() {
            return this.destinationType;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public boolean getStopAddressHasSecureAccess() {
            return this.stopAddressHasSecureAccess;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public String getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public List<String> getSubstopIds() {
            return this.substopIds;
        }

        public int hashCode() {
            return this.destinationType.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.actionSource.hashCode() * 31, 31, this.substopIds), 31, this.stopId), 31, this.stopAddressHasSecureAccess);
        }

        public String toString() {
            AccessPointStatusActionSource accessPointStatusActionSource = this.actionSource;
            List<String> list = this.substopIds;
            String str = this.stopId;
            boolean z2 = this.stopAddressHasSecureAccess;
            FollowTurnByTurn.DestinationType destinationType = this.destinationType;
            StringBuilder sb = new StringBuilder("Default(actionSource=");
            sb.append(accessPointStatusActionSource);
            sb.append(", substopIds=");
            sb.append(list);
            sb.append(", stopId=");
            Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str, ", stopAddressHasSecureAccess=", ", destinationType=", sb, z2);
            sb.append(destinationType);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: UpdatePreCheckStatusContract.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u001c\u001a\u00060\u0003j\u0002`\u0004HÂ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÂ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J+\u0010\u001f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0013HÖ\u0081\u0004R\u0012\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/updateprecheckstatus/UpdatePreCheckStatusContract$FromStopBundle;", "Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/updateprecheckstatus/UpdatePreCheckStatusContract;", "stopBundle", "Lcom/amazon/lastmile/itinerary/models/bundles/StopBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/StopBundle;", "isTurnByTurnSkipped", "", "destinationType", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/bundles/StopBundle;ZLcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;)V", "getDestinationType", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "actionSource", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatusActionSource;", "getActionSource", "()Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointStatusActionSource;", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "", "getSubstopIds", "()Ljava/util/List;", "stopId", "getStopId", "()Ljava/lang/String;", "stopAddressHasSecureAccess", "getStopAddressHasSecureAccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FromStopBundle extends UpdatePreCheckStatusContract {
        private final AccessPointStatusActionSource actionSource;
        private final FollowTurnByTurn.DestinationType destinationType;
        private final boolean isTurnByTurnSkipped;
        private final boolean stopAddressHasSecureAccess;
        private final StopBundle stopBundle;
        private final String stopId;
        private final List<String> substopIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FromStopBundle(StopBundle stopBundle, boolean z2, FollowTurnByTurn.DestinationType destinationType) {
            super(null);
            Intrinsics.checkNotNullParameter(stopBundle, "stopBundle");
            Intrinsics.checkNotNullParameter(destinationType, "destinationType");
            this.stopBundle = stopBundle;
            this.isTurnByTurnSkipped = z2;
            this.destinationType = destinationType;
            this.actionSource = z2 ? AccessPointStatusActionSource.GPS_OVERRIDE : AccessPointStatusActionSource.DRIVER_PARKED;
            List<SubstopBundle> substopBundles = stopBundle.getSubstopBundles();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(substopBundles, 10));
            Iterator<T> it = substopBundles.iterator();
            while (it.hasNext()) {
                arrayList.add(((SubstopBundle) it.next()).getSubstop().getId());
            }
            this.substopIds = arrayList;
            this.stopId = this.stopBundle.getStop().getId();
            this.stopAddressHasSecureAccess = this.stopBundle.getAddressBundle().getAddress().getHasSecureAccess();
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final StopBundle getStopBundle() {
            return this.stopBundle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final boolean getIsTurnByTurnSkipped() {
            return this.isTurnByTurnSkipped;
        }

        public static /* synthetic */ FromStopBundle copy$default(FromStopBundle fromStopBundle, StopBundle stopBundle, boolean z2, FollowTurnByTurn.DestinationType destinationType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stopBundle = fromStopBundle.stopBundle;
            }
            if ((i2 & 2) != 0) {
                z2 = fromStopBundle.isTurnByTurnSkipped;
            }
            if ((i2 & 4) != 0) {
                destinationType = fromStopBundle.destinationType;
            }
            return fromStopBundle.copy(stopBundle, z2, destinationType);
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final FollowTurnByTurn.DestinationType getDestinationType() {
            return this.destinationType;
        }

        public final FromStopBundle copy(StopBundle stopBundle, boolean isTurnByTurnSkipped, FollowTurnByTurn.DestinationType destinationType) {
            Intrinsics.checkNotNullParameter(stopBundle, "stopBundle");
            Intrinsics.checkNotNullParameter(destinationType, "destinationType");
            return new FromStopBundle(stopBundle, isTurnByTurnSkipped, destinationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FromStopBundle)) {
                return false;
            }
            FromStopBundle fromStopBundle = (FromStopBundle) other;
            return Intrinsics.areEqual(this.stopBundle, fromStopBundle.stopBundle) && this.isTurnByTurnSkipped == fromStopBundle.isTurnByTurnSkipped && this.destinationType == fromStopBundle.destinationType;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public AccessPointStatusActionSource getActionSource() {
            return this.actionSource;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public FollowTurnByTurn.DestinationType getDestinationType() {
            return this.destinationType;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public boolean getStopAddressHasSecureAccess() {
            return this.stopAddressHasSecureAccess;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public String getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.deviceprecheck.updateprecheckstatus.UpdatePreCheckStatusContract
        public List<String> getSubstopIds() {
            return this.substopIds;
        }

        public int hashCode() {
            return this.destinationType.hashCode() + J$$ExternalSyntheticOutline0.m(this.stopBundle.hashCode() * 31, 31, this.isTurnByTurnSkipped);
        }

        public String toString() {
            return "FromStopBundle(stopBundle=" + this.stopBundle + ", isTurnByTurnSkipped=" + this.isTurnByTurnSkipped + ", destinationType=" + this.destinationType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private UpdatePreCheckStatusContract() {
    }

    public /* synthetic */ UpdatePreCheckStatusContract(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract AccessPointStatusActionSource getActionSource();

    public abstract FollowTurnByTurn.DestinationType getDestinationType();

    public abstract boolean getStopAddressHasSecureAccess();

    public abstract String getStopId();

    public abstract List<String> getSubstopIds();
}
