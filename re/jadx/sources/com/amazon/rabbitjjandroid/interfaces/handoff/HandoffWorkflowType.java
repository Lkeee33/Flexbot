package com.amazon.rabbitjjandroid.interfaces.handoff;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandoffIntentContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffWorkflowType;", "", "typeId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTypeId", "()Ljava/lang/String;", "GEOFENCE_OVERRIDE", "SIGNATURE_CAPTURE", "SIGNATURE_WITHDRAW", "SCAN_SCREEN", "UNKNOWN", "Companion", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum HandoffWorkflowType {
    GEOFENCE_OVERRIDE("geofence_override"),
    SIGNATURE_CAPTURE("signature_capture"),
    SIGNATURE_WITHDRAW("signature_withdraw"),
    SCAN_SCREEN("scan_screen"),
    UNKNOWN("unknown");

    private final String typeId;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: HandoffIntentContract.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffWorkflowType$Companion;", "", "<init>", "()V", "fromTypeId", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffWorkflowType;", "typeId", "", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HandoffWorkflowType fromTypeId(String typeId) {
            HandoffWorkflowType next;
            Intrinsics.checkNotNullParameter(typeId, "typeId");
            Iterator<HandoffWorkflowType> it = HandoffWorkflowType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getTypeId(), typeId));
            HandoffWorkflowType handoffWorkflowType = next;
            return handoffWorkflowType == null ? HandoffWorkflowType.UNKNOWN : handoffWorkflowType;
        }
    }

    HandoffWorkflowType(String str) {
        this.typeId = str;
    }

    public static EnumEntries<HandoffWorkflowType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeId() {
        return this.typeId;
    }
}
