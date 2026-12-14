package com.amazon.rabbit.android.presentation.setup;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RabbitDeviceAdministratorWeblab.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/setup/RabbitDeviceAdministratorWeblab;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "weblabId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "CACHED_PASSWORD_SUFFICIENCY", "getDefaultTreatment", "getType", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "getTag", "getName", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RabbitDeviceAdministratorWeblab implements WeblabId {
    CACHED_PASSWORD_SUFFICIENCY("RABBIT_ANDROID_CACHED_PASSWORD_SUFFICIENCY_1459864");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String weblabId;

    RabbitDeviceAdministratorWeblab(String str) {
        this.weblabId = str;
    }

    public static EnumEntries<RabbitDeviceAdministratorWeblab> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getDefaultTreatment() {
        return "C";
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getWeblabId() {
        return this.weblabId;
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
