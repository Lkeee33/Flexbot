package com.amazon.rabbit.android.keyforbusiness.lockbox.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LockboxPageLoaded.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxPageLoaded;", "", "pageName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "STORE_AVAILABILITY", "STOREFRONT_PHOTOS", "UNLOCK_INFORMATION", "UNLOCK", "UNLOCK_SUCCESS", "UNLOCK_ERROR", "PACKAGE_PLACEMENT", "KEY_RETURN", "CLOSE_CONFIRMATION", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LockboxPageLoaded {
    STORE_AVAILABILITY("lockbox_store_availability"),
    STOREFRONT_PHOTOS("lockbox_storefront_photos"),
    UNLOCK_INFORMATION("lockbox_unlock_information"),
    UNLOCK("lockbox_unlock"),
    UNLOCK_SUCCESS("lockbox_unlock_success"),
    UNLOCK_ERROR("lockbox_unlock_error"),
    PACKAGE_PLACEMENT("lockbox_package_placement"),
    KEY_RETURN("lockbox_key_return"),
    CLOSE_CONFIRMATION("lockbox_close_confirmation");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String pageName;

    LockboxPageLoaded(String str) {
        this.pageName = str;
    }

    public static EnumEntries<LockboxPageLoaded> getEntries() {
        return $ENTRIES;
    }

    public final String getPageName() {
        return this.pageName;
    }
}
