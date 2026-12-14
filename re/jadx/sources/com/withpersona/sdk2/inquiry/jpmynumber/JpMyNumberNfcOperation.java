package com.withpersona.sdk2.inquiry.jpmynumber;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: JpMyNumberNfcOperation.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcOperation;", "", "rawValue", "", "requiredPasswordCount", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getRawValue", "()Ljava/lang/String;", "getRequiredPasswordCount", "()I", "MnSignForAuth", "MnSign", "MnReadWithVerNumberB", "MnRead", "DlRead", "MnDlRead", "MnDlCombinedRead", "ResRead", "Companion", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum JpMyNumberNfcOperation {
    MnSignForAuth("mn_sign_for_auth", 1),
    MnSign("mn_sign", 1),
    MnReadWithVerNumberB("mn_read_with_ver_number_b", 1),
    MnRead("mn_read", 1),
    DlRead("dl_read", 2),
    MnDlRead("mn_dl_read", 1),
    MnDlCombinedRead("mn_dl_combined_read", 2),
    ResRead("res_read", 1);

    private final String rawValue;
    private final int requiredPasswordCount;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: JpMyNumberNfcOperation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcOperation$Companion;", "", "<init>", "()V", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    JpMyNumberNfcOperation(String str, int i2) {
        this.rawValue = str;
        this.requiredPasswordCount = i2;
    }

    public static EnumEntries<JpMyNumberNfcOperation> getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public final int getRequiredPasswordCount() {
        return this.requiredPasswordCount;
    }
}
