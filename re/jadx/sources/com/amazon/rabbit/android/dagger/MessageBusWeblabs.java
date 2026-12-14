package com.amazon.rabbit.android.dagger;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.platform.messagebus.processors.PublishProcessor;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MessageBusWeblabs.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/dagger/MessageBusWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "CONSUMER_AUTO_RESTART", PublishProcessor.PUBLISH_TIMEOUT_WEBLAB, "MB_GZIP_DECOMPRESSION_SIZE_LIMIT", "MB_MESSAGEBUS_FIXES", "getDefaultTreatment", "getType", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "getTag", "getName", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MessageBusWeblabs implements WeblabId {
    CONSUMER_AUTO_RESTART("RABBIT_ANDROID_MESSAGE_BUS_CONSUMER_AUTO_RESTART_1445140"),
    MB_PUBLISH_TIMEOUT("RABBIT_ANDROID_MB_PUBLISH_TIMEOUT_1450381"),
    MB_GZIP_DECOMPRESSION_SIZE_LIMIT("MB_GZIP_DECOMPRESSION_SIZE_LIMIT_1465921"),
    MB_MESSAGEBUS_FIXES("RABBIT_ANDROID_MESSAGEBUS_FIXES_1493779");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;

    MessageBusWeblabs(String str) {
        this.id = str;
    }

    public static EnumEntries<MessageBusWeblabs> getEntries() {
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
