package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeDetails;", "", ExtendedNewsfeedRow.BODY, "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeBody;", "metaData", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeMetaData;", "<init>", "(Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeBody;Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeMetaData;)V", "getBody", "()Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeBody;", "getMetaData", "()Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeMetaData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TerminalNodeDetails {
    private final TerminalNodeBody body;
    private final TerminalNodeMetaData metaData;

    public TerminalNodeDetails(TerminalNodeBody body, TerminalNodeMetaData metaData) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.body = body;
        this.metaData = metaData;
    }

    public static /* synthetic */ TerminalNodeDetails copy$default(TerminalNodeDetails terminalNodeDetails, TerminalNodeBody terminalNodeBody, TerminalNodeMetaData terminalNodeMetaData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            terminalNodeBody = terminalNodeDetails.body;
        }
        if ((i2 & 2) != 0) {
            terminalNodeMetaData = terminalNodeDetails.metaData;
        }
        return terminalNodeDetails.copy(terminalNodeBody, terminalNodeMetaData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TerminalNodeBody getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TerminalNodeMetaData getMetaData() {
        return this.metaData;
    }

    public final TerminalNodeDetails copy(TerminalNodeBody body, TerminalNodeMetaData metaData) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        return new TerminalNodeDetails(body, metaData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TerminalNodeDetails)) {
            return false;
        }
        TerminalNodeDetails terminalNodeDetails = (TerminalNodeDetails) other;
        return Intrinsics.areEqual(this.body, terminalNodeDetails.body) && Intrinsics.areEqual(this.metaData, terminalNodeDetails.metaData);
    }

    public final TerminalNodeBody getBody() {
        return this.body;
    }

    public final TerminalNodeMetaData getMetaData() {
        return this.metaData;
    }

    public int hashCode() {
        return this.metaData.hashCode() + (this.body.hashCode() * 31);
    }

    public String toString() {
        return "TerminalNodeDetails(body=" + this.body + ", metaData=" + this.metaData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
