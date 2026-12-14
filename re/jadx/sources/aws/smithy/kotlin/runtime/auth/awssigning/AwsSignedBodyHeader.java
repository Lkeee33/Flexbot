package aws.smithy.kotlin.runtime.auth.awssigning;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AwsSigningConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/AwsSignedBodyHeader;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "X_AMZ_CONTENT_SHA256", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum AwsSignedBodyHeader {
    NONE,
    X_AMZ_CONTENT_SHA256;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AwsSignedBodyHeader> getEntries() {
        return $ENTRIES;
    }
}
