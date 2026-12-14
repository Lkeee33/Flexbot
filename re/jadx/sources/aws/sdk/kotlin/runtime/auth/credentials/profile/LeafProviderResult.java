package aws.sdk.kotlin.runtime.auth.credentials.profile;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileChain.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProviderResult;", "", "<init>", "()V", "Ok", "Err", "Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProviderResult$Err;", "Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProviderResult$Ok;", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LeafProviderResult {

    /* JADX INFO: compiled from: ProfileChain.kt */
    public static final class Err extends LeafProviderResult {
        public final String errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Err(String errorMessage) {
            super(0);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public static Err copy$default(Err err, String errorMessage, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                errorMessage = err.errorMessage;
            }
            err.getClass();
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new Err(errorMessage);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Err) && Intrinsics.areEqual(this.errorMessage, ((Err) obj).errorMessage);
        }

        public final int hashCode() {
            return this.errorMessage.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.errorMessage, new StringBuilder("Err(errorMessage="));
        }
    }

    /* JADX INFO: compiled from: ProfileChain.kt */
    public static final class Ok extends LeafProviderResult {
        public final LeafProvider provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ok(LeafProvider provider) {
            super(0);
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.provider = provider;
        }

        public static Ok copy$default(Ok ok, LeafProvider provider, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                provider = ok.provider;
            }
            ok.getClass();
            Intrinsics.checkNotNullParameter(provider, "provider");
            return new Ok(provider);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Ok) && Intrinsics.areEqual(this.provider, ((Ok) obj).provider);
        }

        public final int hashCode() {
            return this.provider.hashCode();
        }

        public final String toString() {
            return "Ok(provider=" + this.provider + ')';
        }
    }

    private LeafProviderResult() {
    }

    public /* synthetic */ LeafProviderResult(int i2) {
        this();
    }
}
