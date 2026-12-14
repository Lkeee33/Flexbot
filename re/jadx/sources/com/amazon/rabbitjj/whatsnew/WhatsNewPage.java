package com.amazon.rabbitjj.whatsnew;

import a.c$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import androidx.annotation.DrawableRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WhatsNewContent.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbitjj/whatsnew/WhatsNewPage;", "", "title", "", ExtendedNewsfeedRow.BODY, "bitmap", "Landroid/graphics/Bitmap;", "imageRes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;I)V", "getTitle", "()Ljava/lang/String;", "getBody", "getBitmap", "()Landroid/graphics/Bitmap;", "getImageRes", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WhatsNewPage {
    private final Bitmap bitmap;
    private final String body;
    private final int imageRes;
    private final String title;

    public WhatsNewPage(String title, String body, Bitmap bitmap, @DrawableRes int i2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        this.title = title;
        this.body = body;
        this.bitmap = bitmap;
        this.imageRes = i2;
    }

    public /* synthetic */ WhatsNewPage(String str, String str2, Bitmap bitmap, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : bitmap, (i3 & 8) != 0 ? 0 : i2);
    }

    public static /* synthetic */ WhatsNewPage copy$default(WhatsNewPage whatsNewPage, String str, String str2, Bitmap bitmap, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = whatsNewPage.title;
        }
        if ((i3 & 2) != 0) {
            str2 = whatsNewPage.body;
        }
        if ((i3 & 4) != 0) {
            bitmap = whatsNewPage.bitmap;
        }
        if ((i3 & 8) != 0) {
            i2 = whatsNewPage.imageRes;
        }
        return whatsNewPage.copy(str, str2, bitmap, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getImageRes() {
        return this.imageRes;
    }

    public final WhatsNewPage copy(String title, String body, Bitmap bitmap, @DrawableRes int imageRes) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        return new WhatsNewPage(title, body, bitmap, imageRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsNewPage)) {
            return false;
        }
        WhatsNewPage whatsNewPage = (WhatsNewPage) other;
        return Intrinsics.areEqual(this.title, whatsNewPage.title) && Intrinsics.areEqual(this.body, whatsNewPage.body) && Intrinsics.areEqual(this.bitmap, whatsNewPage.bitmap) && this.imageRes == whatsNewPage.imageRes;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final String getBody() {
        return this.body;
    }

    public final int getImageRes() {
        return this.imageRes;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.body);
        Bitmap bitmap = this.bitmap;
        return Integer.hashCode(this.imageRes) + ((iM + (bitmap == null ? 0 : bitmap.hashCode())) * 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.body;
        Bitmap bitmap = this.bitmap;
        int i2 = this.imageRes;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("WhatsNewPage(title=", str, ", body=", str2, ", bitmap=");
        sbM.append(bitmap);
        sbM.append(", imageRes=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
