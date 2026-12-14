package com.amazon.rabbit.doorstepservices.business.exchange.assessment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersistedEVCOutcomePayload.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/assessment/Test1ExecutionResultDocumentPayload;", "", "intField", "", "stringField", "", "<init>", "(ILjava/lang/String;)V", "getIntField", "()I", "getStringField", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Test1ExecutionResultDocumentPayload {
    private final int intField;
    private final String stringField;

    public Test1ExecutionResultDocumentPayload(int i2, String stringField) {
        Intrinsics.checkNotNullParameter(stringField, "stringField");
        this.intField = i2;
        this.stringField = stringField;
    }

    public static /* synthetic */ Test1ExecutionResultDocumentPayload copy$default(Test1ExecutionResultDocumentPayload test1ExecutionResultDocumentPayload, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = test1ExecutionResultDocumentPayload.intField;
        }
        if ((i3 & 2) != 0) {
            str = test1ExecutionResultDocumentPayload.stringField;
        }
        return test1ExecutionResultDocumentPayload.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIntField() {
        return this.intField;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStringField() {
        return this.stringField;
    }

    public final Test1ExecutionResultDocumentPayload copy(int intField, String stringField) {
        Intrinsics.checkNotNullParameter(stringField, "stringField");
        return new Test1ExecutionResultDocumentPayload(intField, stringField);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Test1ExecutionResultDocumentPayload)) {
            return false;
        }
        Test1ExecutionResultDocumentPayload test1ExecutionResultDocumentPayload = (Test1ExecutionResultDocumentPayload) other;
        return this.intField == test1ExecutionResultDocumentPayload.intField && Intrinsics.areEqual(this.stringField, test1ExecutionResultDocumentPayload.stringField);
    }

    public final int getIntField() {
        return this.intField;
    }

    public final String getStringField() {
        return this.stringField;
    }

    public int hashCode() {
        return this.stringField.hashCode() + (Integer.hashCode(this.intField) * 31);
    }

    public String toString() {
        return ReactNativeHost$$ExternalSyntheticLambda0.m(this.intField, "Test1ExecutionResultDocumentPayload(intField=", ", stringField=", this.stringField, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
