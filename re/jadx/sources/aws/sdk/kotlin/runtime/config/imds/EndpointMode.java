package aws.sdk.kotlin.runtime.config.imds;

import aws.smithy.kotlin.runtime.client.endpoints.Endpoint;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImdsClient.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Laws/sdk/kotlin/runtime/config/imds/EndpointMode;", "", "defaultEndpoint", "Laws/smithy/kotlin/runtime/client/endpoints/Endpoint;", "<init>", "(Ljava/lang/String;ILaws/smithy/kotlin/runtime/client/endpoints/Endpoint;)V", "getDefaultEndpoint$aws_config", "()Laws/smithy/kotlin/runtime/client/endpoints/Endpoint;", "IPv4", "IPv6", "Companion", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum EndpointMode {
    IPv4(new Endpoint("http://169.254.169.254")),
    IPv6(new Endpoint("http://[fd00:ec2::254]"));

    private final Endpoint defaultEndpoint;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: ImdsClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/config/imds/EndpointMode$Companion;", "", "<init>", "()V", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static EndpointMode fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            String lowerCase = value.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "ipv4")) {
                return EndpointMode.IPv4;
            }
            if (Intrinsics.areEqual(lowerCase, "ipv6")) {
                return EndpointMode.IPv6;
            }
            throw new IllegalArgumentException(MinervaWrapper$$ExternalSyntheticLambda3.m("invalid EndpointMode: `", value, '`'));
        }
    }

    EndpointMode(Endpoint endpoint) {
        this.defaultEndpoint = endpoint;
    }

    public static EnumEntries<EndpointMode> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getDefaultEndpoint$aws_config, reason: from getter */
    public final Endpoint getDefaultEndpoint() {
        return this.defaultEndpoint;
    }
}
