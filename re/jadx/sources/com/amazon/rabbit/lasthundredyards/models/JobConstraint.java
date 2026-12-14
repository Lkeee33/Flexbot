package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.cosmos.SecureDeliverySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:$\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001$()*+,-./0123456789:;<=>?@ABCDEFGHIJK¨\u0006L"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "", "<init>", "()V", "PhotoEligible", "RequireAttendant", "NoAttendantRequired", "DoNotDisturb", "VerifyAge", "CollectCash", "VerifyOtp", "GetSignature", "Bulk", "NoScanRequired", "RemovePackaging", "RequireInvoiceReconciliation", "PartialReject", "FullServiceModel", "Waypoint", "PickupToStartWork", "LabelAssociation", "ExtraHaulPickup", "VerifyBagId", "SuppressItemRejectOptions", "QuestionVerification", "Restock", "Audit", "HasAccessibilityNeeds", "DeliverToLocker", "DeliverToStore", "DeliverToNonAmazonLocker", "DeliverToPickupPoint", "DeliverToDdu", SecureDeliverySyncManager.SECURE_DELIVERY_SYNC, "SecureDeliveryEligible", "SecureDeliveryVehicle", "OpenBoxDelivery", "BottleDeposit", "ValueCommensurateEligible", "RequireRecipientName", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$Audit;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$BottleDeposit;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$Bulk;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$CollectCash;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToDdu;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToLocker;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToNonAmazonLocker;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToPickupPoint;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToStore;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DoNotDisturb;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$ExtraHaulPickup;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$FullServiceModel;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$GetSignature;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$HasAccessibilityNeeds;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$LabelAssociation;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$NoAttendantRequired;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$NoScanRequired;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$OpenBoxDelivery;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$PartialReject;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$PhotoEligible;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$PickupToStartWork;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$QuestionVerification;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$RemovePackaging;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$RequireAttendant;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$RequireInvoiceReconciliation;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$RequireRecipientName;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$Restock;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$SecureDelivery;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$SecureDeliveryEligible;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$SecureDeliveryVehicle;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$SuppressItemRejectOptions;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$ValueCommensurateEligible;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$VerifyAge;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$VerifyBagId;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$VerifyOtp;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$Waypoint;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class JobConstraint {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$Audit;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Audit extends JobConstraint {
        public static final Audit INSTANCE = new Audit();

        private Audit() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$BottleDeposit;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BottleDeposit extends JobConstraint {
        public static final BottleDeposit INSTANCE = new BottleDeposit();

        private BottleDeposit() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$Bulk;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Bulk extends JobConstraint {
        public static final Bulk INSTANCE = new Bulk();

        private Bulk() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$CollectCash;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CollectCash extends JobConstraint {
        public static final CollectCash INSTANCE = new CollectCash();

        private CollectCash() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToDdu;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliverToDdu extends JobConstraint {
        public static final DeliverToDdu INSTANCE = new DeliverToDdu();

        private DeliverToDdu() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToLocker;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliverToLocker extends JobConstraint {
        public static final DeliverToLocker INSTANCE = new DeliverToLocker();

        private DeliverToLocker() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToNonAmazonLocker;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliverToNonAmazonLocker extends JobConstraint {
        public static final DeliverToNonAmazonLocker INSTANCE = new DeliverToNonAmazonLocker();

        private DeliverToNonAmazonLocker() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToPickupPoint;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliverToPickupPoint extends JobConstraint {
        public static final DeliverToPickupPoint INSTANCE = new DeliverToPickupPoint();

        private DeliverToPickupPoint() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DeliverToStore;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeliverToStore extends JobConstraint {
        public static final DeliverToStore INSTANCE = new DeliverToStore();

        private DeliverToStore() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$DoNotDisturb;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DoNotDisturb extends JobConstraint {
        public static final DoNotDisturb INSTANCE = new DoNotDisturb();

        private DoNotDisturb() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$ExtraHaulPickup;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExtraHaulPickup extends JobConstraint {
        public static final ExtraHaulPickup INSTANCE = new ExtraHaulPickup();

        private ExtraHaulPickup() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$FullServiceModel;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FullServiceModel extends JobConstraint {
        public static final FullServiceModel INSTANCE = new FullServiceModel();

        private FullServiceModel() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$GetSignature;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetSignature extends JobConstraint {
        public static final GetSignature INSTANCE = new GetSignature();

        private GetSignature() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$HasAccessibilityNeeds;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "requirements", "", "Lcom/amazon/rabbit/lasthundredyards/models/AccessibilityNeeds;", "<init>", "(Ljava/util/List;)V", "getRequirements", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HasAccessibilityNeeds extends JobConstraint {
        private final List<AccessibilityNeeds> requirements;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HasAccessibilityNeeds(List<? extends AccessibilityNeeds> requirements) {
            super(null);
            Intrinsics.checkNotNullParameter(requirements, "requirements");
            this.requirements = requirements;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HasAccessibilityNeeds copy$default(HasAccessibilityNeeds hasAccessibilityNeeds, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = hasAccessibilityNeeds.requirements;
            }
            return hasAccessibilityNeeds.copy(list);
        }

        public final List<AccessibilityNeeds> component1() {
            return this.requirements;
        }

        public final HasAccessibilityNeeds copy(List<? extends AccessibilityNeeds> requirements) {
            Intrinsics.checkNotNullParameter(requirements, "requirements");
            return new HasAccessibilityNeeds(requirements);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HasAccessibilityNeeds) && Intrinsics.areEqual(this.requirements, ((HasAccessibilityNeeds) other).requirements);
        }

        public final List<AccessibilityNeeds> getRequirements() {
            return this.requirements;
        }

        public int hashCode() {
            return this.requirements.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("HasAccessibilityNeeds(requirements=", CrashDetailKeys.CLOSED_PARENTHESIS, this.requirements);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$LabelAssociation;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LabelAssociation extends JobConstraint {
        public static final LabelAssociation INSTANCE = new LabelAssociation();

        private LabelAssociation() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$NoAttendantRequired;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoAttendantRequired extends JobConstraint {
        public static final NoAttendantRequired INSTANCE = new NoAttendantRequired();

        private NoAttendantRequired() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$NoScanRequired;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoScanRequired extends JobConstraint {
        public static final NoScanRequired INSTANCE = new NoScanRequired();

        private NoScanRequired() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$OpenBoxDelivery;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OpenBoxDelivery extends JobConstraint {
        public static final OpenBoxDelivery INSTANCE = new OpenBoxDelivery();

        private OpenBoxDelivery() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$PartialReject;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PartialReject extends JobConstraint {
        public static final PartialReject INSTANCE = new PartialReject();

        private PartialReject() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$PhotoEligible;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PhotoEligible extends JobConstraint {
        public static final PhotoEligible INSTANCE = new PhotoEligible();

        private PhotoEligible() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$PickupToStartWork;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PickupToStartWork extends JobConstraint {
        public static final PickupToStartWork INSTANCE = new PickupToStartWork();

        private PickupToStartWork() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$QuestionVerification;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class QuestionVerification extends JobConstraint {
        public static final QuestionVerification INSTANCE = new QuestionVerification();

        private QuestionVerification() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$RemovePackaging;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RemovePackaging extends JobConstraint {
        public static final RemovePackaging INSTANCE = new RemovePackaging();

        private RemovePackaging() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$RequireAttendant;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RequireAttendant extends JobConstraint {
        public static final RequireAttendant INSTANCE = new RequireAttendant();

        private RequireAttendant() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$RequireInvoiceReconciliation;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RequireInvoiceReconciliation extends JobConstraint {
        public static final RequireInvoiceReconciliation INSTANCE = new RequireInvoiceReconciliation();

        private RequireInvoiceReconciliation() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$RequireRecipientName;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RequireRecipientName extends JobConstraint {
        public static final RequireRecipientName INSTANCE = new RequireRecipientName();

        private RequireRecipientName() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$Restock;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Restock extends JobConstraint {
        public static final Restock INSTANCE = new Restock();

        private Restock() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$SecureDelivery;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecureDelivery extends JobConstraint {
        public static final SecureDelivery INSTANCE = new SecureDelivery();

        private SecureDelivery() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$SecureDeliveryEligible;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecureDeliveryEligible extends JobConstraint {
        public static final SecureDeliveryEligible INSTANCE = new SecureDeliveryEligible();

        private SecureDeliveryEligible() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$SecureDeliveryVehicle;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecureDeliveryVehicle extends JobConstraint {
        public static final SecureDeliveryVehicle INSTANCE = new SecureDeliveryVehicle();

        private SecureDeliveryVehicle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$SuppressItemRejectOptions;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SuppressItemRejectOptions extends JobConstraint {
        public static final SuppressItemRejectOptions INSTANCE = new SuppressItemRejectOptions();

        private SuppressItemRejectOptions() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$ValueCommensurateEligible;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ValueCommensurateEligible extends JobConstraint {
        public static final ValueCommensurateEligible INSTANCE = new ValueCommensurateEligible();

        private ValueCommensurateEligible() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$VerifyAge;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "minAgeRequired", "", "bornBeforeDate", "", "<init>", "(ILjava/lang/String;)V", "getMinAgeRequired", "()I", "getBornBeforeDate", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VerifyAge extends JobConstraint {
        private final String bornBeforeDate;
        private final int minAgeRequired;

        /* JADX WARN: Multi-variable type inference failed */
        public VerifyAge(int i2) {
            this(i2, null, 2, 0 == true ? 1 : 0);
        }

        public VerifyAge(int i2, String str) {
            super(null);
            this.minAgeRequired = i2;
            this.bornBeforeDate = str;
        }

        public /* synthetic */ VerifyAge(int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, (i3 & 2) != 0 ? null : str);
        }

        public static /* synthetic */ VerifyAge copy$default(VerifyAge verifyAge, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = verifyAge.minAgeRequired;
            }
            if ((i3 & 2) != 0) {
                str = verifyAge.bornBeforeDate;
            }
            return verifyAge.copy(i2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMinAgeRequired() {
            return this.minAgeRequired;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBornBeforeDate() {
            return this.bornBeforeDate;
        }

        public final VerifyAge copy(int minAgeRequired, String bornBeforeDate) {
            return new VerifyAge(minAgeRequired, bornBeforeDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifyAge)) {
                return false;
            }
            VerifyAge verifyAge = (VerifyAge) other;
            return this.minAgeRequired == verifyAge.minAgeRequired && Intrinsics.areEqual(this.bornBeforeDate, verifyAge.bornBeforeDate);
        }

        public final String getBornBeforeDate() {
            return this.bornBeforeDate;
        }

        public final int getMinAgeRequired() {
            return this.minAgeRequired;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.minAgeRequired) * 31;
            String str = this.bornBeforeDate;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return ReactNativeHost$$ExternalSyntheticLambda0.m(this.minAgeRequired, "VerifyAge(minAgeRequired=", ", bornBeforeDate=", this.bornBeforeDate, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$VerifyBagId;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VerifyBagId extends JobConstraint {
        public static final VerifyBagId INSTANCE = new VerifyBagId();

        private VerifyBagId() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$VerifyOtp;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VerifyOtp extends JobConstraint {
        public static final VerifyOtp INSTANCE = new VerifyOtp();

        private VerifyOtp() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint$Waypoint;", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Waypoint extends JobConstraint {
        public static final Waypoint INSTANCE = new Waypoint();

        private Waypoint() {
            super(null);
        }
    }

    private JobConstraint() {
    }

    public /* synthetic */ JobConstraint(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
