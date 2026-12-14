package com.amazon.accesspointdxcore.modules.odin.mock;

import com.amazon.accesspointdxcore.interfaces.odin.listeners.GeneratePackagePickUpSequenceListener;
import com.amazon.accesspointdxcore.interfaces.odin.listeners.UpdatePackageListener;
import com.amazon.accesspointdxcore.model.common.ItineraryPackage;
import com.amazon.accesspointdxcore.model.common.enums.PackagePurpose;
import com.amazon.accesspointdxcore.model.odin.enums.GeneratePackagePickUpSequenceFailureReasonCode;
import com.amazon.accesspointdxcore.model.odin.enums.UpdatePackageFailureReasonCode;
import com.amazon.accesspointdxcore.model.odin.failureReasons.GeneratePackagePickUpSequenceFailureReason;
import com.amazon.accesspointdxcore.model.odin.failureReasons.UpdatePackageFailureReason;
import com.amazon.accesspointdxcore.model.odin.mock.UpdatePackageScenerio;
import com.amazon.accesspointdxcore.model.odin.requests.GeneratePackagePickUpSequenceRequest;
import com.amazon.accesspointdxcore.model.odin.requests.UpdatePackageRequest;
import com.amazon.accesspointdxcore.modules.odin.mock.util.MockHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
class PackageRequestManagerMockImpl implements MockImpl {

    /* JADX INFO: renamed from: com.amazon.accesspointdxcore.modules.odin.mock.PackageRequestManagerMockImpl$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$UpdatePackageScenerio;

        static {
            int[] iArr = new int[UpdatePackageScenerio.values().length];
            $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$UpdatePackageScenerio = iArr;
            try {
                iArr[UpdatePackageScenerio.UPD_PKG_FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$UpdatePackageScenerio[UpdatePackageScenerio.UPD_PKG_SUCC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void callUpdatePackageFailureListener(UpdatePackageRequest updatePackageRequest, UpdatePackageListener updatePackageListener, UpdatePackageFailureReasonCode updatePackageFailureReasonCode) {
        updatePackageListener.onFailure(updatePackageRequest, ((UpdatePackageFailureReason.UpdatePackageFailureReasonBuilder) UpdatePackageFailureReason.builder().failureMessage("DummyFailureMessage")).failureReasonCode(updatePackageFailureReasonCode).build());
    }

    public void generatePackagePickupSequence(GeneratePackagePickUpSequenceRequest generatePackagePickUpSequenceRequest, List<ItineraryPackage> list, GeneratePackagePickUpSequenceListener generatePackagePickUpSequenceListener) {
        try {
            Boolean isManualCorrection = generatePackagePickUpSequenceRequest.getIsManualCorrection();
            ArrayList arrayList = new ArrayList();
            for (ItineraryPackage itineraryPackage : list) {
                if (isManualCorrection.booleanValue() && PackagePurpose.PACKAGE_DELIVERY.equals(itineraryPackage.getPurpose())) {
                    arrayList.add(itineraryPackage.getScannableId());
                } else if (!isManualCorrection.booleanValue() && PackagePurpose.PACKAGE_PICKUP.equals(itineraryPackage.getPurpose())) {
                    arrayList.add(itineraryPackage.getScannableId());
                }
            }
            generatePackagePickUpSequenceListener.onSuccess(arrayList);
        } catch (Exception unused) {
            generatePackagePickUpSequenceListener.onFailure(((GeneratePackagePickUpSequenceFailureReason.GeneratePackagePickUpSequenceFailureReasonBuilder) GeneratePackagePickUpSequenceFailureReason.builder().failureMessage("DummyFailureMessage")).failureReasonCode(GeneratePackagePickUpSequenceFailureReasonCode.ODIN_ERROR).build());
        }
    }

    public void updatePackage(UpdatePackageRequest updatePackageRequest, UpdatePackageListener updatePackageListener) {
        if (updatePackageRequest != null) {
            try {
                if (updatePackageRequest.getScannableId() != null) {
                    String scannableId = updatePackageRequest.getScannableId();
                    if (scannableId == null || scannableId.isEmpty()) {
                        callUpdatePackageFailureListener(updatePackageRequest, updatePackageListener, UpdatePackageFailureReasonCode.INVALID_REQUEST);
                        return;
                    }
                    if (AnonymousClass1.$SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$UpdatePackageScenerio[MockHelper.getUpdatePackageScenerio(scannableId).ordinal()] != 1) {
                        return;
                    }
                    callUpdatePackageFailureListener(updatePackageRequest, updatePackageListener, UpdatePackageFailureReasonCode.ODIN_ERROR);
                    return;
                }
            } catch (IllegalArgumentException unused) {
                callUpdatePackageFailureListener(updatePackageRequest, updatePackageListener, UpdatePackageFailureReasonCode.INVALID_REQUEST);
                return;
            } catch (Exception unused2) {
                callUpdatePackageFailureListener(updatePackageRequest, updatePackageListener, UpdatePackageFailureReasonCode.ODIN_ERROR);
                return;
            }
        }
        callUpdatePackageFailureListener(updatePackageRequest, updatePackageListener, UpdatePackageFailureReasonCode.INVALID_REQUEST);
    }
}
