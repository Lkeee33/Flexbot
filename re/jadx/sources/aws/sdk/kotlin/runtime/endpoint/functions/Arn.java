package aws.sdk.kotlin.runtime.endpoint.functions;

import a.c$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Functions.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Arn {
    public final String accountId;
    public final String partition;
    public final String region;
    public final List<String> resourceId;
    public final String service;

    public Arn(String partition, String service, String region, String accountId, List<String> resourceId) {
        Intrinsics.checkNotNullParameter(partition, "partition");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.partition = partition;
        this.service = service;
        this.region = region;
        this.accountId = accountId;
        this.resourceId = resourceId;
    }

    public static Arn copy$default(Arn arn, String partition, String service, String region, String accountId, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            partition = arn.partition;
        }
        if ((i2 & 2) != 0) {
            service = arn.service;
        }
        if ((i2 & 4) != 0) {
            region = arn.region;
        }
        if ((i2 & 8) != 0) {
            accountId = arn.accountId;
        }
        if ((i2 & 16) != 0) {
            list = arn.resourceId;
        }
        List resourceId = list;
        arn.getClass();
        Intrinsics.checkNotNullParameter(partition, "partition");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        String str = region;
        return new Arn(partition, service, str, accountId, resourceId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Arn)) {
            return false;
        }
        Arn arn = (Arn) obj;
        return Intrinsics.areEqual(this.partition, arn.partition) && Intrinsics.areEqual(this.service, arn.service) && Intrinsics.areEqual(this.region, arn.region) && Intrinsics.areEqual(this.accountId, arn.accountId) && Intrinsics.areEqual(this.resourceId, arn.resourceId);
    }

    public final int hashCode() {
        return this.resourceId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.partition.hashCode() * 31, 31, this.service), 31, this.region), 31, this.accountId);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Arn(partition=");
        sb.append(this.partition);
        sb.append(", service=");
        sb.append(this.service);
        sb.append(", region=");
        sb.append(this.region);
        sb.append(", accountId=");
        sb.append(this.accountId);
        sb.append(", resourceId=");
        return GMSSPrivateKey$$ExternalSyntheticOutline0.m(sb, (List) this.resourceId, ')');
    }
}
