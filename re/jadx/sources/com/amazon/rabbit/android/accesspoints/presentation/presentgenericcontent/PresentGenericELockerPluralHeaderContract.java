package com.amazon.rabbit.android.accesspoints.presentation.presentgenericcontent;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentGenericELockerPluralHeaderContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/presentgenericcontent/PresentGenericELockerPluralHeaderContract;", "", "title", "", "quantity", "", "pluralHeader", ExtendedNewsfeedRow.BODY, "caption", "primaryButtonTitle", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getQuantity", "()I", "getPluralHeader", "getBody", "getCaption", "getPrimaryButtonTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentGenericELockerPluralHeaderContract {
    private final String body;
    private final String caption;
    private final String pluralHeader;
    private final String primaryButtonTitle;
    private final int quantity;
    private final String title;

    public PresentGenericELockerPluralHeaderContract(String title, int i2, String pluralHeader, String body, String caption, String primaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pluralHeader, "pluralHeader");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        this.title = title;
        this.quantity = i2;
        this.pluralHeader = pluralHeader;
        this.body = body;
        this.caption = caption;
        this.primaryButtonTitle = primaryButtonTitle;
    }

    public static /* synthetic */ PresentGenericELockerPluralHeaderContract copy$default(PresentGenericELockerPluralHeaderContract presentGenericELockerPluralHeaderContract, String str, int i2, String str2, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = presentGenericELockerPluralHeaderContract.title;
        }
        if ((i3 & 2) != 0) {
            i2 = presentGenericELockerPluralHeaderContract.quantity;
        }
        if ((i3 & 4) != 0) {
            str2 = presentGenericELockerPluralHeaderContract.pluralHeader;
        }
        if ((i3 & 8) != 0) {
            str3 = presentGenericELockerPluralHeaderContract.body;
        }
        if ((i3 & 16) != 0) {
            str4 = presentGenericELockerPluralHeaderContract.caption;
        }
        if ((i3 & 32) != 0) {
            str5 = presentGenericELockerPluralHeaderContract.primaryButtonTitle;
        }
        String str6 = str4;
        String str7 = str5;
        return presentGenericELockerPluralHeaderContract.copy(str, i2, str2, str3, str6, str7);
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
    public final String getPluralHeader() {
        return this.pluralHeader;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final PresentGenericELockerPluralHeaderContract copy(String title, int quantity, String pluralHeader, String body, String caption, String primaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pluralHeader, "pluralHeader");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        return new PresentGenericELockerPluralHeaderContract(title, quantity, pluralHeader, body, caption, primaryButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentGenericELockerPluralHeaderContract)) {
            return false;
        }
        PresentGenericELockerPluralHeaderContract presentGenericELockerPluralHeaderContract = (PresentGenericELockerPluralHeaderContract) other;
        return Intrinsics.areEqual(this.title, presentGenericELockerPluralHeaderContract.title) && this.quantity == presentGenericELockerPluralHeaderContract.quantity && Intrinsics.areEqual(this.pluralHeader, presentGenericELockerPluralHeaderContract.pluralHeader) && Intrinsics.areEqual(this.body, presentGenericELockerPluralHeaderContract.body) && Intrinsics.areEqual(this.caption, presentGenericELockerPluralHeaderContract.caption) && Intrinsics.areEqual(this.primaryButtonTitle, presentGenericELockerPluralHeaderContract.primaryButtonTitle);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final String getPluralHeader() {
        return this.pluralHeader;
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
        return this.primaryButtonTitle.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.quantity, this.title.hashCode() * 31, 31), 31, this.pluralHeader), 31, this.body), 31, this.caption);
    }

    public String toString() {
        String str = this.title;
        int i2 = this.quantity;
        String str2 = this.pluralHeader;
        String str3 = this.body;
        String str4 = this.caption;
        String str5 = this.primaryButtonTitle;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "PresentGenericELockerPluralHeaderContract(title=", str, ", quantity=", ", pluralHeader=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", body=", str3, ", caption=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str4, ", primaryButtonTitle=", str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
