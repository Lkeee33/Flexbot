package com.amazon.rabbit.android.scanner.validation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ScanStatusChecker.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/scanner/validation/ScanStatusChecker;", "", "scanStatus", "Lcom/amazon/rabbit/android/scanner/validation/ScanStatusChecker$Result;", "scannable", "", "Result", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanStatusChecker {

    /* JADX INFO: compiled from: ScanStatusChecker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/scanner/validation/ScanStatusChecker$Result;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "NOT_SCANNED", "ALREADY_SCANNED", "IGNORED", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    Result scanStatus(String scannable);
}
