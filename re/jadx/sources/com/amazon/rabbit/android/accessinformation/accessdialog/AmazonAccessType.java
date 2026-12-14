package com.amazon.rabbit.android.accessinformation.accessdialog;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AccessModels.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/AmazonAccessType;", "", "<init>", "(Ljava/lang/String;I)V", "ONE_CLICK_ACCESS_WITH_ONE_CLICK_EXIT", "ONE_CLICK_ACCESS", "RING_TO_OPEN", "CITIBOX_ACCESS", "NONE", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AmazonAccessType {
    ONE_CLICK_ACCESS_WITH_ONE_CLICK_EXIT,
    ONE_CLICK_ACCESS,
    RING_TO_OPEN,
    CITIBOX_ACCESS,
    NONE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AmazonAccessType> getEntries() {
        return $ENTRIES;
    }
}
