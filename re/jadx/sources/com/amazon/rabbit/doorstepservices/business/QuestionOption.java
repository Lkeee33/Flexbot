package com.amazon.rabbit.doorstepservices.business;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemQuestionsContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/QuestionOption;", "", "text", "", "isPrimary", "", "<init>", "(Ljava/lang/String;Z)V", "getText$RabbitAndroidDoorStepServices_release", "()Ljava/lang/String;", "isPrimary$RabbitAndroidDoorStepServices_release", "()Z", "setPrimary$RabbitAndroidDoorStepServices_release", "(Z)V", "component1", "component1$RabbitAndroidDoorStepServices_release", "component2", "component2$RabbitAndroidDoorStepServices_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionOption {
    private boolean isPrimary;
    private final String text;

    public QuestionOption(String text, boolean z2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.isPrimary = z2;
    }

    public /* synthetic */ QuestionOption(String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? false : z2);
    }

    public static /* synthetic */ QuestionOption copy$default(QuestionOption questionOption, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = questionOption.text;
        }
        if ((i2 & 2) != 0) {
            z2 = questionOption.isPrimary;
        }
        return questionOption.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    public final QuestionOption copy(String text, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new QuestionOption(text, isPrimary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionOption)) {
            return false;
        }
        QuestionOption questionOption = (QuestionOption) other;
        return Intrinsics.areEqual(this.text, questionOption.text) && this.isPrimary == questionOption.isPrimary;
    }

    public final String getText$RabbitAndroidDoorStepServices_release() {
        return this.text;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isPrimary) + (this.text.hashCode() * 31);
    }

    public final boolean isPrimary$RabbitAndroidDoorStepServices_release() {
        return this.isPrimary;
    }

    public final void setPrimary$RabbitAndroidDoorStepServices_release(boolean z2) {
        this.isPrimary = z2;
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("QuestionOption(text=", this.text, ", isPrimary=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isPrimary);
    }
}
