package com.amazon.rabbit.android.pioneer.api;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PioneerWeblab.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/PioneerWeblab;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "RABBIT_ANDROID_PIONEER", "RABBIT_ANDROID_PIONEER_ROUTE_ASSIGNMENT", "RABBIT_ANDROID_PIONEER_BLOCK_PLUS", "getDefaultTreatment", "getType", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "getTag", "getName", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PioneerWeblab implements WeblabId {
    RABBIT_ANDROID_PIONEER("RABBIT_ANDROID_PIONEER_1437151"),
    RABBIT_ANDROID_PIONEER_ROUTE_ASSIGNMENT("RABBIT_ANDROID_PIONEER_ROUTE_ASSIGNMENT_1438285"),
    RABBIT_ANDROID_PIONEER_BLOCK_PLUS("RABBIT_ANDROID_PIONEER_BLOCK_PLUS_1480112");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;

    PioneerWeblab(String str) {
        this.id = str;
    }

    public static EnumEntries<PioneerWeblab> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getDefaultTreatment() {
        return "C";
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getTag() {
        return name();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public WeblabClientType getType() {
        return WeblabClientType.LEGACY;
    }
}
