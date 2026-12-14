package com.amazonaws.services.s3.internal;

import java.util.Date;

/* JADX INFO: loaded from: classes18.dex */
public interface ObjectRestoreResult {
    Boolean getOngoingRestore();

    Date getRestoreExpirationTime();

    void setOngoingRestore(boolean z2);

    void setRestoreExpirationTime(Date date);
}
