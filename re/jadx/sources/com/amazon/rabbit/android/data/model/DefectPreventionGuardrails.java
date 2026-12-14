package com.amazon.rabbit.android.data.model;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefectPreventionGuardrails.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\u0014\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/data/model/DefectPreventionGuardrails;", "", "stopId", "", "trId", "addressId", EnrichmentsDaoConstants.COL_PREVENT_SIMULTANEOUS_DELIVERY, "", "simultaneousDeliveryDNRRiskPresent", "simultaneousDeliveryUnsupportedPropertyTypeRiskPresent", EnrichmentsDaoConstants.COL_REQUIRE_SIGNATURE, EnrichmentsDaoConstants.COL_CHANGE_DELIVERY_LOCATION_TO_LOCKER, EnrichmentsDaoConstants.COL_SHOW_DRIVER_NOTIFICATION_OF_RISK_DELIVERY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZ)V", "getStopId", "()Ljava/lang/String;", "getTrId", "getAddressId", "getPreventSimultaneousDelivery", "()Z", "getSimultaneousDeliveryDNRRiskPresent", "getSimultaneousDeliveryUnsupportedPropertyTypeRiskPresent", "getRequireSignature", "getChangeDeliveryLocationToLocker", "getShowDriverNotificationOfRiskyDelivery", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DefectPreventionGuardrails {
    private final String addressId;
    private final boolean changeDeliveryLocationToLocker;
    private final boolean preventSimultaneousDelivery;
    private final boolean requireSignature;
    private final boolean showDriverNotificationOfRiskyDelivery;
    private final boolean simultaneousDeliveryDNRRiskPresent;
    private final boolean simultaneousDeliveryUnsupportedPropertyTypeRiskPresent;
    private final String stopId;
    private final String trId;

    public DefectPreventionGuardrails(String stopId, String trId, String addressId, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this.stopId = stopId;
        this.trId = trId;
        this.addressId = addressId;
        this.preventSimultaneousDelivery = z2;
        this.simultaneousDeliveryDNRRiskPresent = z3;
        this.simultaneousDeliveryUnsupportedPropertyTypeRiskPresent = z4;
        this.requireSignature = z5;
        this.changeDeliveryLocationToLocker = z6;
        this.showDriverNotificationOfRiskyDelivery = z7;
    }

    public /* synthetic */ DefectPreventionGuardrails(String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z2, (i2 & 16) != 0 ? true : z3, (i2 & 32) != 0 ? true : z4, z5, z6, z7);
    }

    public static /* synthetic */ DefectPreventionGuardrails copy$default(DefectPreventionGuardrails defectPreventionGuardrails, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = defectPreventionGuardrails.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = defectPreventionGuardrails.trId;
        }
        if ((i2 & 4) != 0) {
            str3 = defectPreventionGuardrails.addressId;
        }
        if ((i2 & 8) != 0) {
            z2 = defectPreventionGuardrails.preventSimultaneousDelivery;
        }
        if ((i2 & 16) != 0) {
            z3 = defectPreventionGuardrails.simultaneousDeliveryDNRRiskPresent;
        }
        if ((i2 & 32) != 0) {
            z4 = defectPreventionGuardrails.simultaneousDeliveryUnsupportedPropertyTypeRiskPresent;
        }
        if ((i2 & 64) != 0) {
            z5 = defectPreventionGuardrails.requireSignature;
        }
        if ((i2 & 128) != 0) {
            z6 = defectPreventionGuardrails.changeDeliveryLocationToLocker;
        }
        if ((i2 & 256) != 0) {
            z7 = defectPreventionGuardrails.showDriverNotificationOfRiskyDelivery;
        }
        boolean z8 = z6;
        boolean z9 = z7;
        boolean z10 = z4;
        boolean z11 = z5;
        boolean z12 = z3;
        String str4 = str3;
        return defectPreventionGuardrails.copy(str, str2, str4, z2, z12, z10, z11, z8, z9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTrId() {
        return this.trId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPreventSimultaneousDelivery() {
        return this.preventSimultaneousDelivery;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSimultaneousDeliveryDNRRiskPresent() {
        return this.simultaneousDeliveryDNRRiskPresent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSimultaneousDeliveryUnsupportedPropertyTypeRiskPresent() {
        return this.simultaneousDeliveryUnsupportedPropertyTypeRiskPresent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getRequireSignature() {
        return this.requireSignature;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getChangeDeliveryLocationToLocker() {
        return this.changeDeliveryLocationToLocker;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getShowDriverNotificationOfRiskyDelivery() {
        return this.showDriverNotificationOfRiskyDelivery;
    }

    public final DefectPreventionGuardrails copy(String stopId, String trId, String addressId, boolean preventSimultaneousDelivery, boolean simultaneousDeliveryDNRRiskPresent, boolean simultaneousDeliveryUnsupportedPropertyTypeRiskPresent, boolean requireSignature, boolean changeDeliveryLocationToLocker, boolean showDriverNotificationOfRiskyDelivery) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        return new DefectPreventionGuardrails(stopId, trId, addressId, preventSimultaneousDelivery, simultaneousDeliveryDNRRiskPresent, simultaneousDeliveryUnsupportedPropertyTypeRiskPresent, requireSignature, changeDeliveryLocationToLocker, showDriverNotificationOfRiskyDelivery);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefectPreventionGuardrails)) {
            return false;
        }
        DefectPreventionGuardrails defectPreventionGuardrails = (DefectPreventionGuardrails) other;
        return Intrinsics.areEqual(this.stopId, defectPreventionGuardrails.stopId) && Intrinsics.areEqual(this.trId, defectPreventionGuardrails.trId) && Intrinsics.areEqual(this.addressId, defectPreventionGuardrails.addressId) && this.preventSimultaneousDelivery == defectPreventionGuardrails.preventSimultaneousDelivery && this.simultaneousDeliveryDNRRiskPresent == defectPreventionGuardrails.simultaneousDeliveryDNRRiskPresent && this.simultaneousDeliveryUnsupportedPropertyTypeRiskPresent == defectPreventionGuardrails.simultaneousDeliveryUnsupportedPropertyTypeRiskPresent && this.requireSignature == defectPreventionGuardrails.requireSignature && this.changeDeliveryLocationToLocker == defectPreventionGuardrails.changeDeliveryLocationToLocker && this.showDriverNotificationOfRiskyDelivery == defectPreventionGuardrails.showDriverNotificationOfRiskyDelivery;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final boolean getChangeDeliveryLocationToLocker() {
        return this.changeDeliveryLocationToLocker;
    }

    public final boolean getPreventSimultaneousDelivery() {
        return this.preventSimultaneousDelivery;
    }

    public final boolean getRequireSignature() {
        return this.requireSignature;
    }

    public final boolean getShowDriverNotificationOfRiskyDelivery() {
        return this.showDriverNotificationOfRiskyDelivery;
    }

    public final boolean getSimultaneousDeliveryDNRRiskPresent() {
        return this.simultaneousDeliveryDNRRiskPresent;
    }

    public final boolean getSimultaneousDeliveryUnsupportedPropertyTypeRiskPresent() {
        return this.simultaneousDeliveryUnsupportedPropertyTypeRiskPresent;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getTrId() {
        return this.trId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showDriverNotificationOfRiskyDelivery) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.trId), 31, this.addressId), 31, this.preventSimultaneousDelivery), 31, this.simultaneousDeliveryDNRRiskPresent), 31, this.simultaneousDeliveryUnsupportedPropertyTypeRiskPresent), 31, this.requireSignature), 31, this.changeDeliveryLocationToLocker);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.trId;
        String str3 = this.addressId;
        boolean z2 = this.preventSimultaneousDelivery;
        boolean z3 = this.simultaneousDeliveryDNRRiskPresent;
        boolean z4 = this.simultaneousDeliveryUnsupportedPropertyTypeRiskPresent;
        boolean z5 = this.requireSignature;
        boolean z6 = this.changeDeliveryLocationToLocker;
        boolean z7 = this.showDriverNotificationOfRiskyDelivery;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DefectPreventionGuardrails(stopId=", str, ", trId=", str2, ", addressId=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str3, ", preventSimultaneousDelivery=", ", simultaneousDeliveryDNRRiskPresent=", sbM, z2);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z3, ", simultaneousDeliveryUnsupportedPropertyTypeRiskPresent=", z4, ", requireSignature=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z5, ", changeDeliveryLocationToLocker=", z6, ", showDriverNotificationOfRiskyDelivery=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
