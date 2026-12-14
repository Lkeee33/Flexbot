package com.amazon.rabbit.returns.business.instationscan.util;

import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ScanStatusChecker.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ \u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/util/ScanStatusChecker;", "", "scanStatus", "Lcom/amazon/rabbit/returns/business/instationscan/util/ScanStatusChecker$Result;", "scannable", "", "allReturnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "Result", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanStatusChecker {

    /* JADX INFO: compiled from: ScanStatusChecker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationscan/util/ScanStatusChecker$Result;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "NOT_SCANNED", "ALREADY_SCANNED", "IGNORED", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Result {
        UNKNOWN,
        NOT_SCANNED,
        ALREADY_SCANNED,
        IGNORED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }
    }

    Result scanStatus(String scannable, List<ReturnablesListItem> allReturnableItems);
}
