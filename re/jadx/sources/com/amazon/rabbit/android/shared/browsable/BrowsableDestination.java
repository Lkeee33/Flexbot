package com.amazon.rabbit.android.shared.browsable;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowsableDestination.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/shared/browsable/BrowsableDestination;", "", "activityClass", "Ljava/lang/Class;", "uri", "Landroid/net/Uri;", "<init>", "(Ljava/lang/Class;Landroid/net/Uri;)V", "getActivityClass", "()Ljava/lang/Class;", "getUri", "()Landroid/net/Uri;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BrowsableDestination {
    public static final int $stable = 8;
    private final Class<?> activityClass;
    private final Uri uri;

    public BrowsableDestination(Class<?> activityClass, Uri uri) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.activityClass = activityClass;
        this.uri = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BrowsableDestination copy$default(BrowsableDestination browsableDestination, Class cls, Uri uri, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cls = browsableDestination.activityClass;
        }
        if ((i2 & 2) != 0) {
            uri = browsableDestination.uri;
        }
        return browsableDestination.copy(cls, uri);
    }

    public final Class<?> component1() {
        return this.activityClass;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public final BrowsableDestination copy(Class<?> activityClass, Uri uri) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new BrowsableDestination(activityClass, uri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowsableDestination)) {
            return false;
        }
        BrowsableDestination browsableDestination = (BrowsableDestination) other;
        return Intrinsics.areEqual(this.activityClass, browsableDestination.activityClass) && Intrinsics.areEqual(this.uri, browsableDestination.uri);
    }

    public final Class<?> getActivityClass() {
        return this.activityClass;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        return this.uri.hashCode() + (this.activityClass.hashCode() * 31);
    }

    public String toString() {
        return "BrowsableDestination(activityClass=" + this.activityClass + ", uri=" + this.uri + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
