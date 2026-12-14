package com.amazon.ironhide.presentation.checkin.partner.helper;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRGeneratorContract.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JG\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorContract;", "", "title", "", "instructionTitleText", "instructionText", "qrCodeString", "qrCodeCaptionText", "hostScreenTag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getInstructionTitleText", "getInstructionText", "getQrCodeString", "getQrCodeCaptionText", "getHostScreenTag", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QRGeneratorContract {
    private final String hostScreenTag;
    private final String instructionText;
    private final String instructionTitleText;
    private final String qrCodeCaptionText;
    private final String qrCodeString;
    private final String title;

    public QRGeneratorContract(String title, String instructionTitleText, String instructionText, String qrCodeString, String str, String hostScreenTag) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(instructionTitleText, "instructionTitleText");
        Intrinsics.checkNotNullParameter(instructionText, "instructionText");
        Intrinsics.checkNotNullParameter(qrCodeString, "qrCodeString");
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        this.title = title;
        this.instructionTitleText = instructionTitleText;
        this.instructionText = instructionText;
        this.qrCodeString = qrCodeString;
        this.qrCodeCaptionText = str;
        this.hostScreenTag = hostScreenTag;
    }

    public static /* synthetic */ QRGeneratorContract copy$default(QRGeneratorContract qRGeneratorContract, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = qRGeneratorContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = qRGeneratorContract.instructionTitleText;
        }
        if ((i2 & 4) != 0) {
            str3 = qRGeneratorContract.instructionText;
        }
        if ((i2 & 8) != 0) {
            str4 = qRGeneratorContract.qrCodeString;
        }
        if ((i2 & 16) != 0) {
            str5 = qRGeneratorContract.qrCodeCaptionText;
        }
        if ((i2 & 32) != 0) {
            str6 = qRGeneratorContract.hostScreenTag;
        }
        String str7 = str5;
        String str8 = str6;
        return qRGeneratorContract.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstructionTitleText() {
        return this.instructionTitleText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInstructionText() {
        return this.instructionText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQrCodeString() {
        return this.qrCodeString;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getQrCodeCaptionText() {
        return this.qrCodeCaptionText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHostScreenTag() {
        return this.hostScreenTag;
    }

    public final QRGeneratorContract copy(String title, String instructionTitleText, String instructionText, String qrCodeString, String qrCodeCaptionText, String hostScreenTag) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(instructionTitleText, "instructionTitleText");
        Intrinsics.checkNotNullParameter(instructionText, "instructionText");
        Intrinsics.checkNotNullParameter(qrCodeString, "qrCodeString");
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        return new QRGeneratorContract(title, instructionTitleText, instructionText, qrCodeString, qrCodeCaptionText, hostScreenTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QRGeneratorContract)) {
            return false;
        }
        QRGeneratorContract qRGeneratorContract = (QRGeneratorContract) other;
        return Intrinsics.areEqual(this.title, qRGeneratorContract.title) && Intrinsics.areEqual(this.instructionTitleText, qRGeneratorContract.instructionTitleText) && Intrinsics.areEqual(this.instructionText, qRGeneratorContract.instructionText) && Intrinsics.areEqual(this.qrCodeString, qRGeneratorContract.qrCodeString) && Intrinsics.areEqual(this.qrCodeCaptionText, qRGeneratorContract.qrCodeCaptionText) && Intrinsics.areEqual(this.hostScreenTag, qRGeneratorContract.hostScreenTag);
    }

    public final String getHostScreenTag() {
        return this.hostScreenTag;
    }

    public final String getInstructionText() {
        return this.instructionText;
    }

    public final String getInstructionTitleText() {
        return this.instructionTitleText;
    }

    public final String getQrCodeCaptionText() {
        return this.qrCodeCaptionText;
    }

    public final String getQrCodeString() {
        return this.qrCodeString;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.instructionTitleText), 31, this.instructionText), 31, this.qrCodeString);
        String str = this.qrCodeCaptionText;
        return this.hostScreenTag.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.instructionTitleText;
        String str3 = this.instructionText;
        String str4 = this.qrCodeString;
        String str5 = this.qrCodeCaptionText;
        String str6 = this.hostScreenTag;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("QRGeneratorContract(title=", str, ", instructionTitleText=", str2, ", instructionText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", qrCodeString=", str4, ", qrCodeCaptionText=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", hostScreenTag=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
