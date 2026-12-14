package com.bugsnag.android;

import com.facebook.hermes.intl.Constants;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: compiled from: FeatureFlags.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bugsnag/android/FeatureFlags;", "Lcom/bugsnag/android/JsonStream$Streamable;", "", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FeatureFlags implements JsonStream.Streamable {
    public volatile FeatureFlag[] flags;

    public FeatureFlags() {
        this(new FeatureFlag[0]);
    }

    public FeatureFlags(FeatureFlag[] featureFlagArr) {
        this.flags = featureFlagArr;
    }

    public final void addFeatureFlag(String str, String str2) {
        FeatureFlag[] featureFlagArr;
        synchronized (this) {
            try {
                FeatureFlag[] featureFlagArr2 = this.flags;
                int length = featureFlagArr2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                        break;
                    } else if (kotlin.jvm.internal.Intrinsics.areEqual(featureFlagArr2[i2].name, str)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    featureFlagArr = (FeatureFlag[]) ArraysKt___ArraysJvmKt.plus(featureFlagArr2, new FeatureFlag(str, str2));
                } else {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(featureFlagArr2[i2].variant, str2)) {
                        return;
                    }
                    Object[] objArrCopyOf = Arrays.copyOf(featureFlagArr2, featureFlagArr2.length);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
                    ((FeatureFlag[]) objArrCopyOf)[i2] = new FeatureFlag(str, str2);
                    featureFlagArr = (FeatureFlag[]) objArrCopyOf;
                }
                this.flags = featureFlagArr;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws IOException {
        FeatureFlag[] featureFlagArr = this.flags;
        jsonStream.beginArray();
        for (FeatureFlag featureFlag : featureFlagArr) {
            String str = featureFlag.name;
            String str2 = featureFlag.variant;
            jsonStream.beginObject();
            jsonStream.name("featureFlag");
            jsonStream.value(str);
            if (str2 != null) {
                jsonStream.name(Constants.SENSITIVITY_VARIANT);
                jsonStream.value(str2);
            }
            jsonStream.endObject();
        }
        jsonStream.endArray();
    }
}
