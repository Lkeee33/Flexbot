package aws.sdk.kotlin.runtime.auth.credentials;

import aws.sdk.kotlin.runtime.auth.credentials.internal.sts.model.PolicyDescriptorType;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StsWebIdentityCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AssumeRoleWithWebIdentityParameters {
    public final ArrayList convertedPolicyArns;
    public final long duration;
    public final String roleArn;
    public final String roleSessionName;
    public final String webIdentityTokenFilePath;

    public AssumeRoleWithWebIdentityParameters() {
        throw null;
    }

    public AssumeRoleWithWebIdentityParameters(String roleArn, String webIdentityTokenFilePath, String str, long j2) {
        Intrinsics.checkNotNullParameter(roleArn, "roleArn");
        Intrinsics.checkNotNullParameter(webIdentityTokenFilePath, "webIdentityTokenFilePath");
        this.roleArn = roleArn;
        this.webIdentityTokenFilePath = webIdentityTokenFilePath;
        this.roleSessionName = str;
        this.duration = j2;
        this.convertedPolicyArns = null;
    }

    private static final Unit convertedPolicyArns$lambda$1$lambda$0(String str, PolicyDescriptorType.Builder PolicyDescriptorType) {
        Intrinsics.checkNotNullParameter(PolicyDescriptorType, "$this$PolicyDescriptorType");
        PolicyDescriptorType.arn = str;
        return Unit.INSTANCE;
    }
}
