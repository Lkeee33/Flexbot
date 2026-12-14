package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityRecognizerOutputDataConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EntityRecognizerOutputDataConfig {
    public static final Companion Companion = new Companion(0);
    public final String flywheelStatsS3Prefix;

    /* JADX INFO: compiled from: EntityRecognizerOutputDataConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityRecognizerOutputDataConfig$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String flywheelStatsS3Prefix;
    }

    /* JADX INFO: compiled from: EntityRecognizerOutputDataConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityRecognizerOutputDataConfig$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EntityRecognizerOutputDataConfig(Builder builder) {
        this.flywheelStatsS3Prefix = builder.flywheelStatsS3Prefix;
    }

    public static EntityRecognizerOutputDataConfig copy$default(EntityRecognizerOutputDataConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.EntityRecognizerOutputDataConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(EntityRecognizerOutputDataConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.flywheelStatsS3Prefix = x2.flywheelStatsS3Prefix;
        block.invoke(builder);
        return new EntityRecognizerOutputDataConfig(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && EntityRecognizerOutputDataConfig.class == obj.getClass() && Intrinsics.areEqual(this.flywheelStatsS3Prefix, ((EntityRecognizerOutputDataConfig) obj).flywheelStatsS3Prefix);
    }

    public final int hashCode() {
        String str = this.flywheelStatsS3Prefix;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("flywheelStatsS3Prefix="), this.flywheelStatsS3Prefix, new StringBuilder("EntityRecognizerOutputDataConfig("), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
