package com.amazon.rabbit.platform.presentation;

import androidx.compose.material.icons.automirrored.filled.ExitToAppKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformHelpExtension.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/platform/presentation/PlatformHelpOption;", "", "title", "", "caption", ExtendedNewsfeedRow.PRIORITY, "", "uid", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getCaption", "getPriority", "()D", "getUid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformHelpOption {
    public static final int $stable = 0;
    private final String caption;
    private final double priority;
    private final String title;
    private final String uid;

    public PlatformHelpOption(String title, String str, double d2, String uid) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.title = title;
        this.caption = str;
        this.priority = d2;
        this.uid = uid;
    }

    public static /* synthetic */ PlatformHelpOption copy$default(PlatformHelpOption platformHelpOption, String str, String str2, double d2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = platformHelpOption.title;
        }
        if ((i2 & 2) != 0) {
            str2 = platformHelpOption.caption;
        }
        if ((i2 & 4) != 0) {
            d2 = platformHelpOption.priority;
        }
        if ((i2 & 8) != 0) {
            str3 = platformHelpOption.uid;
        }
        String str4 = str3;
        return platformHelpOption.copy(str, str2, d2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    public final PlatformHelpOption copy(String title, String caption, double priority, String uid) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(uid, "uid");
        return new PlatformHelpOption(title, caption, priority, uid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlatformHelpOption)) {
            return false;
        }
        PlatformHelpOption platformHelpOption = (PlatformHelpOption) other;
        return Intrinsics.areEqual(this.title, platformHelpOption.title) && Intrinsics.areEqual(this.caption, platformHelpOption.caption) && Double.compare(this.priority, platformHelpOption.priority) == 0 && Intrinsics.areEqual(this.uid, platformHelpOption.uid);
    }

    public final String getCaption() {
        return this.caption;
    }

    public final double getPriority() {
        return this.priority;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.caption;
        return this.uid.hashCode() + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.priority, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.caption;
        double d2 = this.priority;
        String str3 = this.uid;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PlatformHelpOption(title=", str, ", caption=", str2, ", priority=");
        ExitToAppKt$$ExternalSyntheticOutline0.m(d2, ", uid=", str3, sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
