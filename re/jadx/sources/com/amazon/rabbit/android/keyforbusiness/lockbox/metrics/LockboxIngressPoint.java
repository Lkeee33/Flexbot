package com.amazon.rabbit.android.keyforbusiness.lockbox.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LockboxIngressPoint.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxIngressPoint;", "", "metricsAttribute", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMetricsAttribute", "()Ljava/lang/String;", "LOCKBOX_STOREFRONT_PHOTOS_NAVI", "LOCKBOX_UNLOCK_ERROR_LINK", "LOCKBOX_STORE_AVAILABILITY", "LOCKBOX_STOREFRONT_PHOTOS", "LOCKBOX_UNLOCK_INFORMATION", "LOCKBOX_UNLOCK", "LOCKBOX_UNLOCK_SUCCESS", "LOCKBOX_UNLOCK_ERROR", "LOCKBOX_PACKAGE_PLACEMENT", "LOCKBOX_KEY_RETURN", "LOCKBOX_CLOSE_CONFIRMATION", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LockboxIngressPoint {
    LOCKBOX_STOREFRONT_PHOTOS_NAVI("lockbox_storefront_photos_navi"),
    LOCKBOX_UNLOCK_ERROR_LINK("lockbox_unlock_error_link"),
    LOCKBOX_STORE_AVAILABILITY("lockbox_store_availability"),
    LOCKBOX_STOREFRONT_PHOTOS("lockbox_storefront_photos"),
    LOCKBOX_UNLOCK_INFORMATION("lockbox_unlock_information"),
    LOCKBOX_UNLOCK("lockbox_unlock"),
    LOCKBOX_UNLOCK_SUCCESS("lockbox_unlock_success"),
    LOCKBOX_UNLOCK_ERROR("lockbox_unlock_error"),
    LOCKBOX_PACKAGE_PLACEMENT("lockbox_package_placement"),
    LOCKBOX_KEY_RETURN("lockbox_key_return"),
    LOCKBOX_CLOSE_CONFIRMATION("lockbox_close_confirmation");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String metricsAttribute;

    LockboxIngressPoint(String str) {
        this.metricsAttribute = str;
    }

    public static EnumEntries<LockboxIngressPoint> getEntries() {
        return $ENTRIES;
    }

    public final String getMetricsAttribute() {
        return this.metricsAttribute;
    }
}
