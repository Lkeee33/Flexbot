package aws.sdk.kotlin.runtime.auth.credentials;

import aws.sdk.kotlin.runtime.config.AwsSdkSetting;

/* JADX INFO: compiled from: EnvironmentCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EnvironmentCredentialsProviderKt {
    private static final String ACCESS_KEY_ID;
    private static final String ACCOUNT_ID;
    private static final String PROVIDER_NAME = "Environment";
    private static final String SECRET_ACCESS_KEY;
    private static final String SESSION_TOKEN;

    static {
        AwsSdkSetting.INSTANCE.getClass();
        ACCESS_KEY_ID = AwsSdkSetting.getAwsAccessKeyId().envVar;
        SECRET_ACCESS_KEY = AwsSdkSetting.getAwsSecretAccessKey().envVar;
        SESSION_TOKEN = AwsSdkSetting.getAwsSessionToken().envVar;
        ACCOUNT_ID = AwsSdkSetting.getAwsAccountId().envVar;
    }
}
