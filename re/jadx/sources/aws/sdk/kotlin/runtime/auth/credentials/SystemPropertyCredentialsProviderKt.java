package aws.sdk.kotlin.runtime.auth.credentials;

import aws.sdk.kotlin.runtime.config.AwsSdkSetting;

/* JADX INFO: compiled from: SystemPropertyCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SystemPropertyCredentialsProviderKt {
    private static final String ACCESS_KEY_ID;
    private static final String ACCOUNT_ID;
    private static final String PROVIDER_NAME = "SystemProperties";
    private static final String SECRET_ACCESS_KEY;
    private static final String SESSION_TOKEN;

    static {
        AwsSdkSetting.INSTANCE.getClass();
        ACCESS_KEY_ID = AwsSdkSetting.getAwsAccessKeyId().sysProp;
        SECRET_ACCESS_KEY = AwsSdkSetting.getAwsSecretAccessKey().sysProp;
        SESSION_TOKEN = AwsSdkSetting.getAwsSessionToken().sysProp;
        ACCOUNT_ID = AwsSdkSetting.getAwsAccountId().sysProp;
    }
}
