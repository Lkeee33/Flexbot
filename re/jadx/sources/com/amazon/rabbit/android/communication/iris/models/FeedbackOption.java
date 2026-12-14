package com.amazon.rabbit.android.communication.iris.models;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nB=\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/FeedbackOption;", "", "identifier", "", "text", "subtext", "iconName", "next", "thumbnailBase64", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "getText", "getSubtext", "getIconName", "getNext", "getThumbnailBase64", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackOption {

    @SerializedName("iconName")
    private final String iconName;

    @SerializedName("identifier")
    private final String identifier;

    @SerializedName("next")
    private final String next;

    @SerializedName("subtext")
    private final String subtext;

    @SerializedName("text")
    private final String text;

    @SerializedName("thumbnailBase64")
    private final String thumbnailBase64;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackOption(String identifier, String text, String str, String str2, String str3) {
        this(identifier, text, str, str2, str3, null);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public /* synthetic */ FeedbackOption(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public FeedbackOption(String identifier, String text, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(text, "text");
        this.identifier = identifier;
        this.text = text;
        this.subtext = str;
        this.iconName = str2;
        this.next = str3;
        this.thumbnailBase64 = str4;
    }

    public /* synthetic */ FeedbackOption(String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6);
    }

    public static /* synthetic */ FeedbackOption copy$default(FeedbackOption feedbackOption, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = feedbackOption.identifier;
        }
        if ((i2 & 2) != 0) {
            str2 = feedbackOption.text;
        }
        if ((i2 & 4) != 0) {
            str3 = feedbackOption.subtext;
        }
        if ((i2 & 8) != 0) {
            str4 = feedbackOption.iconName;
        }
        if ((i2 & 16) != 0) {
            str5 = feedbackOption.next;
        }
        if ((i2 & 32) != 0) {
            str6 = feedbackOption.thumbnailBase64;
        }
        String str7 = str5;
        String str8 = str6;
        return feedbackOption.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconName() {
        return this.iconName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNext() {
        return this.next;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getThumbnailBase64() {
        return this.thumbnailBase64;
    }

    public final FeedbackOption copy(String identifier, String text, String subtext, String iconName, String next, String thumbnailBase64) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(text, "text");
        return new FeedbackOption(identifier, text, subtext, iconName, next, thumbnailBase64);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackOption)) {
            return false;
        }
        FeedbackOption feedbackOption = (FeedbackOption) other;
        return Intrinsics.areEqual(this.identifier, feedbackOption.identifier) && Intrinsics.areEqual(this.text, feedbackOption.text) && Intrinsics.areEqual(this.subtext, feedbackOption.subtext) && Intrinsics.areEqual(this.iconName, feedbackOption.iconName) && Intrinsics.areEqual(this.next, feedbackOption.next) && Intrinsics.areEqual(this.thumbnailBase64, feedbackOption.thumbnailBase64);
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getNext() {
        return this.next;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getText() {
        return this.text;
    }

    public final String getThumbnailBase64() {
        return this.thumbnailBase64;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.identifier.hashCode() * 31, 31, this.text);
        String str = this.subtext;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.next;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thumbnailBase64;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.identifier;
        String str2 = this.text;
        String str3 = this.subtext;
        String str4 = this.iconName;
        String str5 = this.next;
        String str6 = this.thumbnailBase64;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FeedbackOption(identifier=", str, ", text=", str2, ", subtext=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", iconName=", str4, ", next=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", thumbnailBase64=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
