package com.amazon.rabbit.android.shared.deeplinking;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeeplinkData.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/shared/deeplinking/DeeplinkParams;", "", "pathComponents", "", "requiredArgs", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPathComponents", "()Ljava/lang/String;", "getRequiredArgs", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeeplinkParams {
    public static final int $stable = 8;
    private final String pathComponents;
    private final List<String> requiredArgs;

    public DeeplinkParams(String pathComponents, List<String> list) {
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        this.pathComponents = pathComponents;
        this.requiredArgs = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeeplinkParams copy$default(DeeplinkParams deeplinkParams, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deeplinkParams.pathComponents;
        }
        if ((i2 & 2) != 0) {
            list = deeplinkParams.requiredArgs;
        }
        return deeplinkParams.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPathComponents() {
        return this.pathComponents;
    }

    public final List<String> component2() {
        return this.requiredArgs;
    }

    public final DeeplinkParams copy(String pathComponents, List<String> requiredArgs) {
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        return new DeeplinkParams(pathComponents, requiredArgs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeeplinkParams)) {
            return false;
        }
        DeeplinkParams deeplinkParams = (DeeplinkParams) other;
        return Intrinsics.areEqual(this.pathComponents, deeplinkParams.pathComponents) && Intrinsics.areEqual(this.requiredArgs, deeplinkParams.requiredArgs);
    }

    public final String getPathComponents() {
        return this.pathComponents;
    }

    public final List<String> getRequiredArgs() {
        return this.requiredArgs;
    }

    public int hashCode() {
        int iHashCode = this.pathComponents.hashCode() * 31;
        List<String> list = this.requiredArgs;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("DeeplinkParams(pathComponents=", this.pathComponents, ", requiredArgs=", CrashDetailKeys.CLOSED_PARENTHESIS, this.requiredArgs);
    }
}
