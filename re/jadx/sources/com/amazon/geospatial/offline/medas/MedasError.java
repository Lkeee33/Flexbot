package com.amazon.geospatial.offline.medas;

import com.amazon.minerva.client.thirdparty.transport.UploadResult;
import com.amazon.rabbit.android.thirdpartylockers.model.hes.HesValidateErrorCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MedasError.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasError;", "", "errCode", "", "<init>", "(Ljava/lang/String;II)V", "getErrCode", "()I", "NONE", HesValidateErrorCode.INVALID_PAYLOAD, "UNAUTHORIZED", UploadResult.SERVER_ERROR, "NET_ERROR", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MedasError {
    NONE(0),
    INVALID_PAYLOAD(1),
    UNAUTHORIZED(2),
    SERVER_ERROR(3),
    NET_ERROR(4);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int errCode;

    MedasError(int i2) {
        this.errCode = i2;
    }

    public static EnumEntries<MedasError> getEntries() {
        return $ENTRIES;
    }

    public final int getErrCode() {
        return this.errCode;
    }
}
