package com.amazon.rabbit.android.accesspoints.presentation.presentgenericcontent;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentGenericELockerPluralBodyContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/presentgenericcontent/PresentGenericELockerPluralBodyContract;", "", "title", "", "quantity", "", "header", "pluralBody", "caption", "primaryButtonTitle", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getQuantity", "()I", "getHeader", "getPluralBody", "getCaption", "getPrimaryButtonTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentGenericELockerPluralBodyContract {
    private final String caption;
    private final String header;
    private final String pluralBody;
    private final String primaryButtonTitle;
    private final int quantity;
    private final String title;

    public PresentGenericELockerPluralBodyContract(String title, int i2, String header, String pluralBody, String caption, String primaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(pluralBody, "pluralBody");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        this.title = title;
        this.quantity = i2;
        this.header = header;
        this.pluralBody = pluralBody;
        this.caption = caption;
        this.primaryButtonTitle = primaryButtonTitle;
    }

    public static /* synthetic */ PresentGenericELockerPluralBodyContract copy$default(PresentGenericELockerPluralBodyContract presentGenericELockerPluralBodyContract, String str, int i2, String str2, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = presentGenericELockerPluralBodyContract.title;
        }
        if ((i3 & 2) != 0) {
            i2 = presentGenericELockerPluralBodyContract.quantity;
        }
        if ((i3 & 4) != 0) {
            str2 = presentGenericELockerPluralBodyContract.header;
        }
        if ((i3 & 8) != 0) {
            str3 = presentGenericELockerPluralBodyContract.pluralBody;
        }
        if ((i3 & 16) != 0) {
            str4 = presentGenericELockerPluralBodyContract.caption;
        }
        if ((i3 & 32) != 0) {
            str5 = presentGenericELockerPluralBodyContract.primaryButtonTitle;
        }
        String str6 = str4;
        String str7 = str5;
        return presentGenericELockerPluralBodyContract.copy(str, i2, str2, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPluralBody() {
        return this.pluralBody;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final PresentGenericELockerPluralBodyContract copy(String title, int quantity, String header, String pluralBody, String caption, String primaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(pluralBody, "pluralBody");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        return new PresentGenericELockerPluralBodyContract(title, quantity, header, pluralBody, caption, primaryButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentGenericELockerPluralBodyContract)) {
            return false;
        }
        PresentGenericELockerPluralBodyContract presentGenericELockerPluralBodyContract = (PresentGenericELockerPluralBodyContract) other;
        return Intrinsics.areEqual(this.title, presentGenericELockerPluralBodyContract.title) && this.quantity == presentGenericELockerPluralBodyContract.quantity && Intrinsics.areEqual(this.header, presentGenericELockerPluralBodyContract.header) && Intrinsics.areEqual(this.pluralBody, presentGenericELockerPluralBodyContract.pluralBody) && Intrinsics.areEqual(this.caption, presentGenericELockerPluralBodyContract.caption) && Intrinsics.areEqual(this.primaryButtonTitle, presentGenericELockerPluralBodyContract.primaryButtonTitle);
    }

    public final String getCaption() {
        return this.caption;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getPluralBody() {
        return this.pluralBody;
    }

    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.primaryButtonTitle.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.quantity, this.title.hashCode() * 31, 31), 31, this.header), 31, this.pluralBody), 31, this.caption);
    }

    public String toString() {
        String str = this.title;
        int i2 = this.quantity;
        String str2 = this.header;
        String str3 = this.pluralBody;
        String str4 = this.caption;
        String str5 = this.primaryButtonTitle;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "PresentGenericELockerPluralBodyContract(title=", str, ", quantity=", ", header=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", pluralBody=", str3, ", caption=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str4, ", primaryButtonTitle=", str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
