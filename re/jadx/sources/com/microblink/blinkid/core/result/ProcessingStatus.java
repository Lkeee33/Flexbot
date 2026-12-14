package com.microblink.blinkid.core.result;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/microblink/blinkid/core/result/ProcessingStatus;", "", "(Ljava/lang/String;I)V", CommunicationMetricFailedReason.SUCCESS, "DetectionFailed", "ImagePreprocessingFailed", "StabilityTestFailed", "ScanningWrongSide", "FieldIdentificationFailed", "MandatoryFieldMissing", "InvalidCharactersFound", "ImageReturnFailed", "BarcodeRecognitionFailed", "MrzParsingFailed", "DocumentFiltered", "UnsupportedDocument", "AwaitingOtherSide", "NotScanned", "BarcodeDetectionFailed", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum ProcessingStatus {
    Success,
    DetectionFailed,
    ImagePreprocessingFailed,
    StabilityTestFailed,
    ScanningWrongSide,
    FieldIdentificationFailed,
    MandatoryFieldMissing,
    InvalidCharactersFound,
    ImageReturnFailed,
    BarcodeRecognitionFailed,
    MrzParsingFailed,
    DocumentFiltered,
    UnsupportedDocument,
    AwaitingOtherSide,
    NotScanned,
    BarcodeDetectionFailed;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ProcessingStatus> getEntries() {
        return $ENTRIES;
    }
}
