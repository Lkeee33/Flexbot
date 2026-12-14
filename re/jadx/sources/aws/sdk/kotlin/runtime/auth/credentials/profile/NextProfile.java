package aws.sdk.kotlin.runtime.auth.credentials.profile;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileChain.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/profile/NextProfile;", "", "<init>", "()V", "SelfReference", "Named", "Laws/sdk/kotlin/runtime/auth/credentials/profile/NextProfile$Named;", "Laws/sdk/kotlin/runtime/auth/credentials/profile/NextProfile$SelfReference;", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class NextProfile {

    /* JADX INFO: compiled from: ProfileChain.kt */
    public static final class Named extends NextProfile {
        public final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Named(String name) {
            super(0);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public static Named copy$default(Named named, String name, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                name = named.name;
            }
            named.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            return new Named(name);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Named) && Intrinsics.areEqual(this.name, ((Named) obj).name);
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.name, new StringBuilder("Named(name="));
        }
    }

    /* JADX INFO: compiled from: ProfileChain.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/profile/NextProfile$SelfReference;", "Laws/sdk/kotlin/runtime/auth/credentials/profile/NextProfile;", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelfReference extends NextProfile {
        public static final SelfReference INSTANCE = new SelfReference();

        private SelfReference() {
            super(0);
        }
    }

    private NextProfile() {
    }

    public /* synthetic */ NextProfile(int i2) {
        this();
    }
}
