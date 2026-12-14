package com.amazon.rabbit.returns.business.returnissueselection;

import com.amazon.rabbit.returns.R;
import com.amazon.rabbit.returns.business.returnsprovider.ScanStatus;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ReportReturnsIssue.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissueselection/ReportReturnsIssue;", "", "matchingScanStatus", "Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;", "descriptionResource", "", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;I)V", "getMatchingScanStatus", "()Lcom/amazon/rabbit/returns/business/returnsprovider/ScanStatus;", "getDescriptionResource", "()I", "AlreadyReturned", "AlreadyDelivered", "Damaged", "BarcodeWontScan", "Delivered", "Missing", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReportReturnsIssue {
    AlreadyReturned(ScanStatus.ALREADY_RETURNED, R.string.packages_already_returned),
    AlreadyDelivered(ScanStatus.ALREADY_DELIVERED, R.string.packages_delivered),
    Damaged(ScanStatus.DAMAGED, R.string.damaged),
    BarcodeWontScan(ScanStatus.BARCODE_WONT_SCAN, R.string.damaged),
    Delivered(ScanStatus.DELIVERED, R.string.delivered),
    Missing(ScanStatus.MISSING, R.string.missing);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int descriptionResource;
    private final ScanStatus matchingScanStatus;

    ReportReturnsIssue(ScanStatus scanStatus, int i2) {
        this.matchingScanStatus = scanStatus;
        this.descriptionResource = i2;
    }

    public static EnumEntries<ReportReturnsIssue> getEntries() {
        return $ENTRIES;
    }

    public final int getDescriptionResource() {
        return this.descriptionResource;
    }

    public final ScanStatus getMatchingScanStatus() {
        return this.matchingScanStatus;
    }
}
