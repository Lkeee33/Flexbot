package com.amazon.rabbit.android.shared.text.localizestrings;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalizeStringsContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/shared/text/localizestrings/LocalizeStringsContract;", "", "stringResNames", "", "", "<init>", "(Ljava/util/List;)V", "getStringResNames$RabbitAndroidCommon_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalizeStringsContract {
    public static final int $stable = 8;
    private final List<String> stringResNames;

    public LocalizeStringsContract(List<String> stringResNames) {
        Intrinsics.checkNotNullParameter(stringResNames, "stringResNames");
        this.stringResNames = stringResNames;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalizeStringsContract copy$default(LocalizeStringsContract localizeStringsContract, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = localizeStringsContract.stringResNames;
        }
        return localizeStringsContract.copy(list);
    }

    public final List<String> component1$RabbitAndroidCommon_release() {
        return this.stringResNames;
    }

    public final LocalizeStringsContract copy(List<String> stringResNames) {
        Intrinsics.checkNotNullParameter(stringResNames, "stringResNames");
        return new LocalizeStringsContract(stringResNames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LocalizeStringsContract) && Intrinsics.areEqual(this.stringResNames, ((LocalizeStringsContract) other).stringResNames);
    }

    public final List<String> getStringResNames$RabbitAndroidCommon_release() {
        return this.stringResNames;
    }

    public int hashCode() {
        return this.stringResNames.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("LocalizeStringsContract(stringResNames=", CrashDetailKeys.CLOSED_PARENTHESIS, this.stringResNames);
    }
}
