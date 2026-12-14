package com.amazon.rabbit.android.presentation.account.loguploadsetting;

import com.amazon.rabbit.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LogUploadMode.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/account/loguploadsetting/LogUploadMode;", "", "modeStringRes", "", "<init>", "(Ljava/lang/String;II)V", "ENABLED", "DISABLED", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LogUploadMode {
    ENABLED(R.string.account_log_upload_enabled),
    DISABLED(R.string.account_log_upload_disabled);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public final int modeStringRes;

    LogUploadMode(int i2) {
        this.modeStringRes = i2;
    }

    public static EnumEntries<LogUploadMode> getEntries() {
        return $ENTRIES;
    }
}
