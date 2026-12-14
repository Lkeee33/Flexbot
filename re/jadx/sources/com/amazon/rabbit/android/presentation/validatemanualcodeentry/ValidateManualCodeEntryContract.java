package com.amazon.rabbit.android.presentation.validatemanualcodeentry;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateManualCodeEntryContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010 \u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b!J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b#J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b)J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b+J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b-J\u000e\u0010.\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b/J\u000e\u00100\u001a\u00020\fHÀ\u0003¢\u0006\u0002\b1J\u0012\u00102\u001a\u0004\u0018\u00010\fHÀ\u0003¢\u0006\u0004\b3\u0010\u001dJ\u000e\u00104\u001a\u00020\fHÀ\u0003¢\u0006\u0002\b5J\u0086\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u00107J\u0014\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020\fHÖ\u0081\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0014\u0010\n\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000e\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001b¨\u0006="}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "", "title", "", "header", "codeDescription", "successMessage", "failureMessage", "supplementalText", "selectableText", "primaryButtonText", "codeMaxLength", "", "imageResourceId", "inputType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;I)V", "getTitle$RabbitAndroidCommon_release", "()Ljava/lang/String;", "getHeader$RabbitAndroidCommon_release", "getCodeDescription$RabbitAndroidCommon_release", "getSuccessMessage$RabbitAndroidCommon_release", "getFailureMessage$RabbitAndroidCommon_release", "getSupplementalText$RabbitAndroidCommon_release", "getSelectableText$RabbitAndroidCommon_release", "getPrimaryButtonText$RabbitAndroidCommon_release", "getCodeMaxLength$RabbitAndroidCommon_release", "()I", "getImageResourceId$RabbitAndroidCommon_release", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInputType$RabbitAndroidCommon_release", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "component4", "component4$RabbitAndroidCommon_release", "component5", "component5$RabbitAndroidCommon_release", "component6", "component6$RabbitAndroidCommon_release", "component7", "component7$RabbitAndroidCommon_release", "component8", "component8$RabbitAndroidCommon_release", "component9", "component9$RabbitAndroidCommon_release", "component10", "component10$RabbitAndroidCommon_release", "component11", "component11$RabbitAndroidCommon_release", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;I)Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "equals", "", "other", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateManualCodeEntryContract {
    public static final int $stable = 0;
    private final String codeDescription;
    private final int codeMaxLength;
    private final String failureMessage;
    private final String header;
    private final Integer imageResourceId;
    private final int inputType;
    private final String primaryButtonText;
    private final String selectableText;
    private final String successMessage;
    private final String supplementalText;
    private final String title;

    public ValidateManualCodeEntryContract(String title, String str, String str2, String successMessage, String failureMessage, String str3, String str4, String primaryButtonText, int i2, Integer num, int i3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        Intrinsics.checkNotNullParameter(failureMessage, "failureMessage");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        this.title = title;
        this.header = str;
        this.codeDescription = str2;
        this.successMessage = successMessage;
        this.failureMessage = failureMessage;
        this.supplementalText = str3;
        this.selectableText = str4;
        this.primaryButtonText = primaryButtonText;
        this.codeMaxLength = i2;
        this.imageResourceId = num;
        this.inputType = i3;
    }

    public /* synthetic */ ValidateManualCodeEntryContract(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, Integer num, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, i2, num, (i4 & 1024) != 0 ? 145 : i3);
    }

    public static /* synthetic */ ValidateManualCodeEntryContract copy$default(ValidateManualCodeEntryContract validateManualCodeEntryContract, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, Integer num, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = validateManualCodeEntryContract.title;
        }
        if ((i4 & 2) != 0) {
            str2 = validateManualCodeEntryContract.header;
        }
        if ((i4 & 4) != 0) {
            str3 = validateManualCodeEntryContract.codeDescription;
        }
        if ((i4 & 8) != 0) {
            str4 = validateManualCodeEntryContract.successMessage;
        }
        if ((i4 & 16) != 0) {
            str5 = validateManualCodeEntryContract.failureMessage;
        }
        if ((i4 & 32) != 0) {
            str6 = validateManualCodeEntryContract.supplementalText;
        }
        if ((i4 & 64) != 0) {
            str7 = validateManualCodeEntryContract.selectableText;
        }
        if ((i4 & 128) != 0) {
            str8 = validateManualCodeEntryContract.primaryButtonText;
        }
        if ((i4 & 256) != 0) {
            i2 = validateManualCodeEntryContract.codeMaxLength;
        }
        if ((i4 & 512) != 0) {
            num = validateManualCodeEntryContract.imageResourceId;
        }
        if ((i4 & 1024) != 0) {
            i3 = validateManualCodeEntryContract.inputType;
        }
        Integer num2 = num;
        int i5 = i3;
        String str9 = str8;
        int i6 = i2;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return validateManualCodeEntryContract.copy(str, str2, str13, str4, str12, str10, str11, str9, i6, num2, i5);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10$RabbitAndroidCommon_release, reason: from getter */
    public final Integer getImageResourceId() {
        return this.imageResourceId;
    }

    /* JADX INFO: renamed from: component11$RabbitAndroidCommon_release, reason: from getter */
    public final int getInputType() {
        return this.inputType;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidCommon_release, reason: from getter */
    public final String getCodeDescription() {
        return this.codeDescription;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidCommon_release, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidCommon_release, reason: from getter */
    public final String getFailureMessage() {
        return this.failureMessage;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidCommon_release, reason: from getter */
    public final String getSupplementalText() {
        return this.supplementalText;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidCommon_release, reason: from getter */
    public final String getSelectableText() {
        return this.selectableText;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidCommon_release, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component9$RabbitAndroidCommon_release, reason: from getter */
    public final int getCodeMaxLength() {
        return this.codeMaxLength;
    }

    public final ValidateManualCodeEntryContract copy(String title, String header, String codeDescription, String successMessage, String failureMessage, String supplementalText, String selectableText, String primaryButtonText, int codeMaxLength, Integer imageResourceId, int inputType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        Intrinsics.checkNotNullParameter(failureMessage, "failureMessage");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        return new ValidateManualCodeEntryContract(title, header, codeDescription, successMessage, failureMessage, supplementalText, selectableText, primaryButtonText, codeMaxLength, imageResourceId, inputType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateManualCodeEntryContract)) {
            return false;
        }
        ValidateManualCodeEntryContract validateManualCodeEntryContract = (ValidateManualCodeEntryContract) other;
        return Intrinsics.areEqual(this.title, validateManualCodeEntryContract.title) && Intrinsics.areEqual(this.header, validateManualCodeEntryContract.header) && Intrinsics.areEqual(this.codeDescription, validateManualCodeEntryContract.codeDescription) && Intrinsics.areEqual(this.successMessage, validateManualCodeEntryContract.successMessage) && Intrinsics.areEqual(this.failureMessage, validateManualCodeEntryContract.failureMessage) && Intrinsics.areEqual(this.supplementalText, validateManualCodeEntryContract.supplementalText) && Intrinsics.areEqual(this.selectableText, validateManualCodeEntryContract.selectableText) && Intrinsics.areEqual(this.primaryButtonText, validateManualCodeEntryContract.primaryButtonText) && this.codeMaxLength == validateManualCodeEntryContract.codeMaxLength && Intrinsics.areEqual(this.imageResourceId, validateManualCodeEntryContract.imageResourceId) && this.inputType == validateManualCodeEntryContract.inputType;
    }

    public final String getCodeDescription$RabbitAndroidCommon_release() {
        return this.codeDescription;
    }

    public final int getCodeMaxLength$RabbitAndroidCommon_release() {
        return this.codeMaxLength;
    }

    public final String getFailureMessage$RabbitAndroidCommon_release() {
        return this.failureMessage;
    }

    public final String getHeader$RabbitAndroidCommon_release() {
        return this.header;
    }

    public final Integer getImageResourceId$RabbitAndroidCommon_release() {
        return this.imageResourceId;
    }

    public final int getInputType$RabbitAndroidCommon_release() {
        return this.inputType;
    }

    public final String getPrimaryButtonText$RabbitAndroidCommon_release() {
        return this.primaryButtonText;
    }

    public final String getSelectableText$RabbitAndroidCommon_release() {
        return this.selectableText;
    }

    public final String getSuccessMessage$RabbitAndroidCommon_release() {
        return this.successMessage;
    }

    public final String getSupplementalText$RabbitAndroidCommon_release() {
        return this.supplementalText;
    }

    public final String getTitle$RabbitAndroidCommon_release() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.header;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.codeDescription;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.successMessage), 31, this.failureMessage);
        String str3 = this.supplementalText;
        int iHashCode3 = (iM + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectableText;
        int iM2 = F$$ExternalSyntheticOutline0.m(this.codeMaxLength, c$$ExternalSyntheticOutline0.m((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.primaryButtonText), 31);
        Integer num = this.imageResourceId;
        return Integer.hashCode(this.inputType) + ((iM2 + (num != null ? num.hashCode() : 0)) * 31);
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
        int i2 = this.codeMaxLength;
        Integer num = this.imageResourceId;
        int i3 = this.inputType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ValidateManualCodeEntryContract(title=", str, ", header=", str2, ", codeDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", successMessage=", str4, ", failureMessage=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", supplementalText=", str6, ", selectableText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", primaryButtonText=", str8, ", codeMaxLength=");
        sbM.append(i2);
        sbM.append(", imageResourceId=");
        sbM.append(num);
        sbM.append(", inputType=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i3, sbM);
    }
}
