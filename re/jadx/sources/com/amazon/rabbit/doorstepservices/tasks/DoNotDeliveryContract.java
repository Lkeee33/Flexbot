package com.amazon.rabbit.doorstepservices.tasks;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DoNotDeliveryContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/tasks/DoNotDeliveryContract;", "", "topImage", "", "headerText", "contentText", "enableBackpress", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getTopImage", "()Ljava/lang/String;", "getHeaderText", "getContentText", "getEnableBackpress", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DoNotDeliveryContract {
    private final String contentText;
    private final boolean enableBackpress;
    private final String headerText;
    private final String topImage;

    public DoNotDeliveryContract(String topImage, String headerText, String contentText, boolean z2) {
        Intrinsics.checkNotNullParameter(topImage, "topImage");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        this.topImage = topImage;
        this.headerText = headerText;
        this.contentText = contentText;
        this.enableBackpress = z2;
    }

    public /* synthetic */ DoNotDeliveryContract(String str, String str2, String str3, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? true : z2);
    }

    public static /* synthetic */ DoNotDeliveryContract copy$default(DoNotDeliveryContract doNotDeliveryContract, String str, String str2, String str3, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = doNotDeliveryContract.topImage;
        }
        if ((i2 & 2) != 0) {
            str2 = doNotDeliveryContract.headerText;
        }
        if ((i2 & 4) != 0) {
            str3 = doNotDeliveryContract.contentText;
        }
        if ((i2 & 8) != 0) {
            z2 = doNotDeliveryContract.enableBackpress;
        }
        return doNotDeliveryContract.copy(str, str2, str3, z2);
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
    public final boolean getEnableBackpress() {
        return this.enableBackpress;
    }

    public final DoNotDeliveryContract copy(String topImage, String headerText, String contentText, boolean enableBackpress) {
        Intrinsics.checkNotNullParameter(topImage, "topImage");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        return new DoNotDeliveryContract(topImage, headerText, contentText, enableBackpress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoNotDeliveryContract)) {
            return false;
        }
        DoNotDeliveryContract doNotDeliveryContract = (DoNotDeliveryContract) other;
        return Intrinsics.areEqual(this.topImage, doNotDeliveryContract.topImage) && Intrinsics.areEqual(this.headerText, doNotDeliveryContract.headerText) && Intrinsics.areEqual(this.contentText, doNotDeliveryContract.contentText) && this.enableBackpress == doNotDeliveryContract.enableBackpress;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final boolean getEnableBackpress() {
        return this.enableBackpress;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final String getTopImage() {
        return this.topImage;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enableBackpress) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.topImage.hashCode() * 31, 31, this.headerText), 31, this.contentText);
    }

    public String toString() {
        String str = this.topImage;
        String str2 = this.headerText;
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(this.contentText, ", enableBackpress=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("DoNotDeliveryContract(topImage=", str, ", headerText=", str2, ", contentText="), this.enableBackpress);
    }
}
