package com.amazon.rabbit.doorstepservices.tasks;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcknowledgementContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/tasks/AcknowledgementContract;", "", "topImage", "", "headerText", "contentText", "acknowledgementText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTopImage", "()Ljava/lang/String;", "getHeaderText", "getContentText", "getAcknowledgementText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AcknowledgementContract {
    private final String acknowledgementText;
    private final String contentText;
    private final String headerText;
    private final String topImage;

    public AcknowledgementContract(String topImage, String headerText, String contentText, String acknowledgementText) {
        Intrinsics.checkNotNullParameter(topImage, "topImage");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        Intrinsics.checkNotNullParameter(acknowledgementText, "acknowledgementText");
        this.topImage = topImage;
        this.headerText = headerText;
        this.contentText = contentText;
        this.acknowledgementText = acknowledgementText;
    }

    public static /* synthetic */ AcknowledgementContract copy$default(AcknowledgementContract acknowledgementContract, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = acknowledgementContract.topImage;
        }
        if ((i2 & 2) != 0) {
            str2 = acknowledgementContract.headerText;
        }
        if ((i2 & 4) != 0) {
            str3 = acknowledgementContract.contentText;
        }
        if ((i2 & 8) != 0) {
            str4 = acknowledgementContract.acknowledgementText;
        }
        return acknowledgementContract.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopImage() {
        return this.topImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentText() {
        return this.contentText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAcknowledgementText() {
        return this.acknowledgementText;
    }

    public final AcknowledgementContract copy(String topImage, String headerText, String contentText, String acknowledgementText) {
        Intrinsics.checkNotNullParameter(topImage, "topImage");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        Intrinsics.checkNotNullParameter(acknowledgementText, "acknowledgementText");
        return new AcknowledgementContract(topImage, headerText, contentText, acknowledgementText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcknowledgementContract)) {
            return false;
        }
        AcknowledgementContract acknowledgementContract = (AcknowledgementContract) other;
        return Intrinsics.areEqual(this.topImage, acknowledgementContract.topImage) && Intrinsics.areEqual(this.headerText, acknowledgementContract.headerText) && Intrinsics.areEqual(this.contentText, acknowledgementContract.contentText) && Intrinsics.areEqual(this.acknowledgementText, acknowledgementContract.acknowledgementText);
    }

    public final String getAcknowledgementText() {
        return this.acknowledgementText;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final String getTopImage() {
        return this.topImage;
    }

    public int hashCode() {
        return this.acknowledgementText.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.topImage.hashCode() * 31, 31, this.headerText), 31, this.contentText);
    }

    public String toString() {
        String str = this.topImage;
        String str2 = this.headerText;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AcknowledgementContract(topImage=", str, ", headerText=", str2, ", contentText="), this.contentText, ", acknowledgementText=", this.acknowledgementText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
