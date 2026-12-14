package com.amazon.rds.alert;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rds.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RDSAlertHelper.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rds/alert/RDSAlertType;", "", "thumbnailImage", "", "<init>", "(Ljava/lang/String;II)V", "getThumbnailImage", "()I", "Error", "Warning", CommunicationMetricFailedReason.SUCCESS, "Informational", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RDSAlertType {
    Error(R.drawable.rds_alert_error),
    Warning(R.drawable.rds_alert_warning),
    Success(R.drawable.rds_alert_success),
    Informational(R.drawable.rds_alert_informational);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int thumbnailImage;

    RDSAlertType(int i2) {
        this.thumbnailImage = i2;
    }

    public static EnumEntries<RDSAlertType> getEntries() {
        return $ENTRIES;
    }

    public final int getThumbnailImage() {
        return this.thumbnailImage;
    }
}
