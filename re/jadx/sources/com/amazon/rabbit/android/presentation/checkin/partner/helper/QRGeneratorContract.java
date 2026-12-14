package com.amazon.rabbit.android.presentation.checkin.partner.helper;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRGeneratorContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorContract;", "", "title", "", "instructionTitleText", "instructionText", "qrCodeString", "qrCodeCaptionText", "", "hostScreenTag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getInstructionTitleText", "getInstructionText", "getQrCodeString", "getQrCodeCaptionText", "()Ljava/lang/CharSequence;", "getHostScreenTag", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QRGeneratorContract {
    public static final int $stable = 8;
    private final String hostScreenTag;
    private final String instructionText;
    private final String instructionTitleText;
    private final CharSequence qrCodeCaptionText;
    private final String qrCodeString;
    private final String title;

    public QRGeneratorContract(String title, String instructionTitleText, String instructionText, String qrCodeString, CharSequence charSequence, String hostScreenTag) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(instructionTitleText, "instructionTitleText");
        Intrinsics.checkNotNullParameter(instructionText, "instructionText");
        Intrinsics.checkNotNullParameter(qrCodeString, "qrCodeString");
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        this.title = title;
        this.instructionTitleText = instructionTitleText;
        this.instructionText = instructionText;
        this.qrCodeString = qrCodeString;
        this.qrCodeCaptionText = charSequence;
        this.hostScreenTag = hostScreenTag;
    }

    public static /* synthetic */ QRGeneratorContract copy$default(QRGeneratorContract qRGeneratorContract, String str, String str2, String str3, String str4, CharSequence charSequence, String str5, int i2, Object obj) {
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
            charSequence = qRGeneratorContract.qrCodeCaptionText;
        }
        if ((i2 & 32) != 0) {
            str5 = qRGeneratorContract.hostScreenTag;
        }
        CharSequence charSequence2 = charSequence;
        String str6 = str5;
        return qRGeneratorContract.copy(str, str2, str3, str4, charSequence2, str6);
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
    public final CharSequence getQrCodeCaptionText() {
        return this.qrCodeCaptionText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHostScreenTag() {
        return this.hostScreenTag;
    }

    public final QRGeneratorContract copy(String title, String instructionTitleText, String instructionText, String qrCodeString, CharSequence qrCodeCaptionText, String hostScreenTag) {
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

    public final CharSequence getQrCodeCaptionText() {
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
        CharSequence charSequence = this.qrCodeCaptionText;
        return this.hostScreenTag.hashCode() + ((iM + (charSequence == null ? 0 : charSequence.hashCode())) * 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.instructionTitleText;
        String str3 = this.instructionText;
        String str4 = this.qrCodeString;
        CharSequence charSequence = this.qrCodeCaptionText;
        String str5 = this.hostScreenTag;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("QRGeneratorContract(title=", str, ", instructionTitleText=", str2, ", instructionText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", qrCodeString=", str4, ", qrCodeCaptionText=");
        sbM.append((Object) charSequence);
        sbM.append(", hostScreenTag=");
        sbM.append(str5);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
