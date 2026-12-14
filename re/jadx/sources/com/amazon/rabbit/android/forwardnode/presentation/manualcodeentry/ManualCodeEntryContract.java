package com.amazon.rabbit.android.forwardnode.presentation.manualcodeentry;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualCodeEntryContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\"\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b#J\u000e\u0010$\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b%J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b)J\u000e\u0010*\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b+J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b-J\u000e\u0010.\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b/J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b1J\u000e\u00102\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b3J\u000e\u00104\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b5J\u000e\u00106\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b7J\u0012\u00108\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0004\b9\u0010 J\u008e\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010;J\u0014\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010?\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010@\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0014\u0010\n\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0014\u0010\f\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0014\u0010\r\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 ¨\u0006A"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/manualcodeentry/ManualCodeEntryContract;", "", "codeDescription", "", "failureMessage", "header", "inputType", "", "primaryButtonText", "selectableText", "successMessage", "supplementalText", "title", "expectedManualEntry", "workflowType", "imageResourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getCodeDescription$RabbitForwardNode_Kotlin_release", "()Ljava/lang/String;", "getFailureMessage$RabbitForwardNode_Kotlin_release", "getHeader$RabbitForwardNode_Kotlin_release", "getInputType$RabbitForwardNode_Kotlin_release", "()I", "getPrimaryButtonText$RabbitForwardNode_Kotlin_release", "getSelectableText$RabbitForwardNode_Kotlin_release", "getSuccessMessage$RabbitForwardNode_Kotlin_release", "getSupplementalText$RabbitForwardNode_Kotlin_release", "getTitle$RabbitForwardNode_Kotlin_release", "getExpectedManualEntry$RabbitForwardNode_Kotlin_release", "getWorkflowType$RabbitForwardNode_Kotlin_release", "getImageResourceId$RabbitForwardNode_Kotlin_release", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component1$RabbitForwardNode_Kotlin_release", "component2", "component2$RabbitForwardNode_Kotlin_release", "component3", "component3$RabbitForwardNode_Kotlin_release", "component4", "component4$RabbitForwardNode_Kotlin_release", "component5", "component5$RabbitForwardNode_Kotlin_release", "component6", "component6$RabbitForwardNode_Kotlin_release", "component7", "component7$RabbitForwardNode_Kotlin_release", "component8", "component8$RabbitForwardNode_Kotlin_release", "component9", "component9$RabbitForwardNode_Kotlin_release", "component10", "component10$RabbitForwardNode_Kotlin_release", "component11", "component11$RabbitForwardNode_Kotlin_release", "component12", "component12$RabbitForwardNode_Kotlin_release", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/forwardnode/presentation/manualcodeentry/ManualCodeEntryContract;", "equals", "", "other", "hashCode", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManualCodeEntryContract {
    private final String codeDescription;
    private final String expectedManualEntry;
    private final String failureMessage;
    private final String header;
    private final Integer imageResourceId;
    private final int inputType;
    private final String primaryButtonText;
    private final String selectableText;
    private final String successMessage;
    private final String supplementalText;
    private final String title;
    private final String workflowType;

    public ManualCodeEntryContract(String codeDescription, String failureMessage, String str, int i2, String primaryButtonText, String str2, String successMessage, String str3, String title, String expectedManualEntry, String workflowType, Integer num) {
        Intrinsics.checkNotNullParameter(codeDescription, "codeDescription");
        Intrinsics.checkNotNullParameter(failureMessage, "failureMessage");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(expectedManualEntry, "expectedManualEntry");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.codeDescription = codeDescription;
        this.failureMessage = failureMessage;
        this.header = str;
        this.inputType = i2;
        this.primaryButtonText = primaryButtonText;
        this.selectableText = str2;
        this.successMessage = successMessage;
        this.supplementalText = str3;
        this.title = title;
        this.expectedManualEntry = expectedManualEntry;
        this.workflowType = workflowType;
        this.imageResourceId = num;
    }

    public static /* synthetic */ ManualCodeEntryContract copy$default(ManualCodeEntryContract manualCodeEntryContract, String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = manualCodeEntryContract.codeDescription;
        }
        if ((i3 & 2) != 0) {
            str2 = manualCodeEntryContract.failureMessage;
        }
        if ((i3 & 4) != 0) {
            str3 = manualCodeEntryContract.header;
        }
        if ((i3 & 8) != 0) {
            i2 = manualCodeEntryContract.inputType;
        }
        if ((i3 & 16) != 0) {
            str4 = manualCodeEntryContract.primaryButtonText;
        }
        if ((i3 & 32) != 0) {
            str5 = manualCodeEntryContract.selectableText;
        }
        if ((i3 & 64) != 0) {
            str6 = manualCodeEntryContract.successMessage;
        }
        if ((i3 & 128) != 0) {
            str7 = manualCodeEntryContract.supplementalText;
        }
        if ((i3 & 256) != 0) {
            str8 = manualCodeEntryContract.title;
        }
        if ((i3 & 512) != 0) {
            str9 = manualCodeEntryContract.expectedManualEntry;
        }
        if ((i3 & 1024) != 0) {
            str10 = manualCodeEntryContract.workflowType;
        }
        if ((i3 & 2048) != 0) {
            num = manualCodeEntryContract.imageResourceId;
        }
        String str11 = str10;
        Integer num2 = num;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str4;
        String str17 = str5;
        return manualCodeEntryContract.copy(str, str2, str3, i2, str16, str17, str14, str15, str12, str13, str11, num2);
    }

    /* JADX INFO: renamed from: component1$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getCodeDescription() {
        return this.codeDescription;
    }

    /* JADX INFO: renamed from: component10$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getExpectedManualEntry() {
        return this.expectedManualEntry;
    }

    /* JADX INFO: renamed from: component11$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component12$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final Integer getImageResourceId() {
        return this.imageResourceId;
    }

    /* JADX INFO: renamed from: component2$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getFailureMessage() {
        return this.failureMessage;
    }

    /* JADX INFO: renamed from: component3$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component4$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final int getInputType() {
        return this.inputType;
    }

    /* JADX INFO: renamed from: component5$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component6$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getSelectableText() {
        return this.selectableText;
    }

    /* JADX INFO: renamed from: component7$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    /* JADX INFO: renamed from: component8$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getSupplementalText() {
        return this.supplementalText;
    }

    /* JADX INFO: renamed from: component9$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final ManualCodeEntryContract copy(String codeDescription, String failureMessage, String header, int inputType, String primaryButtonText, String selectableText, String successMessage, String supplementalText, String title, String expectedManualEntry, String workflowType, Integer imageResourceId) {
        Intrinsics.checkNotNullParameter(codeDescription, "codeDescription");
        Intrinsics.checkNotNullParameter(failureMessage, "failureMessage");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(expectedManualEntry, "expectedManualEntry");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new ManualCodeEntryContract(codeDescription, failureMessage, header, inputType, primaryButtonText, selectableText, successMessage, supplementalText, title, expectedManualEntry, workflowType, imageResourceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualCodeEntryContract)) {
            return false;
        }
        ManualCodeEntryContract manualCodeEntryContract = (ManualCodeEntryContract) other;
        return Intrinsics.areEqual(this.codeDescription, manualCodeEntryContract.codeDescription) && Intrinsics.areEqual(this.failureMessage, manualCodeEntryContract.failureMessage) && Intrinsics.areEqual(this.header, manualCodeEntryContract.header) && this.inputType == manualCodeEntryContract.inputType && Intrinsics.areEqual(this.primaryButtonText, manualCodeEntryContract.primaryButtonText) && Intrinsics.areEqual(this.selectableText, manualCodeEntryContract.selectableText) && Intrinsics.areEqual(this.successMessage, manualCodeEntryContract.successMessage) && Intrinsics.areEqual(this.supplementalText, manualCodeEntryContract.supplementalText) && Intrinsics.areEqual(this.title, manualCodeEntryContract.title) && Intrinsics.areEqual(this.expectedManualEntry, manualCodeEntryContract.expectedManualEntry) && Intrinsics.areEqual(this.workflowType, manualCodeEntryContract.workflowType) && Intrinsics.areEqual(this.imageResourceId, manualCodeEntryContract.imageResourceId);
    }

    public final String getCodeDescription$RabbitForwardNode_Kotlin_release() {
        return this.codeDescription;
    }

    public final String getExpectedManualEntry$RabbitForwardNode_Kotlin_release() {
        return this.expectedManualEntry;
    }

    public final String getFailureMessage$RabbitForwardNode_Kotlin_release() {
        return this.failureMessage;
    }

    public final String getHeader$RabbitForwardNode_Kotlin_release() {
        return this.header;
    }

    public final Integer getImageResourceId$RabbitForwardNode_Kotlin_release() {
        return this.imageResourceId;
    }

    public final int getInputType$RabbitForwardNode_Kotlin_release() {
        return this.inputType;
    }

    public final String getPrimaryButtonText$RabbitForwardNode_Kotlin_release() {
        return this.primaryButtonText;
    }

    public final String getSelectableText$RabbitForwardNode_Kotlin_release() {
        return this.selectableText;
    }

    public final String getSuccessMessage$RabbitForwardNode_Kotlin_release() {
        return this.successMessage;
    }

    public final String getSupplementalText$RabbitForwardNode_Kotlin_release() {
        return this.supplementalText;
    }

    public final String getTitle$RabbitForwardNode_Kotlin_release() {
        return this.title;
    }

    public final String getWorkflowType$RabbitForwardNode_Kotlin_release() {
        return this.workflowType;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.codeDescription.hashCode() * 31, 31, this.failureMessage);
        String str = this.header;
        int iM2 = c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.inputType, (iM + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.primaryButtonText);
        String str2 = this.selectableText;
        int iM3 = c$$ExternalSyntheticOutline0.m((iM2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.successMessage);
        String str3 = this.supplementalText;
        int iM4 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.title), 31, this.expectedManualEntry), 31, this.workflowType);
        Integer num = this.imageResourceId;
        return iM4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.codeDescription;
        String str2 = this.failureMessage;
        String str3 = this.header;
        int i2 = this.inputType;
        String str4 = this.primaryButtonText;
        String str5 = this.selectableText;
        String str6 = this.successMessage;
        String str7 = this.supplementalText;
        String str8 = this.title;
        String str9 = this.expectedManualEntry;
        String str10 = this.workflowType;
        Integer num = this.imageResourceId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ManualCodeEntryContract(codeDescription=", str, ", failureMessage=", str2, ", header=");
        F$$ExternalSyntheticOutline3.m(i2, str3, ", inputType=", ", primaryButtonText=", sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", selectableText=", str5, ", successMessage=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str6, ", supplementalText=", str7, ", title=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str8, ", expectedManualEntry=", str9, ", workflowType=");
        sbM.append(str10);
        sbM.append(", imageResourceId=");
        sbM.append(num);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
