package com.amazon.rabbit.android.accessinformation.api.model;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AccessLevel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\u0003J\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/model/AccessLevel;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ACCESS_CODES, "", "amazonAccess", "<init>", "(Ljava/lang/String;IZZ)V", "NONE", "ACCESS_CODES", "AMAZON_ACCESS", "ACCESS_CODES_AND_AMAZON_ACCESS", "hasNone", "hasAccessCodes", "hasAmazonAccess", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AccessLevel {
    NONE(false, false),
    ACCESS_CODES(true, false),
    AMAZON_ACCESS(false, true),
    ACCESS_CODES_AND_AMAZON_ACCESS(true, true);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final boolean accessCodes;
    private final boolean amazonAccess;

    AccessLevel(boolean z2, boolean z3) {
        this.accessCodes = z2;
        this.amazonAccess = z3;
    }

    public static EnumEntries<AccessLevel> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: hasAccessCodes, reason: from getter */
    public final boolean getAccessCodes() {
        return this.accessCodes;
    }

    /* JADX INFO: renamed from: hasAmazonAccess, reason: from getter */
    public final boolean getAmazonAccess() {
        return this.amazonAccess;
    }

    public final boolean hasNone() {
        return (this.accessCodes || this.amazonAccess) ? false : true;
    }
}
