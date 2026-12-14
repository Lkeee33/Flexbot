package com.amazon.rabbit.returns.business.instationscan;

import com.amazon.rabbit.pickup.dasegrocery.metrics.DASEGroceryMetricsDelegate;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ScanNextDestination.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/ScanNextDestination;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "ACTIONABLE_SUMMARY", "IN_STATION_SCAN", "ADD_RETURN_PACKAGE", "REPORT_AN_ISSUE", "BARCODE", "GET_TRS_BY_SCANNABLE_ID", "NEED_HELP", "IN_STATION_CONFIMATION", "MULTI_TURN_CONFIRMATION", "EXIT", DASEGroceryMetricsDelegate.UIELEMENT.RETURN_TO_STATION, "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ScanNextDestination {
    ACTIONABLE_SUMMARY("ACTIONABLE_SUMMARY"),
    IN_STATION_SCAN("IN_STATION_SCAN"),
    ADD_RETURN_PACKAGE("ADD_RETURN_PACKAGE"),
    REPORT_AN_ISSUE("REPORT_AN_ISSUE"),
    BARCODE("BARCODE"),
    GET_TRS_BY_SCANNABLE_ID("GET_TRS_BY_SCANNABLE_ID"),
    NEED_HELP("NEED_HELP"),
    IN_STATION_CONFIMATION("SUCCESS"),
    MULTI_TURN_CONFIRMATION("MULTI_TURN_CONFIRMATION"),
    EXIT("EXIT"),
    RETURN_TO_STATION(DASEGroceryMetricsDelegate.UIELEMENT.RETURN_TO_STATION);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String stringValue;

    ScanNextDestination(String str) {
        this.stringValue = str;
    }

    public static EnumEntries<ScanNextDestination> getEntries() {
        return $ENTRIES;
    }

    public final String getStringValue() {
        return this.stringValue;
    }
}
