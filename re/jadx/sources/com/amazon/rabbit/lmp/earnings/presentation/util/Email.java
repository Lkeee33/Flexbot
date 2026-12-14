package com.amazon.rabbit.lmp.earnings.presentation.util;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.content.Intent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Email.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001a\u00020\nJ\t\u0010\u000b\u001a\u00020\u0003HÂ\u0003J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÂ\u0003J1\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/util/Email;", "", "subject", "", ExtendedNewsfeedRow.BODY, "toAddress", "intentChooserTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmailIntent", "Landroid/content/Intent;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Email {
    private static final String EMAIL_TYPE = "message/rfc882";
    private final String body;
    private final String intentChooserTitle;
    private final String subject;
    private final String toAddress;

    public Email(String subject, String body, String toAddress, String intentChooserTitle) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(toAddress, "toAddress");
        Intrinsics.checkNotNullParameter(intentChooserTitle, "intentChooserTitle");
        this.subject = subject;
        this.body = body;
        this.toAddress = toAddress;
        this.intentChooserTitle = intentChooserTitle;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getSubject() {
        return this.subject;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getToAddress() {
        return this.toAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getIntentChooserTitle() {
        return this.intentChooserTitle;
    }

    public static /* synthetic */ Email copy$default(Email email, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = email.subject;
        }
        if ((i2 & 2) != 0) {
            str2 = email.body;
        }
        if ((i2 & 4) != 0) {
            str3 = email.toAddress;
        }
        if ((i2 & 8) != 0) {
            str4 = email.intentChooserTitle;
        }
        return email.copy(str, str2, str3, str4);
    }

    public final Email copy(String subject, String body, String toAddress, String intentChooserTitle) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(toAddress, "toAddress");
        Intrinsics.checkNotNullParameter(intentChooserTitle, "intentChooserTitle");
        return new Email(subject, body, toAddress, intentChooserTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Email)) {
            return false;
        }
        Email email = (Email) other;
        return Intrinsics.areEqual(this.subject, email.subject) && Intrinsics.areEqual(this.body, email.body) && Intrinsics.areEqual(this.toAddress, email.toAddress) && Intrinsics.areEqual(this.intentChooserTitle, email.intentChooserTitle);
    }

    public final Intent getEmailIntent() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{this.toAddress});
        intent.putExtra("android.intent.extra.SUBJECT", this.subject);
        intent.putExtra("android.intent.extra.TEXT", this.body);
        intent.setType(EMAIL_TYPE);
        Intent intentCreateChooser = Intent.createChooser(intent, this.intentChooserTitle);
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
        return intentCreateChooser;
    }

    public int hashCode() {
        return this.intentChooserTitle.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.subject.hashCode() * 31, 31, this.body), 31, this.toAddress);
    }

    public String toString() {
        String str = this.subject;
        String str2 = this.body;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Email(subject=", str, ", body=", str2, ", toAddress="), this.toAddress, ", intentChooserTitle=", this.intentChooserTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
