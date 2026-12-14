package com.amazon.rabbit.returns.business.returnsprovider;

import com.amazon.transportstops.model.TransportVectorObjectState;
import com.amazon.transportstops.model.TransportVectorReasonCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnablesListItem.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;", "", "versionName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getVersionName", "()Ljava/lang/String;", TransportVectorReasonCode.DAMAGED, "MISSING", "BARCODE_WONT_SCAN", TransportVectorObjectState.DELIVERED, "UNSCANNED", "SCANNED", "MANUALLY_SCANNED", "ALREADY_RETURNED", "ALREADY_DELIVERED", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ScanStatus {
    DAMAGED(TransportVectorReasonCode.DAMAGED),
    MISSING("MISSING"),
    BARCODE_WONT_SCAN("BARCODE_WONT_SCAN"),
    DELIVERED(TransportVectorObjectState.DELIVERED),
    UNSCANNED("UNSCANNED"),
    SCANNED("SCANNED"),
    MANUALLY_SCANNED("MANUALLY_SCANNED"),
    ALREADY_RETURNED("ALREADY_RETURNED"),
    ALREADY_DELIVERED("ALREADY_DELIVERED");

    private final String versionName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ReturnablesListItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus$Companion;", "", "<init>", "()V", "invoke", "Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;", "rawValue", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScanStatus invoke(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (ScanStatus scanStatus : ScanStatus.values()) {
                if (Intrinsics.areEqual(scanStatus.getVersionName(), rawValue)) {
                    return scanStatus;
                }
            }
            return null;
        }
    }

    ScanStatus(String str) {
        this.versionName = str;
    }

    public static EnumEntries<ScanStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getVersionName() {
        return this.versionName;
    }
}
