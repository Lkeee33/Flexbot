package com.amazon.rabbit.android.onroad.core.stops.grouping;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NotSameType' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: GroupabilityResult.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/stops/grouping/GroupabilityResult;", "", "isGroupable", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "Groupable", "ExceedingDistance", "NotSameCategory", "NotSameType", "LockerDelivery", "NonAmazonLockerDelivery", "PartialRejectDelivery", "Divert", "StoreDelivery", "HubAnchorDelivery", "CashOnDelivery", "RobotDelivery", "Availability", "Nonscannable", "StopWindow", "CodOnDifferentAddress", "HasSecureDeliveryInstruction", "PINVerifiedDelivery", "WayfindingExperience", "HasCommonPlaceSubstop", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GroupabilityResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GroupabilityResult[] $VALUES;
    public static final GroupabilityResult CashOnDelivery;
    public static final GroupabilityResult NotSameType;
    public static final GroupabilityResult PINVerifiedDelivery;
    private final boolean isGroupable;
    public static final GroupabilityResult Groupable = new GroupabilityResult("Groupable", 0, true);
    public static final GroupabilityResult ExceedingDistance = new GroupabilityResult("ExceedingDistance", 1, false, 1, null);
    public static final GroupabilityResult NotSameCategory = new GroupabilityResult("NotSameCategory", 2, false, 1, null);
    public static final GroupabilityResult LockerDelivery = new GroupabilityResult("LockerDelivery", 4, false, 1, null);
    public static final GroupabilityResult NonAmazonLockerDelivery = new GroupabilityResult("NonAmazonLockerDelivery", 5, false, 1, null);
    public static final GroupabilityResult PartialRejectDelivery = new GroupabilityResult("PartialRejectDelivery", 6, false, 1, null);
    public static final GroupabilityResult Divert = new GroupabilityResult("Divert", 7, false, 1, null);
    public static final GroupabilityResult StoreDelivery = new GroupabilityResult("StoreDelivery", 8, false, 1, null);
    public static final GroupabilityResult HubAnchorDelivery = new GroupabilityResult("HubAnchorDelivery", 9, false, 1, null);
    public static final GroupabilityResult RobotDelivery = new GroupabilityResult("RobotDelivery", 11, false, 1, null);
    public static final GroupabilityResult Availability = new GroupabilityResult("Availability", 12, false, 1, null);
    public static final GroupabilityResult Nonscannable = new GroupabilityResult("Nonscannable", 13, false, 1, null);
    public static final GroupabilityResult StopWindow = new GroupabilityResult("StopWindow", 14, false, 1, null);
    public static final GroupabilityResult CodOnDifferentAddress = new GroupabilityResult("CodOnDifferentAddress", 15, false, 1, null);
    public static final GroupabilityResult HasSecureDeliveryInstruction = new GroupabilityResult("HasSecureDeliveryInstruction", 16, false, 1, null);
    public static final GroupabilityResult WayfindingExperience = new GroupabilityResult("WayfindingExperience", 18, false, 1, null);
    public static final GroupabilityResult HasCommonPlaceSubstop = new GroupabilityResult("HasCommonPlaceSubstop", 19, false, 1, null);

    private static final /* synthetic */ GroupabilityResult[] $values() {
        return new GroupabilityResult[]{Groupable, ExceedingDistance, NotSameCategory, NotSameType, LockerDelivery, NonAmazonLockerDelivery, PartialRejectDelivery, Divert, StoreDelivery, HubAnchorDelivery, CashOnDelivery, RobotDelivery, Availability, Nonscannable, StopWindow, CodOnDifferentAddress, HasSecureDeliveryInstruction, PINVerifiedDelivery, WayfindingExperience, HasCommonPlaceSubstop};
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        NotSameType = new GroupabilityResult("NotSameType", 3, false, 1, defaultConstructorMarker);
        CashOnDelivery = new GroupabilityResult("CashOnDelivery", 10, false, 1, defaultConstructorMarker);
        PINVerifiedDelivery = new GroupabilityResult("PINVerifiedDelivery", 17, false, 1, defaultConstructorMarker);
        GroupabilityResult[] groupabilityResultArr$values = $values();
        $VALUES = groupabilityResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(groupabilityResultArr$values);
    }

    private GroupabilityResult(String str, int i2, boolean z2) {
        super(str, i2);
        this.isGroupable = z2;
    }

    public /* synthetic */ GroupabilityResult(String str, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, (i3 & 1) != 0 ? false : z2);
    }

    public static EnumEntries<GroupabilityResult> getEntries() {
        return $ENTRIES;
    }

    public static GroupabilityResult valueOf(String str) {
        return (GroupabilityResult) Enum.valueOf(GroupabilityResult.class, str);
    }

    public static GroupabilityResult[] values() {
        return (GroupabilityResult[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: isGroupable, reason: from getter */
    public final boolean getIsGroupable() {
        return this.isGroupable;
    }
}
