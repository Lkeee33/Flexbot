package com.amazon.rabbit.android.accesspoints.presentation.validatecountermanualcodeentry;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accesspoints.business.counters.WorkflowType;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateCounterManualCodeEntryContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010$\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b)J\u000e\u0010*\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b+J\u000e\u0010,\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b-J\u000e\u0010.\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b/J\u000e\u00100\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b1J\u000e\u00102\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b3J\u000e\u00104\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b5J\u000e\u00106\u001a\u00020\rHÀ\u0003¢\u0006\u0002\b7J\u000e\u00108\u001a\u00020\u000fHÀ\u0003¢\u0006\u0002\b9J\u0012\u0010:\u001a\u0004\u0018\u00010\rHÀ\u0003¢\u0006\u0004\b;\u0010\"J\u0088\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010=J\u0014\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010A\u001a\u00020\rHÖ\u0081\u0004J\n\u0010B\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0014\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0014\u0010\t\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0014\u0010\n\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0080\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"¨\u0006C"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/validatecountermanualcodeentry/ValidateCounterManualCodeEntryContract;", "", "title", "", "header", "codeDescription", "successMessage", "failureMessage", "supplementalText", "selectableText", "primaryButtonText", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "expectedCodeLength", "", "workflowType", "Lcom/amazon/rabbit/android/accesspoints/business/counters/WorkflowType;", "imageResourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/amazon/rabbit/android/accesspoints/business/counters/WorkflowType;Ljava/lang/Integer;)V", "getTitle$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getHeader$RabbitAndroidAccessPoints_release", "getCodeDescription$RabbitAndroidAccessPoints_release", "getSuccessMessage$RabbitAndroidAccessPoints_release", "getFailureMessage$RabbitAndroidAccessPoints_release", "getSupplementalText$RabbitAndroidAccessPoints_release", "getSelectableText$RabbitAndroidAccessPoints_release", "getPrimaryButtonText$RabbitAndroidAccessPoints_release", "getAccessPointId$RabbitAndroidAccessPoints_release", "getExpectedCodeLength$RabbitAndroidAccessPoints_release", "()I", "getWorkflowType$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/business/counters/WorkflowType;", "getImageResourceId$RabbitAndroidAccessPoints_release", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "component5", "component5$RabbitAndroidAccessPoints_release", "component6", "component6$RabbitAndroidAccessPoints_release", "component7", "component7$RabbitAndroidAccessPoints_release", "component8", "component8$RabbitAndroidAccessPoints_release", "component9", "component9$RabbitAndroidAccessPoints_release", "component10", "component10$RabbitAndroidAccessPoints_release", "component11", "component11$RabbitAndroidAccessPoints_release", "component12", "component12$RabbitAndroidAccessPoints_release", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/amazon/rabbit/android/accesspoints/business/counters/WorkflowType;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/accesspoints/presentation/validatecountermanualcodeentry/ValidateCounterManualCodeEntryContract;", "equals", "", "other", "hashCode", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateCounterManualCodeEntryContract {
    private final String accessPointId;
    private final String codeDescription;
    private final int expectedCodeLength;
    private final String failureMessage;
    private final String header;
    private final Integer imageResourceId;
    private final String primaryButtonText;
    private final String selectableText;
    private final String successMessage;
    private final String supplementalText;
    private final String title;
    private final WorkflowType workflowType;

    public ValidateCounterManualCodeEntryContract(String title, String header, String codeDescription, String successMessage, String failureMessage, String supplementalText, String selectableText, String primaryButtonText, String accessPointId, int i2, WorkflowType workflowType, Integer num) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(codeDescription, "codeDescription");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        Intrinsics.checkNotNullParameter(failureMessage, "failureMessage");
        Intrinsics.checkNotNullParameter(supplementalText, "supplementalText");
        Intrinsics.checkNotNullParameter(selectableText, "selectableText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.title = title;
        this.header = header;
        this.codeDescription = codeDescription;
        this.successMessage = successMessage;
        this.failureMessage = failureMessage;
        this.supplementalText = supplementalText;
        this.selectableText = selectableText;
        this.primaryButtonText = primaryButtonText;
        this.accessPointId = accessPointId;
        this.expectedCodeLength = i2;
        this.workflowType = workflowType;
        this.imageResourceId = num;
    }

    public static /* synthetic */ ValidateCounterManualCodeEntryContract copy$default(ValidateCounterManualCodeEntryContract validateCounterManualCodeEntryContract, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, WorkflowType workflowType, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = validateCounterManualCodeEntryContract.title;
        }
        if ((i3 & 2) != 0) {
            str2 = validateCounterManualCodeEntryContract.header;
        }
        if ((i3 & 4) != 0) {
            str3 = validateCounterManualCodeEntryContract.codeDescription;
        }
        if ((i3 & 8) != 0) {
            str4 = validateCounterManualCodeEntryContract.successMessage;
        }
        if ((i3 & 16) != 0) {
            str5 = validateCounterManualCodeEntryContract.failureMessage;
        }
        if ((i3 & 32) != 0) {
            str6 = validateCounterManualCodeEntryContract.supplementalText;
        }
        if ((i3 & 64) != 0) {
            str7 = validateCounterManualCodeEntryContract.selectableText;
        }
        if ((i3 & 128) != 0) {
            str8 = validateCounterManualCodeEntryContract.primaryButtonText;
        }
        if ((i3 & 256) != 0) {
            str9 = validateCounterManualCodeEntryContract.accessPointId;
        }
        if ((i3 & 512) != 0) {
            i2 = validateCounterManualCodeEntryContract.expectedCodeLength;
        }
        if ((i3 & 1024) != 0) {
            workflowType = validateCounterManualCodeEntryContract.workflowType;
        }
        if ((i3 & 2048) != 0) {
            num = validateCounterManualCodeEntryContract.imageResourceId;
        }
        WorkflowType workflowType2 = workflowType;
        Integer num2 = num;
        String str10 = str9;
        int i4 = i2;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        return validateCounterManualCodeEntryContract.copy(str, str2, str3, str4, str13, str14, str11, str12, str10, i4, workflowType2, num2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10$RabbitAndroidAccessPoints_release, reason: from getter */
    public final int getExpectedCodeLength() {
        return this.expectedCodeLength;
    }

    /* JADX INFO: renamed from: component11$RabbitAndroidAccessPoints_release, reason: from getter */
    public final WorkflowType getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component12$RabbitAndroidAccessPoints_release, reason: from getter */
    public final Integer getImageResourceId() {
        return this.imageResourceId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getCodeDescription() {
        return this.codeDescription;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getFailureMessage() {
        return this.failureMessage;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getSupplementalText() {
        return this.supplementalText;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getSelectableText() {
        return this.selectableText;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component9$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final ValidateCounterManualCodeEntryContract copy(String title, String header, String codeDescription, String successMessage, String failureMessage, String supplementalText, String selectableText, String primaryButtonText, String accessPointId, int expectedCodeLength, WorkflowType workflowType, Integer imageResourceId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(codeDescription, "codeDescription");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        Intrinsics.checkNotNullParameter(failureMessage, "failureMessage");
        Intrinsics.checkNotNullParameter(supplementalText, "supplementalText");
        Intrinsics.checkNotNullParameter(selectableText, "selectableText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new ValidateCounterManualCodeEntryContract(title, header, codeDescription, successMessage, failureMessage, supplementalText, selectableText, primaryButtonText, accessPointId, expectedCodeLength, workflowType, imageResourceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateCounterManualCodeEntryContract)) {
            return false;
        }
        ValidateCounterManualCodeEntryContract validateCounterManualCodeEntryContract = (ValidateCounterManualCodeEntryContract) other;
        return Intrinsics.areEqual(this.title, validateCounterManualCodeEntryContract.title) && Intrinsics.areEqual(this.header, validateCounterManualCodeEntryContract.header) && Intrinsics.areEqual(this.codeDescription, validateCounterManualCodeEntryContract.codeDescription) && Intrinsics.areEqual(this.successMessage, validateCounterManualCodeEntryContract.successMessage) && Intrinsics.areEqual(this.failureMessage, validateCounterManualCodeEntryContract.failureMessage) && Intrinsics.areEqual(this.supplementalText, validateCounterManualCodeEntryContract.supplementalText) && Intrinsics.areEqual(this.selectableText, validateCounterManualCodeEntryContract.selectableText) && Intrinsics.areEqual(this.primaryButtonText, validateCounterManualCodeEntryContract.primaryButtonText) && Intrinsics.areEqual(this.accessPointId, validateCounterManualCodeEntryContract.accessPointId) && this.expectedCodeLength == validateCounterManualCodeEntryContract.expectedCodeLength && this.workflowType == validateCounterManualCodeEntryContract.workflowType && Intrinsics.areEqual(this.imageResourceId, validateCounterManualCodeEntryContract.imageResourceId);
    }

    public final String getAccessPointId$RabbitAndroidAccessPoints_release() {
        return this.accessPointId;
    }

    public final String getCodeDescription$RabbitAndroidAccessPoints_release() {
        return this.codeDescription;
    }

    public final int getExpectedCodeLength$RabbitAndroidAccessPoints_release() {
        return this.expectedCodeLength;
    }

    public final String getFailureMessage$RabbitAndroidAccessPoints_release() {
        return this.failureMessage;
    }

    public final String getHeader$RabbitAndroidAccessPoints_release() {
        return this.header;
    }

    public final Integer getImageResourceId$RabbitAndroidAccessPoints_release() {
        return this.imageResourceId;
    }

    public final String getPrimaryButtonText$RabbitAndroidAccessPoints_release() {
        return this.primaryButtonText;
    }

    public final String getSelectableText$RabbitAndroidAccessPoints_release() {
        return this.selectableText;
    }

    public final String getSuccessMessage$RabbitAndroidAccessPoints_release() {
        return this.successMessage;
    }

    public final String getSupplementalText$RabbitAndroidAccessPoints_release() {
        return this.supplementalText;
    }

    public final String getTitle$RabbitAndroidAccessPoints_release() {
        return this.title;
    }

    public final WorkflowType getWorkflowType$RabbitAndroidAccessPoints_release() {
        return this.workflowType;
    }

    public int hashCode() {
        int iHashCode = (this.workflowType.hashCode() + F$$ExternalSyntheticOutline0.m(this.expectedCodeLength, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.header), 31, this.codeDescription), 31, this.successMessage), 31, this.failureMessage), 31, this.supplementalText), 31, this.selectableText), 31, this.primaryButtonText), 31, this.accessPointId), 31)) * 31;
        Integer num = this.imageResourceId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        String str = this.title;
        String str2 = this.header;
        String str3 = this.codeDescription;
        String str4 = this.successMessage;
        String str5 = this.failureMessage;
        String str6 = this.supplementalText;
        String str7 = this.selectableText;
        String str8 = this.primaryButtonText;
        String str9 = this.accessPointId;
        int i2 = this.expectedCodeLength;
        WorkflowType workflowType = this.workflowType;
        Integer num = this.imageResourceId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ValidateCounterManualCodeEntryContract(title=", str, ", header=", str2, ", codeDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", successMessage=", str4, ", failureMessage=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", supplementalText=", str6, ", selectableText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", primaryButtonText=", str8, ", accessPointId=");
        F$$ExternalSyntheticOutline3.m(i2, str9, ", expectedCodeLength=", ", workflowType=", sbM);
        sbM.append(workflowType);
        sbM.append(", imageResourceId=");
        sbM.append(num);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
