package com.amazon.nebulasdk.operationmanagers;

import kotlin.Metadata;

/* JADX INFO: compiled from: UnlockFailureReasonCodes.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/UnlockFailureReasonCodes;", "", "<init>", "()V", "MISSING_SECRET_KEY", "", "MISSING_UNIQUE_IDS", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnlockFailureReasonCodes {
    public static final UnlockFailureReasonCodes INSTANCE = new UnlockFailureReasonCodes();
    public static final String MISSING_SECRET_KEY = "Missing secret key";
    public static final String MISSING_UNIQUE_IDS = "Missing unique IDs";

    private UnlockFailureReasonCodes() {
    }
}
