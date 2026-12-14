package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeMetaData;", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/NodeMetaData;", "walkDecision", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/WalkDecision;", "evaluationExpression", "", "imageTags", "", "infoDataKeys", "<init>", "(Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/WalkDecision;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getWalkDecision", "()Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/WalkDecision;", "getEvaluationExpression", "()Ljava/lang/String;", "getImageTags", "()Ljava/util/List;", "getInfoDataKeys", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TerminalNodeMetaData extends NodeMetaData {
    private final String evaluationExpression;
    private final List<String> imageTags;
    private final List<String> infoDataKeys;
    private final WalkDecision walkDecision;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TerminalNodeMetaData(WalkDecision walkDecision, String str, List<String> list, List<String> list2) {
        super(null);
        Intrinsics.checkNotNullParameter(walkDecision, "walkDecision");
        this.walkDecision = walkDecision;
        this.evaluationExpression = str;
        this.imageTags = list;
        this.infoDataKeys = list2;
    }

    public /* synthetic */ TerminalNodeMetaData(WalkDecision walkDecision, String str, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(walkDecision, str, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TerminalNodeMetaData copy$default(TerminalNodeMetaData terminalNodeMetaData, WalkDecision walkDecision, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            walkDecision = terminalNodeMetaData.walkDecision;
        }
        if ((i2 & 2) != 0) {
            str = terminalNodeMetaData.evaluationExpression;
        }
        if ((i2 & 4) != 0) {
            list = terminalNodeMetaData.imageTags;
        }
        if ((i2 & 8) != 0) {
            list2 = terminalNodeMetaData.infoDataKeys;
        }
        return terminalNodeMetaData.copy(walkDecision, str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WalkDecision getWalkDecision() {
        return this.walkDecision;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEvaluationExpression() {
        return this.evaluationExpression;
    }

    public final List<String> component3() {
        return this.imageTags;
    }

    public final List<String> component4() {
        return this.infoDataKeys;
    }

    public final TerminalNodeMetaData copy(WalkDecision walkDecision, String evaluationExpression, List<String> imageTags, List<String> infoDataKeys) {
        Intrinsics.checkNotNullParameter(walkDecision, "walkDecision");
        return new TerminalNodeMetaData(walkDecision, evaluationExpression, imageTags, infoDataKeys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TerminalNodeMetaData)) {
            return false;
        }
        TerminalNodeMetaData terminalNodeMetaData = (TerminalNodeMetaData) other;
        return Intrinsics.areEqual(this.walkDecision, terminalNodeMetaData.walkDecision) && Intrinsics.areEqual(this.evaluationExpression, terminalNodeMetaData.evaluationExpression) && Intrinsics.areEqual(this.imageTags, terminalNodeMetaData.imageTags) && Intrinsics.areEqual(this.infoDataKeys, terminalNodeMetaData.infoDataKeys);
    }

    public final String getEvaluationExpression() {
        return this.evaluationExpression;
    }

    @Override // com.amazon.rabbit.android.questionverification.tasks.shim.translator.NodeMetaData
    public List<String> getImageTags() {
        return this.imageTags;
    }

    @Override // com.amazon.rabbit.android.questionverification.tasks.shim.translator.NodeMetaData
    public List<String> getInfoDataKeys() {
        return this.infoDataKeys;
    }

    public final WalkDecision getWalkDecision() {
        return this.walkDecision;
    }

    public int hashCode() {
        int iHashCode = this.walkDecision.hashCode() * 31;
        String str = this.evaluationExpression;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.imageTags;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.infoDataKeys;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        WalkDecision walkDecision = this.walkDecision;
        String str = this.evaluationExpression;
        List<String> list = this.imageTags;
        List<String> list2 = this.infoDataKeys;
        StringBuilder sb = new StringBuilder("TerminalNodeMetaData(walkDecision=");
        sb.append(walkDecision);
        sb.append(", evaluationExpression=");
        sb.append(str);
        sb.append(", imageTags=");
        return ArraySet$$ExternalSyntheticOutline0.m(sb, list, ", infoDataKeys=", list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
