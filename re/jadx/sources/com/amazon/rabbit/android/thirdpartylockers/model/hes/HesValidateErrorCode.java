package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import kotlin.Metadata;

/* JADX INFO: compiled from: HesReasonCodes.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/HesValidateErrorCode;", "", "<init>", "()V", HesValidateErrorCode.INVALID_QR_CODE, "", HesValidateErrorCode.INVALID_PAYLOAD, "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HesValidateErrorCode {
    public static final HesValidateErrorCode INSTANCE = new HesValidateErrorCode();
    public static final String INVALID_PAYLOAD = "INVALID_PAYLOAD";
    public static final String INVALID_QR_CODE = "INVALID_QR_CODE";

    private HesValidateErrorCode() {
    }
}
