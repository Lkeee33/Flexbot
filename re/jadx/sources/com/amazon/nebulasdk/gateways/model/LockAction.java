package com.amazon.nebulasdk.gateways.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockAction.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0010\u001a\u00020\rH\u0016R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0011"}, d2 = {"Lcom/amazon/nebulasdk/gateways/model/LockAction;", "Lcom/amazon/nebulasdk/gateways/model/Action;", "", "<init>", "(Ljava/lang/String;I)V", "PRECHECK", "LOCK", "UNLOCK", "END_ACCESS", "GET_STATUS", "REQUEST_ILOQ_TOKEN", "REQUEST_CITIBOX_PAYLOAD", "actionType", "", "getActionType", "()Ljava/lang/String;", "getName", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LockAction implements Action {
    PRECHECK,
    LOCK,
    UNLOCK,
    END_ACCESS,
    GET_STATUS,
    REQUEST_ILOQ_TOKEN,
    REQUEST_CITIBOX_PAYLOAD;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<LockAction> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.nebulasdk.gateways.model.Action
    public String getActionType() {
        Intrinsics.checkNotNullExpressionValue("LockAction", "getSimpleName(...)");
        return "LockAction";
    }

    @Override // com.amazon.nebulasdk.gateways.model.Action
    public String getName() {
        return name();
    }
}
