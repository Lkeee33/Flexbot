package com.amazon.rabbit.android.questionverification.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Question.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\r\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ \u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÀ\u0003¢\u0006\u0002\b\u0010J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/models/QuestionMetaData;", "", "type", "", "decisionTree", "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getType$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "getDecisionTree$RabbitAndroidQuestionVerification_release", "()Ljava/util/Map;", "component1", "component1$RabbitAndroidQuestionVerification_release", "component2", "component2$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionMetaData {
    private final Map<String, List<String>> decisionTree;
    private final String type;

    /* JADX WARN: Multi-variable type inference failed */
    public QuestionMetaData(String type, Map<String, ? extends List<String>> decisionTree) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(decisionTree, "decisionTree");
        this.type = type;
        this.decisionTree = decisionTree;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionMetaData copy$default(QuestionMetaData questionMetaData, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = questionMetaData.type;
        }
        if ((i2 & 2) != 0) {
            map = questionMetaData.decisionTree;
        }
        return questionMetaData.copy(str, map);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final Map<String, List<String>> component2$RabbitAndroidQuestionVerification_release() {
        return this.decisionTree;
    }

    public final QuestionMetaData copy(String type, Map<String, ? extends List<String>> decisionTree) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(decisionTree, "decisionTree");
        return new QuestionMetaData(type, decisionTree);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionMetaData)) {
            return false;
        }
        QuestionMetaData questionMetaData = (QuestionMetaData) other;
        return Intrinsics.areEqual(this.type, questionMetaData.type) && Intrinsics.areEqual(this.decisionTree, questionMetaData.decisionTree);
    }

    public final Map<String, List<String>> getDecisionTree$RabbitAndroidQuestionVerification_release() {
        return this.decisionTree;
    }

    public final String getType$RabbitAndroidQuestionVerification_release() {
        return this.type;
    }

    public int hashCode() {
        return this.decisionTree.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "QuestionMetaData(type=" + this.type + ", decisionTree=" + this.decisionTree + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
