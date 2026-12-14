package aws.sdk.kotlin.runtime.auth.credentials;

import aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.PolicyDescriptorType;
import aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.Tag;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StsAssumeRoleCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AssumeRoleParameters {
    public final ArrayList convertedPolicyArns;
    public final ArrayList convertedTags;
    public final long duration;
    public final String externalId;
    public final String roleArn;
    public final String roleSessionName;

    public AssumeRoleParameters(String roleArn, String str, String str2, long j2) {
        Intrinsics.checkNotNullParameter(roleArn, "roleArn");
        this.roleArn = roleArn;
        this.roleSessionName = str;
        this.externalId = str2;
        this.duration = j2;
        this.convertedPolicyArns = null;
        this.convertedTags = null;
    }

    private static final Unit convertedPolicyArns$lambda$1$lambda$0(String str, PolicyDescriptorType.Builder PolicyDescriptorType) {
        Intrinsics.checkNotNullParameter(PolicyDescriptorType, "$this$PolicyDescriptorType");
        PolicyDescriptorType.arn = str;
        return Unit.INSTANCE;
    }

    private static final Unit convertedTags$lambda$3$lambda$2(Map.Entry entry, Tag.Builder Tag) {
        Intrinsics.checkNotNullParameter(Tag, "$this$Tag");
        Tag.key = (String) entry.getKey();
        Tag.value = (String) entry.getValue();
        return Unit.INSTANCE;
    }
}
