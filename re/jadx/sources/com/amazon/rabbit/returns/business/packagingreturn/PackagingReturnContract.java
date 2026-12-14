package com.amazon.rabbit.returns.business.packagingreturn;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.caverock.androidsvg.SVGParser;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackagingReturnContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001fJI\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\u0007\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\t\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnContract;", "", "title", "", "banner", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnNotification;", "header", ExtendedNewsfeedRow.BODY, SVGParser.XML_STYLESHEET_ATTR_MEDIA, "primaryButtonText", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnNotification;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitReturns_Kotlin_release", "()Ljava/lang/String;", "getBanner$RabbitReturns_Kotlin_release", "()Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnNotification;", "getHeader$RabbitReturns_Kotlin_release", "getBody$RabbitReturns_Kotlin_release", "getMedia$RabbitReturns_Kotlin_release", "getPrimaryButtonText$RabbitReturns_Kotlin_release", "component1", "component1$RabbitReturns_Kotlin_release", "component2", "component2$RabbitReturns_Kotlin_release", "component3", "component3$RabbitReturns_Kotlin_release", "component4", "component4$RabbitReturns_Kotlin_release", "component5", "component5$RabbitReturns_Kotlin_release", "component6", "component6$RabbitReturns_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackagingReturnContract {
    private final PackagingReturnNotification banner;
    private final String body;
    private final String header;
    private final String media;
    private final String primaryButtonText;
    private final String title;

    public PackagingReturnContract(String title, PackagingReturnNotification packagingReturnNotification, String header, String body, String str, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        this.title = title;
        this.banner = packagingReturnNotification;
        this.header = header;
        this.body = body;
        this.media = str;
        this.primaryButtonText = primaryButtonText;
    }

    public /* synthetic */ PackagingReturnContract(String str, PackagingReturnNotification packagingReturnNotification, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : packagingReturnNotification, str2, str3, (i2 & 16) != 0 ? null : str4, str5);
    }

    public static /* synthetic */ PackagingReturnContract copy$default(PackagingReturnContract packagingReturnContract, String str, PackagingReturnNotification packagingReturnNotification, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = packagingReturnContract.title;
        }
        if ((i2 & 2) != 0) {
            packagingReturnNotification = packagingReturnContract.banner;
        }
        if ((i2 & 4) != 0) {
            str2 = packagingReturnContract.header;
        }
        if ((i2 & 8) != 0) {
            str3 = packagingReturnContract.body;
        }
        if ((i2 & 16) != 0) {
            str4 = packagingReturnContract.media;
        }
        if ((i2 & 32) != 0) {
            str5 = packagingReturnContract.primaryButtonText;
        }
        String str6 = str4;
        String str7 = str5;
        return packagingReturnContract.copy(str, packagingReturnNotification, str2, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitReturns_Kotlin_release, reason: from getter */
    public final PackagingReturnNotification getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component3$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component4$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component5$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component6$RabbitReturns_Kotlin_release, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final PackagingReturnContract copy(String title, PackagingReturnNotification banner, String header, String body, String media, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        return new PackagingReturnContract(title, banner, header, body, media, primaryButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagingReturnContract)) {
            return false;
        }
        PackagingReturnContract packagingReturnContract = (PackagingReturnContract) other;
        return Intrinsics.areEqual(this.title, packagingReturnContract.title) && Intrinsics.areEqual(this.banner, packagingReturnContract.banner) && Intrinsics.areEqual(this.header, packagingReturnContract.header) && Intrinsics.areEqual(this.body, packagingReturnContract.body) && Intrinsics.areEqual(this.media, packagingReturnContract.media) && Intrinsics.areEqual(this.primaryButtonText, packagingReturnContract.primaryButtonText);
    }

    public final PackagingReturnNotification getBanner$RabbitReturns_Kotlin_release() {
        return this.banner;
    }

    public final String getBody$RabbitReturns_Kotlin_release() {
        return this.body;
    }

    public final String getHeader$RabbitReturns_Kotlin_release() {
        return this.header;
    }

    public final String getMedia$RabbitReturns_Kotlin_release() {
        return this.media;
    }

    public final String getPrimaryButtonText$RabbitReturns_Kotlin_release() {
        return this.primaryButtonText;
    }

    public final String getTitle$RabbitReturns_Kotlin_release() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        PackagingReturnNotification packagingReturnNotification = this.banner;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode + (packagingReturnNotification == null ? 0 : packagingReturnNotification.hashCode())) * 31, 31, this.header), 31, this.body);
        String str = this.media;
        return this.primaryButtonText.hashCode() + ((iM + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.title;
        PackagingReturnNotification packagingReturnNotification = this.banner;
        String str2 = this.header;
        String str3 = this.body;
        String str4 = this.media;
        String str5 = this.primaryButtonText;
        StringBuilder sb = new StringBuilder("PackagingReturnContract(title=");
        sb.append(str);
        sb.append(", banner=");
        sb.append(packagingReturnNotification);
        sb.append(", header=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", body=", str3, ", media=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str4, ", primaryButtonText=", str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
