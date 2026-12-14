package aws.sdk.kotlin.runtime.config.imds;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import aws.smithy.kotlin.runtime.client.endpoints.Endpoint;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImdsClient.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Laws/sdk/kotlin/runtime/config/imds/EndpointConfiguration;", "", "<init>", "()V", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, TypedValues.Custom.NAME, "ModeOverride", "Laws/sdk/kotlin/runtime/config/imds/EndpointConfiguration$Custom;", "Laws/sdk/kotlin/runtime/config/imds/EndpointConfiguration$Default;", "Laws/sdk/kotlin/runtime/config/imds/EndpointConfiguration$ModeOverride;", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class EndpointConfiguration {

    /* JADX INFO: compiled from: ImdsClient.kt */
    public static final class Custom extends EndpointConfiguration {
        public final Endpoint endpoint;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(Endpoint endpoint) {
            super(0);
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            this.endpoint = endpoint;
        }

        public static Custom copy$default(Custom custom, Endpoint endpoint, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endpoint = custom.endpoint;
            }
            custom.getClass();
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            return new Custom(endpoint);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Custom) && Intrinsics.areEqual(this.endpoint, ((Custom) obj).endpoint);
        }

        public final int hashCode() {
            return this.endpoint.hashCode();
        }

        public final String toString() {
            return "Custom(endpoint=" + this.endpoint + ')';
        }
    }

    /* JADX INFO: compiled from: ImdsClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/config/imds/EndpointConfiguration$Default;", "Laws/sdk/kotlin/runtime/config/imds/EndpointConfiguration;", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends EndpointConfiguration {
        public static final Default INSTANCE = new Default();

        private Default() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: ImdsClient.kt */
    public static final class ModeOverride extends EndpointConfiguration {
        public final EndpointMode mode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModeOverride(EndpointMode mode) {
            super(0);
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.mode = mode;
        }

        public static ModeOverride copy$default(ModeOverride modeOverride, EndpointMode mode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mode = modeOverride.mode;
            }
            modeOverride.getClass();
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new ModeOverride(mode);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ModeOverride) && this.mode == ((ModeOverride) obj).mode;
        }

        public final int hashCode() {
            return this.mode.hashCode();
        }

        public final String toString() {
            return "ModeOverride(mode=" + this.mode + ')';
        }
    }

    private EndpointConfiguration() {
    }

    public /* synthetic */ EndpointConfiguration(int i2) {
        this();
    }
}
