package com.amazon.rabbit.android.shared.weblabs;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CommonWeblab.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/shared/weblabs/CommonWeblab;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "TORCH_PERSISTENCE", "OTP_ENCRYPTED_SHARED_PREFS_MIGRATION", "DISABLE_POD_EXIF_ATTACHMENT", "CAMERAX_ERRORS_FIX", "PROGRESS_DIALOG_OVERLAY", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CommonWeblab implements WeblabId {
    TORCH_PERSISTENCE("RABBIT_ANDROID_TAKE_PHOTO_TORCH_PERSISTENCE_1431871", null, 2, null),
    OTP_ENCRYPTED_SHARED_PREFS_MIGRATION("RABBIT_ANDROID_OTP_ENCRYPTED_SHARED_PREFS_MIGRATION_1438737", null, 2, null),
    DISABLE_POD_EXIF_ATTACHMENT("RABBIT_ANDROID_DISABLE_POD_EXIF_ATTACHMENT_1462936", null, 2, null),
    CAMERAX_ERRORS_FIX("RABBIT_ANDROID_CAMERAX_ERRORS_FIX_1479244", null, 2, null),
    PROGRESS_DIALOG_OVERLAY("RABBIT_ANDROID_PROGRESS_DIALOG_OVERLAY_1487702", null, 2, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;
    private final WeblabClientType type;

    CommonWeblab(String str, WeblabClientType weblabClientType) {
        this.id = str;
        this.type = weblabClientType;
    }

    /* synthetic */ CommonWeblab(String str, WeblabClientType weblabClientType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<CommonWeblab> getEntries() {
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
        return this.type;
    }
}
