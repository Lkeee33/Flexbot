package aws.smithy.kotlin.runtime.config;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvironmentSetting.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EnvironmentSetting<T> {
    public static final Companion Companion = new Companion(0);
    public final T defaultValue;
    public final String envVar;
    public final Function1<String, T> parse;
    public final String sysProp;

    /* JADX INFO: compiled from: EnvironmentSetting.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/config/EnvironmentSetting$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static EnvironmentSetting$Companion$$ExternalSyntheticLambda0 invoke(Function1 asTyped) {
            Intrinsics.checkNotNullParameter(asTyped, "asTyped");
            return new EnvironmentSetting$Companion$$ExternalSyntheticLambda0(asTyped, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EnvironmentSetting invoke$lambda$0(Function1 function1, String sysProp, String envVar) {
            Intrinsics.checkNotNullParameter(sysProp, "sysProp");
            Intrinsics.checkNotNullParameter(envVar, "envVar");
            return new EnvironmentSetting(function1, sysProp, envVar, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EnvironmentSetting(Function1<? super String, ? extends T> parse, String sysProp, String envVar, T t2) {
        Intrinsics.checkNotNullParameter(parse, "parse");
        Intrinsics.checkNotNullParameter(sysProp, "sysProp");
        Intrinsics.checkNotNullParameter(envVar, "envVar");
        this.parse = parse;
        this.sysProp = sysProp;
        this.envVar = envVar;
        this.defaultValue = t2;
    }

    public static EnvironmentSetting copy$default(EnvironmentSetting environmentSetting, Function1 parse, String sysProp, String envVar, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            parse = environmentSetting.parse;
        }
        if ((i2 & 2) != 0) {
            sysProp = environmentSetting.sysProp;
        }
        if ((i2 & 4) != 0) {
            envVar = environmentSetting.envVar;
        }
        if ((i2 & 8) != 0) {
            obj = environmentSetting.defaultValue;
        }
        environmentSetting.getClass();
        Intrinsics.checkNotNullParameter(parse, "parse");
        Intrinsics.checkNotNullParameter(sysProp, "sysProp");
        Intrinsics.checkNotNullParameter(envVar, "envVar");
        return new EnvironmentSetting(parse, sysProp, envVar, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnvironmentSetting)) {
            return false;
        }
        EnvironmentSetting environmentSetting = (EnvironmentSetting) obj;
        return Intrinsics.areEqual(this.parse, environmentSetting.parse) && Intrinsics.areEqual(this.sysProp, environmentSetting.sysProp) && Intrinsics.areEqual(this.envVar, environmentSetting.envVar) && Intrinsics.areEqual(this.defaultValue, environmentSetting.defaultValue);
    }

    public final int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.parse.hashCode() * 31, 31, this.sysProp), 31, this.envVar);
        T t2 = this.defaultValue;
        return iM + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EnvironmentSetting(parse=");
        sb.append(this.parse);
        sb.append(", sysProp=");
        sb.append(this.sysProp);
        sb.append(", envVar=");
        sb.append(this.envVar);
        sb.append(", defaultValue=");
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.defaultValue, ')');
    }
}
