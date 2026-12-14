package com.amazon.rabbit.android.securedelivery.performconsentcheck;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.customview.SecureDeliveryMedia;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.caverock.androidsvg.SVGParser;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformConsentCheckContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\"\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b#J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b%J\u0010\u0010&\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b)J\u000e\u0010*\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b+J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b-J\u000e\u0010.\u001a\u00020\fHÀ\u0003¢\u0006\u0002\b/J\u000e\u00100\u001a\u00020\u000eHÀ\u0003¢\u0006\u0002\b1J\u000e\u00102\u001a\u00020\u000eHÀ\u0003¢\u0006\u0002\b3J\u0010\u00104\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b5Ju\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u00107\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020:HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0014\u0010\t\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckContract;", "", "title", "", "banner", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;", SVGParser.XML_STYLESHEET_ATTR_MEDIA, "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "header", ExtendedNewsfeedRow.BODY, "checkBoxContent", "primaryAction", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckAction;", "disableBackAction", "", "waitForGarageUnlock", "waitingBanner", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckAction;ZZLcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;)V", "getTitle$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getBanner$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;", "getMedia$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "getHeader$RabbitAndroidSecureDelivery_release", "getBody$RabbitAndroidSecureDelivery_release", "getCheckBoxContent$RabbitAndroidSecureDelivery_release", "getPrimaryAction$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckAction;", "getDisableBackAction$RabbitAndroidSecureDelivery_release", "()Z", "getWaitForGarageUnlock$RabbitAndroidSecureDelivery_release", "getWaitingBanner$RabbitAndroidSecureDelivery_release", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "component4", "component4$RabbitAndroidSecureDelivery_release", "component5", "component5$RabbitAndroidSecureDelivery_release", "component6", "component6$RabbitAndroidSecureDelivery_release", "component7", "component7$RabbitAndroidSecureDelivery_release", "component8", "component8$RabbitAndroidSecureDelivery_release", "component9", "component9$RabbitAndroidSecureDelivery_release", "component10", "component10$RabbitAndroidSecureDelivery_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformConsentCheckContract {
    private final PerformConsentCheckNotification banner;
    private final String body;
    private final String checkBoxContent;
    private final boolean disableBackAction;
    private final String header;
    private final SecureDeliveryMedia media;
    private final PerformConsentCheckAction primaryAction;
    private final String title;
    private final boolean waitForGarageUnlock;
    private final PerformConsentCheckNotification waitingBanner;

    public PerformConsentCheckContract(String title, PerformConsentCheckNotification performConsentCheckNotification, SecureDeliveryMedia secureDeliveryMedia, String header, String body, String str, PerformConsentCheckAction primaryAction, boolean z2, boolean z3, PerformConsentCheckNotification performConsentCheckNotification2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryAction, "primaryAction");
        this.title = title;
        this.banner = performConsentCheckNotification;
        this.media = secureDeliveryMedia;
        this.header = header;
        this.body = body;
        this.checkBoxContent = str;
        this.primaryAction = primaryAction;
        this.disableBackAction = z2;
        this.waitForGarageUnlock = z3;
        this.waitingBanner = performConsentCheckNotification2;
    }

    public /* synthetic */ PerformConsentCheckContract(String str, PerformConsentCheckNotification performConsentCheckNotification, SecureDeliveryMedia secureDeliveryMedia, String str2, String str3, String str4, PerformConsentCheckAction performConsentCheckAction, boolean z2, boolean z3, PerformConsentCheckNotification performConsentCheckNotification2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, performConsentCheckNotification, secureDeliveryMedia, str2, str3, str4, performConsentCheckAction, z2, (i2 & 256) != 0 ? false : z3, (i2 & 512) != 0 ? null : performConsentCheckNotification2);
    }

    public static /* synthetic */ PerformConsentCheckContract copy$default(PerformConsentCheckContract performConsentCheckContract, String str, PerformConsentCheckNotification performConsentCheckNotification, SecureDeliveryMedia secureDeliveryMedia, String str2, String str3, String str4, PerformConsentCheckAction performConsentCheckAction, boolean z2, boolean z3, PerformConsentCheckNotification performConsentCheckNotification2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = performConsentCheckContract.title;
        }
        if ((i2 & 2) != 0) {
            performConsentCheckNotification = performConsentCheckContract.banner;
        }
        if ((i2 & 4) != 0) {
            secureDeliveryMedia = performConsentCheckContract.media;
        }
        if ((i2 & 8) != 0) {
            str2 = performConsentCheckContract.header;
        }
        if ((i2 & 16) != 0) {
            str3 = performConsentCheckContract.body;
        }
        if ((i2 & 32) != 0) {
            str4 = performConsentCheckContract.checkBoxContent;
        }
        if ((i2 & 64) != 0) {
            performConsentCheckAction = performConsentCheckContract.primaryAction;
        }
        if ((i2 & 128) != 0) {
            z2 = performConsentCheckContract.disableBackAction;
        }
        if ((i2 & 256) != 0) {
            z3 = performConsentCheckContract.waitForGarageUnlock;
        }
        if ((i2 & 512) != 0) {
            performConsentCheckNotification2 = performConsentCheckContract.waitingBanner;
        }
        boolean z4 = z3;
        PerformConsentCheckNotification performConsentCheckNotification3 = performConsentCheckNotification2;
        PerformConsentCheckAction performConsentCheckAction2 = performConsentCheckAction;
        boolean z5 = z2;
        String str5 = str3;
        String str6 = str4;
        return performConsentCheckContract.copy(str, performConsentCheckNotification, secureDeliveryMedia, str2, str5, str6, performConsentCheckAction2, z5, z4, performConsentCheckNotification3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final PerformConsentCheckNotification getWaitingBanner() {
        return this.waitingBanner;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final PerformConsentCheckNotification getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final SecureDeliveryMedia getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getCheckBoxContent() {
        return this.checkBoxContent;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final PerformConsentCheckAction getPrimaryAction() {
        return this.primaryAction;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getDisableBackAction() {
        return this.disableBackAction;
    }

    /* JADX INFO: renamed from: component9$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getWaitForGarageUnlock() {
        return this.waitForGarageUnlock;
    }

    public final PerformConsentCheckContract copy(String title, PerformConsentCheckNotification banner, SecureDeliveryMedia media, String header, String body, String checkBoxContent, PerformConsentCheckAction primaryAction, boolean disableBackAction, boolean waitForGarageUnlock, PerformConsentCheckNotification waitingBanner) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryAction, "primaryAction");
        return new PerformConsentCheckContract(title, banner, media, header, body, checkBoxContent, primaryAction, disableBackAction, waitForGarageUnlock, waitingBanner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformConsentCheckContract)) {
            return false;
        }
        PerformConsentCheckContract performConsentCheckContract = (PerformConsentCheckContract) other;
        return Intrinsics.areEqual(this.title, performConsentCheckContract.title) && Intrinsics.areEqual(this.banner, performConsentCheckContract.banner) && Intrinsics.areEqual(this.media, performConsentCheckContract.media) && Intrinsics.areEqual(this.header, performConsentCheckContract.header) && Intrinsics.areEqual(this.body, performConsentCheckContract.body) && Intrinsics.areEqual(this.checkBoxContent, performConsentCheckContract.checkBoxContent) && Intrinsics.areEqual(this.primaryAction, performConsentCheckContract.primaryAction) && this.disableBackAction == performConsentCheckContract.disableBackAction && this.waitForGarageUnlock == performConsentCheckContract.waitForGarageUnlock && Intrinsics.areEqual(this.waitingBanner, performConsentCheckContract.waitingBanner);
    }

    public final PerformConsentCheckNotification getBanner$RabbitAndroidSecureDelivery_release() {
        return this.banner;
    }

    public final String getBody$RabbitAndroidSecureDelivery_release() {
        return this.body;
    }

    public final String getCheckBoxContent$RabbitAndroidSecureDelivery_release() {
        return this.checkBoxContent;
    }

    public final boolean getDisableBackAction$RabbitAndroidSecureDelivery_release() {
        return this.disableBackAction;
    }

    public final String getHeader$RabbitAndroidSecureDelivery_release() {
        return this.header;
    }

    public final SecureDeliveryMedia getMedia$RabbitAndroidSecureDelivery_release() {
        return this.media;
    }

    public final PerformConsentCheckAction getPrimaryAction$RabbitAndroidSecureDelivery_release() {
        return this.primaryAction;
    }

    public final String getTitle$RabbitAndroidSecureDelivery_release() {
        return this.title;
    }

    public final boolean getWaitForGarageUnlock$RabbitAndroidSecureDelivery_release() {
        return this.waitForGarageUnlock;
    }

    public final PerformConsentCheckNotification getWaitingBanner$RabbitAndroidSecureDelivery_release() {
        return this.waitingBanner;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        PerformConsentCheckNotification performConsentCheckNotification = this.banner;
        int iHashCode2 = (iHashCode + (performConsentCheckNotification == null ? 0 : performConsentCheckNotification.hashCode())) * 31;
        SecureDeliveryMedia secureDeliveryMedia = this.media;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode2 + (secureDeliveryMedia == null ? 0 : secureDeliveryMedia.hashCode())) * 31, 31, this.header), 31, this.body);
        String str = this.checkBoxContent;
        int iM2 = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.primaryAction.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.disableBackAction), 31, this.waitForGarageUnlock);
        PerformConsentCheckNotification performConsentCheckNotification2 = this.waitingBanner;
        return iM2 + (performConsentCheckNotification2 != null ? performConsentCheckNotification2.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        PerformConsentCheckNotification performConsentCheckNotification = this.banner;
        SecureDeliveryMedia secureDeliveryMedia = this.media;
        String str2 = this.header;
        String str3 = this.body;
        String str4 = this.checkBoxContent;
        PerformConsentCheckAction performConsentCheckAction = this.primaryAction;
        boolean z2 = this.disableBackAction;
        boolean z3 = this.waitForGarageUnlock;
        PerformConsentCheckNotification performConsentCheckNotification2 = this.waitingBanner;
        StringBuilder sb = new StringBuilder("PerformConsentCheckContract(title=");
        sb.append(str);
        sb.append(", banner=");
        sb.append(performConsentCheckNotification);
        sb.append(", media=");
        sb.append(secureDeliveryMedia);
        sb.append(", header=");
        sb.append(str2);
        sb.append(", body=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", checkBoxContent=", str4, ", primaryAction=");
        sb.append(performConsentCheckAction);
        sb.append(", disableBackAction=");
        sb.append(z2);
        sb.append(", waitForGarageUnlock=");
        sb.append(z3);
        sb.append(", waitingBanner=");
        sb.append(performConsentCheckNotification2);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
