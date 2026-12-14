package com.amazon.rabbit.android.securedelivery.performsecuredeliveryproximitycheck;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.ags.ProximityTypes;
import com.amazon.lastmile.itinerary.models.Address;
import com.amazon.lastmile.itinerary.models.WorkflowConstruct;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.customview.SecureDeliveryMedia;
import com.amazon.rabbit.android.securedelivery.performsecuredeliverystep.PerformSecureDeliveryStepActionType;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState;", "", "<init>", "()V", "InProgress", "ProximityCheckInRange", "Companion", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$InProgress;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$ProximityCheckInRange;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformSecureDeliveryProximityCheckViewState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$Companion;", "", "<init>", "()V", "initialViewState", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$InProgress;", "contract", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckContract;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InProgress initialViewState(PerformSecureDeliveryProximityCheckContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new InProgress(contract.getStopId$RabbitAndroidSecureDelivery_release(), contract.getOperationTitle$RabbitAndroidSecureDelivery_release(), contract.getOperationMessage$RabbitAndroidSecureDelivery_release(), contract.getAccessPointMedia$RabbitAndroidSecureDelivery_release(), contract.getAddressBundle$RabbitAndroidSecureDelivery_release().getAddress(), contract.getAddressBundle$RabbitAndroidSecureDelivery_release().getWorkflowConstructs(), contract.isRevampedGarageDeliveryFlow$RabbitAndroidSecureDelivery_release(), contract.getStepBody$RabbitAndroidSecureDelivery_release(), contract.getCtaType$RabbitAndroidSecureDelivery_release(), contract.getCtaLabel$RabbitAndroidSecureDelivery_release(), contract.getGarageLocationInstruction$RabbitAndroidSecureDelivery_release());
        }
    }

    /* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0010\b\u001a\u00060\tj\u0002`\n\u0012\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\r\u0010,\u001a\u00060\tj\u0002`\nHÆ\u0003J\u0013\u0010-\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\fHÆ\u0003J\t\u0010.\u001a\u00020\u0010HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008d\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\b\u0002\u0010\b\u001a\u00060\tj\u0002`\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u00104\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u000106HÖ\u0083\u0004J\n\u00107\u001a\u000208HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\b\u001a\u00060\tj\u0002`\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\u000b\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019¨\u0006:"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$InProgress;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState;", "stopId", "", "operationTitle", "operationMessage", "accessPointMedia", "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/lastmile/itinerary/models/Address;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Address;", "workflowConstructs", "", "Lcom/amazon/lastmile/itinerary/models/WorkflowConstruct;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/WorkflowConstruct;", "isRevampedGarageDeliveryFlow", "", "stepBody", "ctaType", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepActionType;", "ctaLabel", "garageLocationInstruction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;Lcom/amazon/lastmile/itinerary/models/Address;Ljava/util/List;ZLjava/lang/String;Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepActionType;Ljava/lang/String;Ljava/lang/String;)V", "getStopId", "()Ljava/lang/String;", "getOperationTitle", "getOperationMessage", "getAccessPointMedia", "()Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "getAddress", "()Lcom/amazon/lastmile/itinerary/models/Address;", "getWorkflowConstructs", "()Ljava/util/List;", "()Z", "getStepBody", "getCtaType", "()Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepActionType;", "getCtaLabel", "getGarageLocationInstruction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InProgress extends PerformSecureDeliveryProximityCheckViewState {
        private final SecureDeliveryMedia accessPointMedia;
        private final Address address;
        private final String ctaLabel;
        private final PerformSecureDeliveryStepActionType ctaType;
        private final String garageLocationInstruction;
        private final boolean isRevampedGarageDeliveryFlow;
        private final String operationMessage;
        private final String operationTitle;
        private final String stepBody;
        private final String stopId;
        private final List<WorkflowConstruct> workflowConstructs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InProgress(String stopId, String operationTitle, String operationMessage, SecureDeliveryMedia accessPointMedia, Address address, List<WorkflowConstruct> workflowConstructs, boolean z2, String str, PerformSecureDeliveryStepActionType performSecureDeliveryStepActionType, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(operationTitle, "operationTitle");
            Intrinsics.checkNotNullParameter(operationMessage, "operationMessage");
            Intrinsics.checkNotNullParameter(accessPointMedia, "accessPointMedia");
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
            this.stopId = stopId;
            this.operationTitle = operationTitle;
            this.operationMessage = operationMessage;
            this.accessPointMedia = accessPointMedia;
            this.address = address;
            this.workflowConstructs = workflowConstructs;
            this.isRevampedGarageDeliveryFlow = z2;
            this.stepBody = str;
            this.ctaType = performSecureDeliveryStepActionType;
            this.ctaLabel = str2;
            this.garageLocationInstruction = str3;
        }

        public /* synthetic */ InProgress(String str, String str2, String str3, SecureDeliveryMedia secureDeliveryMedia, Address address, List list, boolean z2, String str4, PerformSecureDeliveryStepActionType performSecureDeliveryStepActionType, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, secureDeliveryMedia, address, list, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? null : str4, (i2 & 256) != 0 ? null : performSecureDeliveryStepActionType, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? null : str6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InProgress copy$default(InProgress inProgress, String str, String str2, String str3, SecureDeliveryMedia secureDeliveryMedia, Address address, List list, boolean z2, String str4, PerformSecureDeliveryStepActionType performSecureDeliveryStepActionType, String str5, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = inProgress.stopId;
            }
            if ((i2 & 2) != 0) {
                str2 = inProgress.operationTitle;
            }
            if ((i2 & 4) != 0) {
                str3 = inProgress.operationMessage;
            }
            if ((i2 & 8) != 0) {
                secureDeliveryMedia = inProgress.accessPointMedia;
            }
            if ((i2 & 16) != 0) {
                address = inProgress.address;
            }
            if ((i2 & 32) != 0) {
                list = inProgress.workflowConstructs;
            }
            if ((i2 & 64) != 0) {
                z2 = inProgress.isRevampedGarageDeliveryFlow;
            }
            if ((i2 & 128) != 0) {
                str4 = inProgress.stepBody;
            }
            if ((i2 & 256) != 0) {
                performSecureDeliveryStepActionType = inProgress.ctaType;
            }
            if ((i2 & 512) != 0) {
                str5 = inProgress.ctaLabel;
            }
            if ((i2 & 1024) != 0) {
                str6 = inProgress.garageLocationInstruction;
            }
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            PerformSecureDeliveryStepActionType performSecureDeliveryStepActionType2 = performSecureDeliveryStepActionType;
            List list2 = list;
            boolean z3 = z2;
            Address address2 = address;
            String str10 = str3;
            return inProgress.copy(str, str2, str10, secureDeliveryMedia, address2, list2, z3, str9, performSecureDeliveryStepActionType2, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getGarageLocationInstruction() {
            return this.garageLocationInstruction;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOperationTitle() {
            return this.operationTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOperationMessage() {
            return this.operationMessage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final SecureDeliveryMedia getAccessPointMedia() {
            return this.accessPointMedia;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Address getAddress() {
            return this.address;
        }

        public final List<WorkflowConstruct> component6() {
            return this.workflowConstructs;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsRevampedGarageDeliveryFlow() {
            return this.isRevampedGarageDeliveryFlow;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getStepBody() {
            return this.stepBody;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final PerformSecureDeliveryStepActionType getCtaType() {
            return this.ctaType;
        }

        public final InProgress copy(String stopId, String operationTitle, String operationMessage, SecureDeliveryMedia accessPointMedia, Address address, List<WorkflowConstruct> workflowConstructs, boolean isRevampedGarageDeliveryFlow, String stepBody, PerformSecureDeliveryStepActionType ctaType, String ctaLabel, String garageLocationInstruction) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(operationTitle, "operationTitle");
            Intrinsics.checkNotNullParameter(operationMessage, "operationMessage");
            Intrinsics.checkNotNullParameter(accessPointMedia, "accessPointMedia");
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
            return new InProgress(stopId, operationTitle, operationMessage, accessPointMedia, address, workflowConstructs, isRevampedGarageDeliveryFlow, stepBody, ctaType, ctaLabel, garageLocationInstruction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) other;
            return Intrinsics.areEqual(this.stopId, inProgress.stopId) && Intrinsics.areEqual(this.operationTitle, inProgress.operationTitle) && Intrinsics.areEqual(this.operationMessage, inProgress.operationMessage) && Intrinsics.areEqual(this.accessPointMedia, inProgress.accessPointMedia) && Intrinsics.areEqual(this.address, inProgress.address) && Intrinsics.areEqual(this.workflowConstructs, inProgress.workflowConstructs) && this.isRevampedGarageDeliveryFlow == inProgress.isRevampedGarageDeliveryFlow && Intrinsics.areEqual(this.stepBody, inProgress.stepBody) && this.ctaType == inProgress.ctaType && Intrinsics.areEqual(this.ctaLabel, inProgress.ctaLabel) && Intrinsics.areEqual(this.garageLocationInstruction, inProgress.garageLocationInstruction);
        }

        public final SecureDeliveryMedia getAccessPointMedia() {
            return this.accessPointMedia;
        }

        public final Address getAddress() {
            return this.address;
        }

        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        public final PerformSecureDeliveryStepActionType getCtaType() {
            return this.ctaType;
        }

        public final String getGarageLocationInstruction() {
            return this.garageLocationInstruction;
        }

        public final String getOperationMessage() {
            return this.operationMessage;
        }

        public final String getOperationTitle() {
            return this.operationTitle;
        }

        public final String getStepBody() {
            return this.stepBody;
        }

        public final String getStopId() {
            return this.stopId;
        }

        public final List<WorkflowConstruct> getWorkflowConstructs() {
            return this.workflowConstructs;
        }

        public int hashCode() {
            int iM = J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.address.hashCode() + ((this.accessPointMedia.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.operationTitle), 31, this.operationMessage)) * 31)) * 31, 31, this.workflowConstructs), 31, this.isRevampedGarageDeliveryFlow);
            String str = this.stepBody;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            PerformSecureDeliveryStepActionType performSecureDeliveryStepActionType = this.ctaType;
            int iHashCode2 = (iHashCode + (performSecureDeliveryStepActionType == null ? 0 : performSecureDeliveryStepActionType.hashCode())) * 31;
            String str2 = this.ctaLabel;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.garageLocationInstruction;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public final boolean isRevampedGarageDeliveryFlow() {
            return this.isRevampedGarageDeliveryFlow;
        }

        public String toString() {
            String str = this.stopId;
            String str2 = this.operationTitle;
            String str3 = this.operationMessage;
            SecureDeliveryMedia secureDeliveryMedia = this.accessPointMedia;
            Address address = this.address;
            List<WorkflowConstruct> list = this.workflowConstructs;
            boolean z2 = this.isRevampedGarageDeliveryFlow;
            String str4 = this.stepBody;
            PerformSecureDeliveryStepActionType performSecureDeliveryStepActionType = this.ctaType;
            String str5 = this.ctaLabel;
            String str6 = this.garageLocationInstruction;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("InProgress(stopId=", str, ", operationTitle=", str2, ", operationMessage=");
            sbM.append(str3);
            sbM.append(", accessPointMedia=");
            sbM.append(secureDeliveryMedia);
            sbM.append(", address=");
            sbM.append(address);
            sbM.append(", workflowConstructs=");
            sbM.append(list);
            sbM.append(", isRevampedGarageDeliveryFlow=");
            CanvasKt$$ExternalSyntheticOutline0.m(", stepBody=", str4, ", ctaType=", sbM, z2);
            sbM.append(performSecureDeliveryStepActionType);
            sbM.append(", ctaLabel=");
            sbM.append(str5);
            sbM.append(", garageLocationInstruction=");
            return G$$ExternalSyntheticOutline0.m(sbM, str6, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PerformSecureDeliveryProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$ProximityCheckInRange;", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState;", "proximityType", "Lcom/amazon/ags/ProximityTypes;", "inProgress", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$InProgress;", "completed", "", "<init>", "(Lcom/amazon/ags/ProximityTypes;Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$InProgress;Z)V", "getProximityType", "()Lcom/amazon/ags/ProximityTypes;", "getInProgress", "()Lcom/amazon/rabbit/android/securedelivery/performsecuredeliveryproximitycheck/PerformSecureDeliveryProximityCheckViewState$InProgress;", "getCompleted", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProximityCheckInRange extends PerformSecureDeliveryProximityCheckViewState {
        private final boolean completed;
        private final InProgress inProgress;
        private final ProximityTypes proximityType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProximityCheckInRange(ProximityTypes proximityType, InProgress inProgress, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(proximityType, "proximityType");
            Intrinsics.checkNotNullParameter(inProgress, "inProgress");
            this.proximityType = proximityType;
            this.inProgress = inProgress;
            this.completed = z2;
        }

        public /* synthetic */ ProximityCheckInRange(ProximityTypes proximityTypes, InProgress inProgress, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(proximityTypes, inProgress, (i2 & 4) != 0 ? false : z2);
        }

        public static /* synthetic */ ProximityCheckInRange copy$default(ProximityCheckInRange proximityCheckInRange, ProximityTypes proximityTypes, InProgress inProgress, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                proximityTypes = proximityCheckInRange.proximityType;
            }
            if ((i2 & 2) != 0) {
                inProgress = proximityCheckInRange.inProgress;
            }
            if ((i2 & 4) != 0) {
                z2 = proximityCheckInRange.completed;
            }
            return proximityCheckInRange.copy(proximityTypes, inProgress, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProximityTypes getProximityType() {
            return this.proximityType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final InProgress getInProgress() {
            return this.inProgress;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getCompleted() {
            return this.completed;
        }

        public final ProximityCheckInRange copy(ProximityTypes proximityType, InProgress inProgress, boolean completed) {
            Intrinsics.checkNotNullParameter(proximityType, "proximityType");
            Intrinsics.checkNotNullParameter(inProgress, "inProgress");
            return new ProximityCheckInRange(proximityType, inProgress, completed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProximityCheckInRange)) {
                return false;
            }
            ProximityCheckInRange proximityCheckInRange = (ProximityCheckInRange) other;
            return this.proximityType == proximityCheckInRange.proximityType && Intrinsics.areEqual(this.inProgress, proximityCheckInRange.inProgress) && this.completed == proximityCheckInRange.completed;
        }

        public final boolean getCompleted() {
            return this.completed;
        }

        public final InProgress getInProgress() {
            return this.inProgress;
        }

        public final ProximityTypes getProximityType() {
            return this.proximityType;
        }

        public int hashCode() {
            return Boolean.hashCode(this.completed) + ((this.inProgress.hashCode() + (this.proximityType.hashCode() * 31)) * 31);
        }

        public String toString() {
            ProximityTypes proximityTypes = this.proximityType;
            InProgress inProgress = this.inProgress;
            boolean z2 = this.completed;
            StringBuilder sb = new StringBuilder("ProximityCheckInRange(proximityType=");
            sb.append(proximityTypes);
            sb.append(", inProgress=");
            sb.append(inProgress);
            sb.append(", completed=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private PerformSecureDeliveryProximityCheckViewState() {
    }

    public /* synthetic */ PerformSecureDeliveryProximityCheckViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
