package com.iloq.mobile.keyupdater;

import com.iloq.mobile.keyupdater.repository.UrlRepository;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IloqMobileKeyUpdaterImpl.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class IloqMobileKeyUpdaterImpl implements IloqMobileKeyUpdater {
    public final UrlRepository urlRepository;

    /* JADX INFO: compiled from: IloqMobileKeyUpdaterImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/iloq/mobile/keyupdater/IloqMobileKeyUpdaterImpl$KeyUpdateResult;", "", "(Ljava/lang/String;I)V", "RESULT_UPDATE_OK", "RESULT_NFC_DEVICE_NOT_PROVIDED", "RESULT_NETWORK_NOT_AVAILABLE", "RESULT_CONNECTION_SUSPENDED", "RESULT_PROGRAMMED_STATUS_MEMORY_FULL", "RESULT_PROGRAMMED_STATUS_GENERAL_FAIL", "RESULT_FACTORY_STATE_KEY", "RESULT_NOT_AUTHENTICATED", "iLoqMobileKeyUpdater_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum KeyUpdateResult {
        RESULT_UPDATE_OK,
        RESULT_NFC_DEVICE_NOT_PROVIDED,
        RESULT_NETWORK_NOT_AVAILABLE,
        RESULT_CONNECTION_SUSPENDED,
        RESULT_PROGRAMMED_STATUS_MEMORY_FULL,
        RESULT_PROGRAMMED_STATUS_GENERAL_FAIL,
        RESULT_FACTORY_STATE_KEY,
        RESULT_NOT_AUTHENTICATED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<KeyUpdateResult> getEntries() {
            return $ENTRIES;
        }
    }

    public IloqMobileKeyUpdaterImpl(UrlRepository urlRepository) {
        Intrinsics.checkNotNullParameter(urlRepository, "urlRepository");
        this.urlRepository = urlRepository;
    }
}
