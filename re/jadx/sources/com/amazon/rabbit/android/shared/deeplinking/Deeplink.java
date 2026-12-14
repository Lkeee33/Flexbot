package com.amazon.rabbit.android.shared.deeplinking;

import android.net.Uri;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda54;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeeplinkData.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/shared/deeplinking/Deeplink;", "", "pathComponents", "", "args", "", "originalUrl", "Landroid/net/Uri;", "<init>", "(Ljava/lang/String;Ljava/util/Map;Landroid/net/Uri;)V", "getPathComponents", "()Ljava/lang/String;", "getArgs", "()Ljava/util/Map;", "getOriginalUrl", "()Landroid/net/Uri;", "matches", "", "params", "Lcom/amazon/rabbit/android/shared/deeplinking/DeeplinkParams;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Deeplink {
    public static final int $stable = 8;
    private final Map<String, String> args;
    private final Uri originalUrl;
    private final String pathComponents;

    public Deeplink(String pathComponents, Map<String, String> args, Uri originalUrl) {
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        this.pathComponents = pathComponents;
        this.args = args;
        this.originalUrl = originalUrl;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Deeplink(String str, Map map, Uri EMPTY, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 4) != 0) {
            EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        }
        this(str, map, EMPTY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Deeplink copy$default(Deeplink deeplink, String str, Map map, Uri uri, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deeplink.pathComponents;
        }
        if ((i2 & 2) != 0) {
            map = deeplink.args;
        }
        if ((i2 & 4) != 0) {
            uri = deeplink.originalUrl;
        }
        return deeplink.copy(str, map, uri);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPathComponents() {
        return this.pathComponents;
    }

    public final Map<String, String> component2() {
        return this.args;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Uri getOriginalUrl() {
        return this.originalUrl;
    }

    public final Deeplink copy(String pathComponents, Map<String, String> args, Uri originalUrl) {
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        return new Deeplink(pathComponents, args, originalUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Deeplink)) {
            return false;
        }
        Deeplink deeplink = (Deeplink) other;
        return Intrinsics.areEqual(this.pathComponents, deeplink.pathComponents) && Intrinsics.areEqual(this.args, deeplink.args) && Intrinsics.areEqual(this.originalUrl, deeplink.originalUrl);
    }

    public final Map<String, String> getArgs() {
        return this.args;
    }

    public final Uri getOriginalUrl() {
        return this.originalUrl;
    }

    public final String getPathComponents() {
        return this.pathComponents;
    }

    public int hashCode() {
        return this.originalUrl.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.args, this.pathComponents.hashCode() * 31, 31);
    }

    public final boolean matches(DeeplinkParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<String> requiredArgs = params.getRequiredArgs();
        if (requiredArgs != null) {
            Iterator<T> it = requiredArgs.iterator();
            while (it.hasNext()) {
                if (!this.args.containsKey((String) it.next())) {
                    return false;
                }
            }
        }
        return Intrinsics.areEqual(this.pathComponents, params.getPathComponents());
    }

    public String toString() {
        String str = this.pathComponents;
        Map<String, String> map = this.args;
        Uri uri = this.originalUrl;
        StringBuilder sbM = NativeModuleInitializer$$ExternalSyntheticLambda54.m("Deeplink(pathComponents=", str, ", args=", ", originalUrl=", map);
        sbM.append(uri);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
