package com.amazon.rabbit.android.shared.text.localizeplurals;

import a.D$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalizePluralsContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÀ\u0003¢\u0006\u0002\b\u0015J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/shared/text/localizeplurals/LocalizePluralsResource;", "", "stringResName", "", "determinantQuantity", "", "quantities", "", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getStringResName$RabbitAndroidCommon_release", "()Ljava/lang/String;", "getDeterminantQuantity$RabbitAndroidCommon_release", "()I", "getQuantities$RabbitAndroidCommon_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalizePluralsResource {
    public static final int $stable = 8;
    private final int determinantQuantity;
    private final List<Integer> quantities;
    private final String stringResName;

    public LocalizePluralsResource(String stringResName, int i2, List<Integer> quantities) {
        Intrinsics.checkNotNullParameter(stringResName, "stringResName");
        Intrinsics.checkNotNullParameter(quantities, "quantities");
        this.stringResName = stringResName;
        this.determinantQuantity = i2;
        this.quantities = quantities;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalizePluralsResource copy$default(LocalizePluralsResource localizePluralsResource, String str, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = localizePluralsResource.stringResName;
        }
        if ((i3 & 2) != 0) {
            i2 = localizePluralsResource.determinantQuantity;
        }
        if ((i3 & 4) != 0) {
            list = localizePluralsResource.quantities;
        }
        return localizePluralsResource.copy(str, i2, list);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
    public final String getStringResName() {
        return this.stringResName;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
    public final int getDeterminantQuantity() {
        return this.determinantQuantity;
    }

    public final List<Integer> component3$RabbitAndroidCommon_release() {
        return this.quantities;
    }

    public final LocalizePluralsResource copy(String stringResName, int determinantQuantity, List<Integer> quantities) {
        Intrinsics.checkNotNullParameter(stringResName, "stringResName");
        Intrinsics.checkNotNullParameter(quantities, "quantities");
        return new LocalizePluralsResource(stringResName, determinantQuantity, quantities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalizePluralsResource)) {
            return false;
        }
        LocalizePluralsResource localizePluralsResource = (LocalizePluralsResource) other;
        return Intrinsics.areEqual(this.stringResName, localizePluralsResource.stringResName) && this.determinantQuantity == localizePluralsResource.determinantQuantity && Intrinsics.areEqual(this.quantities, localizePluralsResource.quantities);
    }

    public final int getDeterminantQuantity$RabbitAndroidCommon_release() {
        return this.determinantQuantity;
    }

    public final List<Integer> getQuantities$RabbitAndroidCommon_release() {
        return this.quantities;
    }

    public final String getStringResName$RabbitAndroidCommon_release() {
        return this.stringResName;
    }

    public int hashCode() {
        return this.quantities.hashCode() + F$$ExternalSyntheticOutline0.m(this.determinantQuantity, this.stringResName.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.stringResName;
        int i2 = this.determinantQuantity;
        return D$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "LocalizePluralsResource(stringResName=", str, ", determinantQuantity=", ", quantities="), this.quantities, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
