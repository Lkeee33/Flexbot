package com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidedNonAmazonLockerOptionsListBuilder.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/guidednonamazonlocker/OptionsInfo;", "", "tag", "", "title", "titleRef", "", "textRef", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getTag", "()Ljava/lang/String;", "getTitle", "getTitleRef", "()I", "getTextRef", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OptionsInfo {
    private final String tag;
    private final int textRef;
    private final String title;
    private final int titleRef;

    public OptionsInfo(String tag, String str, int i2, int i3) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.title = str;
        this.titleRef = i2;
        this.textRef = i3;
    }

    public /* synthetic */ OptionsInfo(String str, String str2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }

    public static /* synthetic */ OptionsInfo copy$default(OptionsInfo optionsInfo, String str, String str2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = optionsInfo.tag;
        }
        if ((i4 & 2) != 0) {
            str2 = optionsInfo.title;
        }
        if ((i4 & 4) != 0) {
            i2 = optionsInfo.titleRef;
        }
        if ((i4 & 8) != 0) {
            i3 = optionsInfo.textRef;
        }
        return optionsInfo.copy(str, str2, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTitleRef() {
        return this.titleRef;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTextRef() {
        return this.textRef;
    }

    public final OptionsInfo copy(String tag, String title, int titleRef, int textRef) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new OptionsInfo(tag, title, titleRef, textRef);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionsInfo)) {
            return false;
        }
        OptionsInfo optionsInfo = (OptionsInfo) other;
        return Intrinsics.areEqual(this.tag, optionsInfo.tag) && Intrinsics.areEqual(this.title, optionsInfo.title) && this.titleRef == optionsInfo.titleRef && this.textRef == optionsInfo.textRef;
    }

    public final String getTag() {
        return this.tag;
    }

    public final int getTextRef() {
        return this.textRef;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTitleRef() {
        return this.titleRef;
    }

    public int hashCode() {
        int iHashCode = this.tag.hashCode() * 31;
        String str = this.title;
        return Integer.hashCode(this.textRef) + F$$ExternalSyntheticOutline0.m(this.titleRef, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public String toString() {
        return BackEventCompat$$ExternalSyntheticOutline3.m(this.titleRef, this.textRef, ", textRef=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("OptionsInfo(tag=", this.tag, ", title=", this.title, ", titleRef="));
    }
}
