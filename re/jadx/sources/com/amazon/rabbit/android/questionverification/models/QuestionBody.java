package com.amazon.rabbit.android.questionverification.models;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Question.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/models/QuestionBody;", "", "title", "", MetricsConstants.DESCRIPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAndroidQuestionVerification_release", "()Ljava/lang/String;", "getDescription$RabbitAndroidQuestionVerification_release", "component1", "component1$RabbitAndroidQuestionVerification_release", "component2", "component2$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionBody {
    private final String description;
    private final String title;

    public QuestionBody(String title, String description) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.title = title;
        this.description = description;
    }

    public static /* synthetic */ QuestionBody copy$default(QuestionBody questionBody, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = questionBody.title;
        }
        if ((i2 & 2) != 0) {
            str2 = questionBody.description;
        }
        return questionBody.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidQuestionVerification_release, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final QuestionBody copy(String title, String description) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        return new QuestionBody(title, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionBody)) {
            return false;
        }
        QuestionBody questionBody = (QuestionBody) other;
        return Intrinsics.areEqual(this.title, questionBody.title) && Intrinsics.areEqual(this.description, questionBody.description);
    }

    public final String getDescription$RabbitAndroidQuestionVerification_release() {
        return this.description;
    }

    public final String getTitle$RabbitAndroidQuestionVerification_release() {
        return this.title;
    }

    public int hashCode() {
        return this.description.hashCode() + (this.title.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("QuestionBody(title=", this.title, ", description=", this.description, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
