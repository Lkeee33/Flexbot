package com.amazon.rabbit.unifiedpickups.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: PickupMetricNames.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/metrics/PickupMetricNames;", "", "<init>", "()V", "UNATTENDED_PICKUP_WORKFLOW_TYPE", "", "PHOTO_CAPTURE_WORKFLOW_TYPE", "PHOTO_UPLOAD_WORKFLOW_TYPE", "UNATTENDED_INSTRUCTIONS_PAGE", "CAPTURE_FAILED_ERROR", "UPLOAD_LAUNCH_FAILED_ERROR", "PICKUP_TYPE_UNATTENDED", "PICKUP_TYPE_PHOTO_ON_PICKUP", "PICKUP_TYPE_ATTENDED", "PRODUCT_BARCODE_SCAN_WORKFLOW_TYPE", "PRODUCT_DETAILS_WORKFLOW_TYPE", "PRODUCT_DETAILS_IMAGES_WORKFLOW_TYPE", "SCAN_TYPE_PRODUCT_BARCODE", "SCAN_TYPE_GENERIC_LABEL", "PRODUCT_BARCODE_MISMATCH", "PRODUCT_BARCODE_DUPLICATE", "PRODUCT_BARCODE_BYPASS_NO_BARCODE", "PRODUCT_BARCODE_BYPASS_AFTER_FAILURES", "PRODUCT_BARCODE_BYPASS_RETRY", "PRODUCT_BARCODE_SCAN_SCREEN_PAGE", "PRODUCT_BARCODE_INSTRUCTIONS_PAGE", "PRODUCT_DETAILS_INSTRUCTIONS_PAGE", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PickupMetricNames {
    public static final String CAPTURE_FAILED_ERROR = "PhotoOnPickupCaptureFailed";
    public static final PickupMetricNames INSTANCE = new PickupMetricNames();
    public static final String PHOTO_CAPTURE_WORKFLOW_TYPE = "PhotoOnPickupCapture";
    public static final String PHOTO_UPLOAD_WORKFLOW_TYPE = "PhotoOnPickupPhotoUpload";
    public static final String PICKUP_TYPE_ATTENDED = "CustomerReturn";
    public static final String PICKUP_TYPE_PHOTO_ON_PICKUP = "CustomerReturnPhotoOnPickup";
    public static final String PICKUP_TYPE_UNATTENDED = "CustomerReturnUnattended";
    public static final String PRODUCT_BARCODE_BYPASS_AFTER_FAILURES = "product_barcode_bypass_after_failures";
    public static final String PRODUCT_BARCODE_BYPASS_NO_BARCODE = "product_barcode_bypass_no_barcode";
    public static final String PRODUCT_BARCODE_BYPASS_RETRY = "product_barcode_bypass_retry";
    public static final String PRODUCT_BARCODE_DUPLICATE = "product_barcode_duplicate";
    public static final String PRODUCT_BARCODE_INSTRUCTIONS_PAGE = "CustomerReturnProductBarcodeInstructions";
    public static final String PRODUCT_BARCODE_MISMATCH = "product_barcode_mismatch";
    public static final String PRODUCT_BARCODE_SCAN_SCREEN_PAGE = "CustomerReturnProductBarcodeScan";
    public static final String PRODUCT_BARCODE_SCAN_WORKFLOW_TYPE = "CustomerReturnProductBarcodeScan";
    public static final String PRODUCT_DETAILS_IMAGES_WORKFLOW_TYPE = "CustomerReturnProductDetailsImages";
    public static final String PRODUCT_DETAILS_INSTRUCTIONS_PAGE = "CustomerReturnProductDetailsInstructions";
    public static final String PRODUCT_DETAILS_WORKFLOW_TYPE = "CustomerReturnProductDetails";
    public static final String SCAN_TYPE_GENERIC_LABEL = "generic_label";
    public static final String SCAN_TYPE_PRODUCT_BARCODE = "product_barcode";
    public static final String UNATTENDED_INSTRUCTIONS_PAGE = "CUSTOMER_UNATTENDED_INSTRUCTIONS";
    public static final String UNATTENDED_PICKUP_WORKFLOW_TYPE = "CustomerUnattendedPickup";
    public static final String UPLOAD_LAUNCH_FAILED_ERROR = "PhotoOnPickupUploadLaunchFailed";

    private PickupMetricNames() {
    }
}
