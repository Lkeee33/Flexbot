package com.amazon.rabbit.android.shared.takephoto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import com.amazon.rabbit.android.util.cache.AssetCacheType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoCaptureBaseStateMachineInput.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\b\u0017\u0018\u00002\u00020\u0001B\u0099\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0014\u0010\u0012\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00100R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00100R\u0014\u0010\u0017\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0096\u0004¢\u0006\n\n\u0002\u0010>\u001a\u0004\b<\u0010=R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010?R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010%R\u0014\u0010\u001f\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010?R\u0014\u0010 \u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010%R\u0014\u0010!\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010?¨\u0006D"}, d2 = {"Lcom/amazon/rabbit/android/shared/takephoto/PhotoCaptureBaseStateMachineInput;", "", "takePhotoTitle", "", "takePhotoSubtitle", "confirmPhotoTitle", "confirmPhotoSubtitle", "retakePhotoId", "retakePhotoMetadataId", "stopId", "addressId", "imageType", "Lcom/amazon/rabbit/android/shared/takephoto/PhotoCaptureImageType;", "contractIds", "", "rpcWorkflowType", "Lcom/amazon/rabbit/android/util/cache/AssetCacheType;", "selectedReasonCode", "programType", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "buildingPlaceId", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "substopKeys", FSMConstants.ORDER_ID, "reticleSize", "Lcom/amazon/rabbit/android/shared/takephoto/TakePhotoReticleSize;", "initialRetakeCount", "", "isPhotoReviewEnabled", "", "helpOptionGroup", "emitBackPressResult", "unableToTakePhotoConfigType", "enableUnableToTakePhoto", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/shared/takephoto/PhotoCaptureImageType;Ljava/util/List;Lcom/amazon/rabbit/android/util/cache/AssetCacheType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/amazon/rabbit/android/shared/takephoto/TakePhotoReticleSize;Ljava/lang/Integer;ZLjava/lang/String;ZLjava/lang/String;Z)V", "getTakePhotoTitle", "()Ljava/lang/String;", "getTakePhotoSubtitle", "getConfirmPhotoTitle", "getConfirmPhotoSubtitle", "getRetakePhotoId", "getRetakePhotoMetadataId", "getStopId", "getAddressId", "getImageType", "()Lcom/amazon/rabbit/android/shared/takephoto/PhotoCaptureImageType;", "getContractIds", "()Ljava/util/List;", "getRpcWorkflowType", "()Lcom/amazon/rabbit/android/util/cache/AssetCacheType;", "getSelectedReasonCode", "getProgramType", "getPlaceId", "getBuildingPlaceId", "getScannableIds", "getSubstopKeys", "getOrderId", "getReticleSize", "()Lcom/amazon/rabbit/android/shared/takephoto/TakePhotoReticleSize;", "getInitialRetakeCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getHelpOptionGroup", "getEmitBackPressResult", "getUnableToTakePhotoConfigType", "getEnableUnableToTakePhoto", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PhotoCaptureBaseStateMachineInput {
    public static final int $stable = 8;
    private final String addressId;
    private final String buildingPlaceId;
    private final String confirmPhotoSubtitle;
    private final String confirmPhotoTitle;
    private final List<String> contractIds;
    private final boolean emitBackPressResult;
    private final boolean enableUnableToTakePhoto;
    private final String helpOptionGroup;
    private final PhotoCaptureImageType imageType;
    private final Integer initialRetakeCount;
    private final boolean isPhotoReviewEnabled;
    private final String orderId;
    private final String placeId;
    private final String programType;
    private final String retakePhotoId;
    private final String retakePhotoMetadataId;
    private final TakePhotoReticleSize reticleSize;
    private final AssetCacheType rpcWorkflowType;
    private final List<String> scannableIds;
    private final String selectedReasonCode;
    private final String stopId;
    private final List<String> substopKeys;
    private final String takePhotoSubtitle;
    private final String takePhotoTitle;
    private final String unableToTakePhotoConfigType;

    public PhotoCaptureBaseStateMachineInput(String takePhotoTitle, String str, String str2, String str3, String str4, String str5, String stopId, String addressId, PhotoCaptureImageType photoCaptureImageType, List<String> contractIds, AssetCacheType rpcWorkflowType, String str6, String programType, String str7, String str8, List<String> scannableIds, List<String> substopKeys, String orderId, TakePhotoReticleSize takePhotoReticleSize, Integer num, boolean z2, String str9, boolean z3, String unableToTakePhotoConfigType, boolean z4) {
        Intrinsics.checkNotNullParameter(takePhotoTitle, "takePhotoTitle");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(contractIds, "contractIds");
        Intrinsics.checkNotNullParameter(rpcWorkflowType, "rpcWorkflowType");
        Intrinsics.checkNotNullParameter(programType, "programType");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(unableToTakePhotoConfigType, "unableToTakePhotoConfigType");
        this.takePhotoTitle = takePhotoTitle;
        this.takePhotoSubtitle = str;
        this.confirmPhotoTitle = str2;
        this.confirmPhotoSubtitle = str3;
        this.retakePhotoId = str4;
        this.retakePhotoMetadataId = str5;
        this.stopId = stopId;
        this.addressId = addressId;
        this.imageType = photoCaptureImageType;
        this.contractIds = contractIds;
        this.rpcWorkflowType = rpcWorkflowType;
        this.selectedReasonCode = str6;
        this.programType = programType;
        this.placeId = str7;
        this.buildingPlaceId = str8;
        this.scannableIds = scannableIds;
        this.substopKeys = substopKeys;
        this.orderId = orderId;
        this.reticleSize = takePhotoReticleSize;
        this.initialRetakeCount = num;
        this.isPhotoReviewEnabled = z2;
        this.helpOptionGroup = str9;
        this.emitBackPressResult = z3;
        this.unableToTakePhotoConfigType = unableToTakePhotoConfigType;
        this.enableUnableToTakePhoto = z4;
    }

    public /* synthetic */ PhotoCaptureBaseStateMachineInput(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PhotoCaptureImageType photoCaptureImageType, List list, AssetCacheType assetCacheType, String str9, String str10, String str11, String str12, List list2, List list3, String str13, TakePhotoReticleSize takePhotoReticleSize, Integer num, boolean z2, String str14, boolean z3, String str15, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, str7, str8, (i2 & 256) != 0 ? null : photoCaptureImageType, list, assetCacheType, (i2 & 2048) != 0 ? null : str9, str10, (i2 & 8192) != 0 ? null : str11, (i2 & 16384) != 0 ? null : str12, list2, list3, (131072 & i2) != 0 ? "" : str13, (262144 & i2) != 0 ? null : takePhotoReticleSize, (524288 & i2) != 0 ? null : num, (1048576 & i2) != 0 ? false : z2, (2097152 & i2) != 0 ? null : str14, (4194304 & i2) != 0 ? false : z3, (8388608 & i2) != 0 ? "UNABLE_TO_TAKE_PHOTO" : str15, (i2 & 16777216) != 0 ? true : z4);
    }

    public String getAddressId() {
        return this.addressId;
    }

    public String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    public String getConfirmPhotoSubtitle() {
        return this.confirmPhotoSubtitle;
    }

    public String getConfirmPhotoTitle() {
        return this.confirmPhotoTitle;
    }

    public List<String> getContractIds() {
        return this.contractIds;
    }

    public boolean getEmitBackPressResult() {
        return this.emitBackPressResult;
    }

    public boolean getEnableUnableToTakePhoto() {
        return this.enableUnableToTakePhoto;
    }

    public String getHelpOptionGroup() {
        return this.helpOptionGroup;
    }

    public PhotoCaptureImageType getImageType() {
        return this.imageType;
    }

    public Integer getInitialRetakeCount() {
        return this.initialRetakeCount;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPlaceId() {
        return this.placeId;
    }

    public String getProgramType() {
        return this.programType;
    }

    public String getRetakePhotoId() {
        return this.retakePhotoId;
    }

    public String getRetakePhotoMetadataId() {
        return this.retakePhotoMetadataId;
    }

    public TakePhotoReticleSize getReticleSize() {
        return this.reticleSize;
    }

    public AssetCacheType getRpcWorkflowType() {
        return this.rpcWorkflowType;
    }

    public List<String> getScannableIds() {
        return this.scannableIds;
    }

    public String getSelectedReasonCode() {
        return this.selectedReasonCode;
    }

    public String getStopId() {
        return this.stopId;
    }

    public List<String> getSubstopKeys() {
        return this.substopKeys;
    }

    public String getTakePhotoSubtitle() {
        return this.takePhotoSubtitle;
    }

    public String getTakePhotoTitle() {
        return this.takePhotoTitle;
    }

    public String getUnableToTakePhotoConfigType() {
        return this.unableToTakePhotoConfigType;
    }

    /* JADX INFO: renamed from: isPhotoReviewEnabled, reason: from getter */
    public boolean getIsPhotoReviewEnabled() {
        return this.isPhotoReviewEnabled;
    }
}
