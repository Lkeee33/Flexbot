package com.amazon.rabbit.android.shared.text.localizeplurals;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalizePluralsContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/shared/text/localizeplurals/LocalizePluralsContract;", "", "resources", "", "Lcom/amazon/rabbit/android/shared/text/localizeplurals/LocalizePluralsResource;", "<init>", "(Ljava/util/List;)V", "getResources$RabbitAndroidCommon_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalizePluralsContract {
    public static final int $stable = 8;
    private final List<LocalizePluralsResource> resources;

    public LocalizePluralsContract(List<LocalizePluralsResource> resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.resources = resources;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalizePluralsContract copy$default(LocalizePluralsContract localizePluralsContract, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = localizePluralsContract.resources;
        }
        return localizePluralsContract.copy(list);
    }

    public final List<LocalizePluralsResource> component1$RabbitAndroidCommon_release() {
        return this.resources;
    }

    public final LocalizePluralsContract copy(List<LocalizePluralsResource> resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new LocalizePluralsContract(resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LocalizePluralsContract) && Intrinsics.areEqual(this.resources, ((LocalizePluralsContract) other).resources);
    }

    public final List<LocalizePluralsResource> getResources$RabbitAndroidCommon_release() {
        return this.resources;
    }

    public int hashCode() {
        return this.resources.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("LocalizePluralsContract(resources=", CrashDetailKeys.CLOSED_PARENTHESIS, this.resources);
    }
}
