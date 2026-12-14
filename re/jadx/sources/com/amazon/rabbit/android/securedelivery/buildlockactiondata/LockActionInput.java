package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import a.J$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import com.amazon.rabbit.android.securedelivery.securedeliverylockprogress.SecureDeliveryLockActionResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b+J\u000e\u0010,\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b-J\u000e\u0010.\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b/J\u000e\u00100\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b1J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b3J\u0010\u00104\u001a\u0004\u0018\u00010\nHÀ\u0003¢\u0006\u0002\b5J\u001c\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÀ\u0003¢\u0006\u0002\b7J\u0010\u00108\u001a\u0004\u0018\u00010\u000eHÀ\u0003¢\u0006\u0002\b9J\u0010\u0010:\u001a\u0004\u0018\u00010\u0010HÀ\u0003¢\u0006\u0002\b;J\u0010\u0010<\u001a\u0004\u0018\u00010\u0012HÀ\u0003¢\u0006\u0002\b=J\u0010\u0010>\u001a\u0004\u0018\u00010\u0014HÀ\u0003¢\u0006\u0002\b?J\u0093\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0014\u0010A\u001a\u00020\u00052\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010C\u001a\u00020DHÖ\u0081\u0004J\n\u0010E\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006F"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionInput;", "", "resourceType", "", "isRevampedGarageDeliveryFlow", "", "isAutoOpen", "optimizedGarageClosureFlowEnabled", "doorstepFallbackReasonCode", "resources", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionResources;", OTPStateMachineConstants.STRINGS, "", "placementPreview", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/PlacementPreview;", "models", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionModels;", "itineraryModels", "Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionItineraryModels;", "executeAction", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionResult;", "<init>", "(Ljava/lang/String;ZZZLjava/lang/String;Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionResources;Ljava/util/Map;Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/PlacementPreview;Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionModels;Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionItineraryModels;Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionResult;)V", "getResourceType$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "isRevampedGarageDeliveryFlow$RabbitAndroidSecureDelivery_release", "()Z", "isAutoOpen$RabbitAndroidSecureDelivery_release", "getOptimizedGarageClosureFlowEnabled$RabbitAndroidSecureDelivery_release", "getDoorstepFallbackReasonCode$RabbitAndroidSecureDelivery_release", "getResources$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionResources;", "getStrings$RabbitAndroidSecureDelivery_release", "()Ljava/util/Map;", "getPlacementPreview$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/PlacementPreview;", "getModels$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionModels;", "getItineraryModels$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionItineraryModels;", "getExecuteAction$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockActionResult;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "component4", "component4$RabbitAndroidSecureDelivery_release", "component5", "component5$RabbitAndroidSecureDelivery_release", "component6", "component6$RabbitAndroidSecureDelivery_release", "component7", "component7$RabbitAndroidSecureDelivery_release", "component8", "component8$RabbitAndroidSecureDelivery_release", "component9", "component9$RabbitAndroidSecureDelivery_release", "component10", "component10$RabbitAndroidSecureDelivery_release", "component11", "component11$RabbitAndroidSecureDelivery_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionInput {
    private final String doorstepFallbackReasonCode;
    private final SecureDeliveryLockActionResult executeAction;
    private final boolean isAutoOpen;
    private final boolean isRevampedGarageDeliveryFlow;
    private final LockActionItineraryModels itineraryModels;
    private final LockActionModels models;
    private final boolean optimizedGarageClosureFlowEnabled;
    private final PlacementPreview placementPreview;
    private final String resourceType;
    private final LockActionResources resources;
    private final Map<String, String> strings;

    public LockActionInput() {
        this(null, false, false, false, null, null, null, null, null, null, null, 2047, null);
    }

    public LockActionInput(String str, boolean z2, boolean z3, boolean z4, String str2, LockActionResources lockActionResources, Map<String, String> map, PlacementPreview placementPreview, LockActionModels lockActionModels, LockActionItineraryModels lockActionItineraryModels, SecureDeliveryLockActionResult secureDeliveryLockActionResult) {
        this.resourceType = str;
        this.isRevampedGarageDeliveryFlow = z2;
        this.isAutoOpen = z3;
        this.optimizedGarageClosureFlowEnabled = z4;
        this.doorstepFallbackReasonCode = str2;
        this.resources = lockActionResources;
        this.strings = map;
        this.placementPreview = placementPreview;
        this.models = lockActionModels;
        this.itineraryModels = lockActionItineraryModels;
        this.executeAction = secureDeliveryLockActionResult;
    }

    public /* synthetic */ LockActionInput(String str, boolean z2, boolean z3, boolean z4, String str2, LockActionResources lockActionResources, Map map, PlacementPreview placementPreview, LockActionModels lockActionModels, LockActionItineraryModels lockActionItineraryModels, SecureDeliveryLockActionResult secureDeliveryLockActionResult, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? false : z4, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : lockActionResources, (i2 & 64) != 0 ? null : map, (i2 & 128) != 0 ? null : placementPreview, (i2 & 256) != 0 ? null : lockActionModels, (i2 & 512) != 0 ? null : lockActionItineraryModels, (i2 & 1024) != 0 ? null : secureDeliveryLockActionResult);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LockActionInput copy$default(LockActionInput lockActionInput, String str, boolean z2, boolean z3, boolean z4, String str2, LockActionResources lockActionResources, Map map, PlacementPreview placementPreview, LockActionModels lockActionModels, LockActionItineraryModels lockActionItineraryModels, SecureDeliveryLockActionResult secureDeliveryLockActionResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = lockActionInput.resourceType;
        }
        if ((i2 & 2) != 0) {
            z2 = lockActionInput.isRevampedGarageDeliveryFlow;
        }
        if ((i2 & 4) != 0) {
            z3 = lockActionInput.isAutoOpen;
        }
        if ((i2 & 8) != 0) {
            z4 = lockActionInput.optimizedGarageClosureFlowEnabled;
        }
        if ((i2 & 16) != 0) {
            str2 = lockActionInput.doorstepFallbackReasonCode;
        }
        if ((i2 & 32) != 0) {
            lockActionResources = lockActionInput.resources;
        }
        if ((i2 & 64) != 0) {
            map = lockActionInput.strings;
        }
        if ((i2 & 128) != 0) {
            placementPreview = lockActionInput.placementPreview;
        }
        if ((i2 & 256) != 0) {
            lockActionModels = lockActionInput.models;
        }
        if ((i2 & 512) != 0) {
            lockActionItineraryModels = lockActionInput.itineraryModels;
        }
        if ((i2 & 1024) != 0) {
            secureDeliveryLockActionResult = lockActionInput.executeAction;
        }
        LockActionItineraryModels lockActionItineraryModels2 = lockActionItineraryModels;
        SecureDeliveryLockActionResult secureDeliveryLockActionResult2 = secureDeliveryLockActionResult;
        PlacementPreview placementPreview2 = placementPreview;
        LockActionModels lockActionModels2 = lockActionModels;
        LockActionResources lockActionResources2 = lockActionResources;
        Map map2 = map;
        String str3 = str2;
        boolean z5 = z3;
        return lockActionInput.copy(str, z2, z5, z4, str3, lockActionResources2, map2, placementPreview2, lockActionModels2, lockActionItineraryModels2, secureDeliveryLockActionResult2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getResourceType() {
        return this.resourceType;
    }

    /* JADX INFO: renamed from: component10$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionItineraryModels getItineraryModels() {
        return this.itineraryModels;
    }

    /* JADX INFO: renamed from: component11$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final SecureDeliveryLockActionResult getExecuteAction() {
        return this.executeAction;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getIsRevampedGarageDeliveryFlow() {
        return this.isRevampedGarageDeliveryFlow;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getIsAutoOpen() {
        return this.isAutoOpen;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getOptimizedGarageClosureFlowEnabled() {
        return this.optimizedGarageClosureFlowEnabled;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getDoorstepFallbackReasonCode() {
        return this.doorstepFallbackReasonCode;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionResources getResources() {
        return this.resources;
    }

    public final Map<String, String> component7$RabbitAndroidSecureDelivery_release() {
        return this.strings;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final PlacementPreview getPlacementPreview() {
        return this.placementPreview;
    }

    /* JADX INFO: renamed from: component9$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final LockActionModels getModels() {
        return this.models;
    }

    public final LockActionInput copy(String resourceType, boolean isRevampedGarageDeliveryFlow, boolean isAutoOpen, boolean optimizedGarageClosureFlowEnabled, String doorstepFallbackReasonCode, LockActionResources resources, Map<String, String> strings, PlacementPreview placementPreview, LockActionModels models, LockActionItineraryModels itineraryModels, SecureDeliveryLockActionResult executeAction) {
        return new LockActionInput(resourceType, isRevampedGarageDeliveryFlow, isAutoOpen, optimizedGarageClosureFlowEnabled, doorstepFallbackReasonCode, resources, strings, placementPreview, models, itineraryModels, executeAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockActionInput)) {
            return false;
        }
        LockActionInput lockActionInput = (LockActionInput) other;
        return Intrinsics.areEqual(this.resourceType, lockActionInput.resourceType) && this.isRevampedGarageDeliveryFlow == lockActionInput.isRevampedGarageDeliveryFlow && this.isAutoOpen == lockActionInput.isAutoOpen && this.optimizedGarageClosureFlowEnabled == lockActionInput.optimizedGarageClosureFlowEnabled && Intrinsics.areEqual(this.doorstepFallbackReasonCode, lockActionInput.doorstepFallbackReasonCode) && Intrinsics.areEqual(this.resources, lockActionInput.resources) && Intrinsics.areEqual(this.strings, lockActionInput.strings) && Intrinsics.areEqual(this.placementPreview, lockActionInput.placementPreview) && Intrinsics.areEqual(this.models, lockActionInput.models) && Intrinsics.areEqual(this.itineraryModels, lockActionInput.itineraryModels) && Intrinsics.areEqual(this.executeAction, lockActionInput.executeAction);
    }

    public final String getDoorstepFallbackReasonCode$RabbitAndroidSecureDelivery_release() {
        return this.doorstepFallbackReasonCode;
    }

    public final SecureDeliveryLockActionResult getExecuteAction$RabbitAndroidSecureDelivery_release() {
        return this.executeAction;
    }

    public final LockActionItineraryModels getItineraryModels$RabbitAndroidSecureDelivery_release() {
        return this.itineraryModels;
    }

    public final LockActionModels getModels$RabbitAndroidSecureDelivery_release() {
        return this.models;
    }

    public final boolean getOptimizedGarageClosureFlowEnabled$RabbitAndroidSecureDelivery_release() {
        return this.optimizedGarageClosureFlowEnabled;
    }

    public final PlacementPreview getPlacementPreview$RabbitAndroidSecureDelivery_release() {
        return this.placementPreview;
    }

    public final String getResourceType$RabbitAndroidSecureDelivery_release() {
        return this.resourceType;
    }

    public final LockActionResources getResources$RabbitAndroidSecureDelivery_release() {
        return this.resources;
    }

    public final Map<String, String> getStrings$RabbitAndroidSecureDelivery_release() {
        return this.strings;
    }

    public int hashCode() {
        String str = this.resourceType;
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.isRevampedGarageDeliveryFlow), 31, this.isAutoOpen), 31, this.optimizedGarageClosureFlowEnabled);
        String str2 = this.doorstepFallbackReasonCode;
        int iHashCode = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        LockActionResources lockActionResources = this.resources;
        int iHashCode2 = (iHashCode + (lockActionResources == null ? 0 : lockActionResources.hashCode())) * 31;
        Map<String, String> map = this.strings;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        PlacementPreview placementPreview = this.placementPreview;
        int iHashCode4 = (iHashCode3 + (placementPreview == null ? 0 : placementPreview.hashCode())) * 31;
        LockActionModels lockActionModels = this.models;
        int iHashCode5 = (iHashCode4 + (lockActionModels == null ? 0 : lockActionModels.hashCode())) * 31;
        LockActionItineraryModels lockActionItineraryModels = this.itineraryModels;
        int iHashCode6 = (iHashCode5 + (lockActionItineraryModels == null ? 0 : lockActionItineraryModels.hashCode())) * 31;
        SecureDeliveryLockActionResult secureDeliveryLockActionResult = this.executeAction;
        return iHashCode6 + (secureDeliveryLockActionResult != null ? secureDeliveryLockActionResult.hashCode() : 0);
    }

    public final boolean isAutoOpen$RabbitAndroidSecureDelivery_release() {
        return this.isAutoOpen;
    }

    public final boolean isRevampedGarageDeliveryFlow$RabbitAndroidSecureDelivery_release() {
        return this.isRevampedGarageDeliveryFlow;
    }

    public String toString() {
        String str = this.resourceType;
        boolean z2 = this.isRevampedGarageDeliveryFlow;
        boolean z3 = this.isAutoOpen;
        boolean z4 = this.optimizedGarageClosureFlowEnabled;
        String str2 = this.doorstepFallbackReasonCode;
        LockActionResources lockActionResources = this.resources;
        Map<String, String> map = this.strings;
        PlacementPreview placementPreview = this.placementPreview;
        LockActionModels lockActionModels = this.models;
        LockActionItineraryModels lockActionItineraryModels = this.itineraryModels;
        SecureDeliveryLockActionResult secureDeliveryLockActionResult = this.executeAction;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("LockActionInput(resourceType=", str, ", isRevampedGarageDeliveryFlow=", ", isAutoOpen=", z2);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z3, ", optimizedGarageClosureFlowEnabled=", z4, ", doorstepFallbackReasonCode=");
        sbM.append(str2);
        sbM.append(", resources=");
        sbM.append(lockActionResources);
        sbM.append(", strings=");
        sbM.append(map);
        sbM.append(", placementPreview=");
        sbM.append(placementPreview);
        sbM.append(", models=");
        sbM.append(lockActionModels);
        sbM.append(", itineraryModels=");
        sbM.append(lockActionItineraryModels);
        sbM.append(", executeAction=");
        sbM.append(secureDeliveryLockActionResult);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
