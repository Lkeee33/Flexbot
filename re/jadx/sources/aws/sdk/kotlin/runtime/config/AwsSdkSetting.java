package aws.sdk.kotlin.runtime.config;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.runtime.config.endpoints.AccountIdEndpointMode;
import aws.sdk.kotlin.runtime.http.AwsUserAgentMetadataKt;
import aws.smithy.kotlin.runtime.ClientException;
import aws.smithy.kotlin.runtime.client.config.RequestHttpChecksumConfig;
import aws.smithy.kotlin.runtime.client.config.ResponseHttpChecksumConfig;
import aws.smithy.kotlin.runtime.client.config.RetryMode;
import aws.smithy.kotlin.runtime.config.EnvironmentSetting;
import aws.smithy.kotlin.runtime.config.EnvironmentSettingKt;
import aws.smithy.kotlin.runtime.net.url.Url;
import com.amazonaws.SDKGlobalConfiguration;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: AwsSdkSetting.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0017\u0010\tR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u001b\u0010\tR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u001e\u0010\tR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010\tR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010\tR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010\tR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010\tR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010\tR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010\tR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010\tR\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0007\u001a\u0004\b.\u0010\tR\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u0010\tR\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u0010\tR\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0007\u001a\u0004\b5\u0010\tR\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0007\u001a\u0004\b8\u0010\tR\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0007\u001a\u0004\b:\u0010\tR\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0007\u001a\u0004\b<\u0010\tR\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0007\u001a\u0004\b?\u0010\tR\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0007\u001a\u0004\bA\u0010\tR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0007\u001a\u0004\bD\u0010\tR\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0007\u001a\u0004\bF\u0010\tR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0007\u001a\u0004\bI\u0010\tR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\u0007\u001a\u0004\bK\u0010\tR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0006¢\u0006\f\n\u0004\bL\u0010\u0007\u001a\u0004\bM\u0010\tR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020N0\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0007\u001a\u0004\bP\u0010\tR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u0007\u001a\u0004\bS\u0010\tR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0007\u001a\u0004\bU\u0010\t¨\u0006V"}, d2 = {"Laws/sdk/kotlin/runtime/config/AwsSdkSetting;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/config/EnvironmentSetting;", "", "AwsAccessKeyId", "Laws/smithy/kotlin/runtime/config/EnvironmentSetting;", "getAwsAccessKeyId", "()Laws/smithy/kotlin/runtime/config/EnvironmentSetting;", "AwsSecretAccessKey", "getAwsSecretAccessKey", "AwsSessionToken", "getAwsSessionToken", "AwsRegion", "getAwsRegion", "AwsAccountId", "getAwsAccountId", "AwsAppId", "getAwsAppId", "AwsConfigFile", "getAwsConfigFile", "AwsSharedCredentialsFile", "getAwsSharedCredentialsFile", "AwsExecutionEnv", "getAwsExecutionEnv", "AwsProfile", "getAwsProfile", "", "AwsEc2MetadataDisabled", "getAwsEc2MetadataDisabled", "AwsEc2MetadataServiceEndpoint", "getAwsEc2MetadataServiceEndpoint", "AwsEc2MetadataServiceEndpointMode", "getAwsEc2MetadataServiceEndpointMode", "AwsEc2InstanceProfileName", "getAwsEc2InstanceProfileName", "AwsRoleArn", "getAwsRoleArn", "AwsRoleSessionName", "getAwsRoleSessionName", "AwsWebIdentityTokenFile", "getAwsWebIdentityTokenFile", "AwsContainerCredentialsRelativeUri", "getAwsContainerCredentialsRelativeUri", "AwsContainerCredentialsFullUri", "getAwsContainerCredentialsFullUri", "AwsContainerAuthorizationToken", "getAwsContainerAuthorizationToken", "AwsContainerAuthorizationTokenFile", "getAwsContainerAuthorizationTokenFile", "", "AwsMaxAttempts", "getAwsMaxAttempts", "Laws/smithy/kotlin/runtime/client/config/RetryMode;", "AwsRetryMode", "getAwsRetryMode", "AwsUseFipsEndpoint", "getAwsUseFipsEndpoint", "AwsUseDualStackEndpoint", "getAwsUseDualStackEndpoint", "Laws/smithy/kotlin/runtime/net/url/Url;", "AwsEndpointUrl", "getAwsEndpointUrl", "AwsIgnoreEndpointUrls", "getAwsIgnoreEndpointUrls", "Laws/sdk/kotlin/runtime/config/endpoints/AccountIdEndpointMode;", "AwsAccountIdEndpointMode", "getAwsAccountIdEndpointMode", "AwsDisableRequestCompression", "getAwsDisableRequestCompression", "", "AwsRequestMinCompressionSizeBytes", "getAwsRequestMinCompressionSizeBytes", "AwsSigV4aSigningRegionSet", "getAwsSigV4aSigningRegionSet", "AwsEndpointDiscoveryEnabled", "getAwsEndpointDiscoveryEnabled", "Laws/smithy/kotlin/runtime/client/config/RequestHttpChecksumConfig;", "AwsRequestChecksumCalculation", "getAwsRequestChecksumCalculation", "Laws/smithy/kotlin/runtime/client/config/ResponseHttpChecksumConfig;", "AwsResponseChecksumValidation", "getAwsResponseChecksumValidation", "AwsAuthSchemePreference", "getAwsAuthSchemePreference", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AwsSdkSetting {
    private static final EnvironmentSetting<AccountIdEndpointMode> AwsAccountIdEndpointMode;
    private static final EnvironmentSetting<String> AwsAuthSchemePreference;
    private static final EnvironmentSetting<String> AwsContainerAuthorizationToken;
    private static final EnvironmentSetting<String> AwsContainerAuthorizationTokenFile;
    private static final EnvironmentSetting<String> AwsContainerCredentialsFullUri;
    private static final EnvironmentSetting<String> AwsContainerCredentialsRelativeUri;
    private static final EnvironmentSetting<Boolean> AwsDisableRequestCompression;
    private static final EnvironmentSetting<String> AwsEc2InstanceProfileName;
    private static final EnvironmentSetting<Boolean> AwsEc2MetadataDisabled;
    private static final EnvironmentSetting<String> AwsEc2MetadataServiceEndpoint;
    private static final EnvironmentSetting<String> AwsEc2MetadataServiceEndpointMode;
    private static final EnvironmentSetting<Boolean> AwsEndpointDiscoveryEnabled;
    private static final EnvironmentSetting<Url> AwsEndpointUrl;
    private static final EnvironmentSetting<Boolean> AwsIgnoreEndpointUrls;
    private static final EnvironmentSetting<Integer> AwsMaxAttempts;
    private static final EnvironmentSetting<String> AwsProfile;
    private static final EnvironmentSetting<RequestHttpChecksumConfig> AwsRequestChecksumCalculation;
    private static final EnvironmentSetting<Long> AwsRequestMinCompressionSizeBytes;
    private static final EnvironmentSetting<ResponseHttpChecksumConfig> AwsResponseChecksumValidation;
    private static final EnvironmentSetting<RetryMode> AwsRetryMode;
    private static final EnvironmentSetting<String> AwsRoleArn;
    private static final EnvironmentSetting<String> AwsRoleSessionName;
    private static final EnvironmentSetting<String> AwsSigV4aSigningRegionSet;
    private static final EnvironmentSetting<Boolean> AwsUseDualStackEndpoint;
    private static final EnvironmentSetting<Boolean> AwsUseFipsEndpoint;
    private static final EnvironmentSetting<String> AwsWebIdentityTokenFile;
    public static final AwsSdkSetting INSTANCE = new AwsSdkSetting();
    private static final EnvironmentSetting<String> AwsAccessKeyId = EnvironmentSettingKt.getStrEnvSetting().invoke(SDKGlobalConfiguration.ACCESS_KEY_SYSTEM_PROPERTY, SDKGlobalConfiguration.ACCESS_KEY_ENV_VAR);
    private static final EnvironmentSetting<String> AwsSecretAccessKey = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.secretAccessKey", SDKGlobalConfiguration.ALTERNATE_SECRET_KEY_ENV_VAR);
    private static final EnvironmentSetting<String> AwsSessionToken = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.sessionToken", SDKGlobalConfiguration.AWS_SESSION_TOKEN_ENV_VAR);
    private static final EnvironmentSetting<String> AwsRegion = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.region", "AWS_REGION");
    private static final EnvironmentSetting<String> AwsAccountId = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.accountId", "AWS_ACCOUNT_ID");
    private static final EnvironmentSetting<String> AwsAppId = EnvironmentSettingKt.getStrEnvSetting().invoke(AwsUserAgentMetadataKt.AWS_APP_ID_PROP, AwsUserAgentMetadataKt.AWS_APP_ID_ENV);
    private static final EnvironmentSetting<String> AwsConfigFile = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.configFile", "AWS_CONFIG_FILE");
    private static final EnvironmentSetting<String> AwsSharedCredentialsFile = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.sharedCredentialsFile", "AWS_SHARED_CREDENTIALS_FILE");
    private static final EnvironmentSetting<String> AwsExecutionEnv = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.executionEnvironment", AwsUserAgentMetadataKt.AWS_EXECUTION_ENV);

    static {
        EnvironmentSetting<String> environmentSettingInvoke = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.profile", "AWS_PROFILE");
        environmentSettingInvoke.getClass();
        AwsProfile = EnvironmentSetting.copy$default(environmentSettingInvoke, null, null, null, "default", 7, null);
        EnvironmentSetting<Boolean> environmentSettingInvoke2 = EnvironmentSettingKt.getBoolEnvSetting().invoke("aws.disableEc2Metadata", "AWS_EC2_METADATA_DISABLED");
        Boolean bool = Boolean.FALSE;
        environmentSettingInvoke2.getClass();
        AwsEc2MetadataDisabled = EnvironmentSetting.copy$default(environmentSettingInvoke2, null, null, null, bool, 7, null);
        AwsEc2MetadataServiceEndpoint = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.ec2MetadataServiceEndpoint", "AWS_EC2_METADATA_SERVICE_ENDPOINT");
        AwsEc2MetadataServiceEndpointMode = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.ec2MetadataServiceEndpointMode", "AWS_EC2_METADATA_SERVICE_ENDPOINT_MODE");
        AwsEc2InstanceProfileName = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.ec2InstanceProfileName", "AWS_EC2_INSTANCE_PROFILE_NAME");
        AwsRoleArn = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.roleArn", "AWS_ROLE_ARN");
        AwsRoleSessionName = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.roleSessionName", "AWS_ROLE_SESSION_NAME");
        AwsWebIdentityTokenFile = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.webIdentityTokenFile", "AWS_WEB_IDENTITY_TOKEN_FILE");
        AwsContainerCredentialsRelativeUri = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.containerCredentialsPath", "AWS_CONTAINER_CREDENTIALS_RELATIVE_URI");
        AwsContainerCredentialsFullUri = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.containerCredentialsFullUri", "AWS_CONTAINER_CREDENTIALS_FULL_URI");
        AwsContainerAuthorizationToken = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.containerAuthorizationToken", "AWS_CONTAINER_AUTHORIZATION_TOKEN");
        AwsContainerAuthorizationTokenFile = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.containerAuthorizationTokenFile", "AWS_CONTAINER_AUTHORIZATION_TOKEN_FILE");
        AwsMaxAttempts = EnvironmentSettingKt.getIntEnvSetting().invoke("aws.maxAttempts", "AWS_MAX_ATTEMPTS");
        AwsRetryMode = new EnvironmentSetting<>(new Function1<String, RetryMode>() { // from class: aws.sdk.kotlin.runtime.config.AwsSdkSetting$special$$inlined$enumEnvSetting$1
            @Override // kotlin.jvm.functions.Function1
            public final RetryMode invoke(String str) {
                RetryMode retryMode;
                String strValue = str;
                Intrinsics.checkNotNullParameter(strValue, "strValue");
                RetryMode[] retryModeArrValues = RetryMode.values();
                int length = retryModeArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        retryMode = null;
                        break;
                    }
                    retryMode = retryModeArrValues[i2];
                    if (StringsKt__StringsJVMKt.equals(retryMode.name(), strValue, true)) {
                        break;
                    }
                    i2++;
                }
                if (retryMode != null) {
                    return retryMode;
                }
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Value ", strValue, " is not supported, should be one of ");
                sbM.append(ArraysKt___ArraysKt.joinToString$default(retryModeArrValues, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                throw new ClientException(sbM.toString());
            }
        }, "aws.retryMode", "AWS_RETRY_MODE", null);
        AwsUseFipsEndpoint = EnvironmentSettingKt.getBoolEnvSetting().invoke("aws.useFipsEndpoint", "AWS_USE_FIPS_ENDPOINT");
        AwsUseDualStackEndpoint = EnvironmentSettingKt.getBoolEnvSetting().invoke("aws.useDualstackEndpoint", "AWS_USE_DUALSTACK_ENDPOINT");
        EnvironmentSetting.Companion companion = EnvironmentSetting.Companion;
        AwsSdkSetting$AwsEndpointUrl$1 awsSdkSetting$AwsEndpointUrl$1 = new AwsSdkSetting$AwsEndpointUrl$1(1, Url.Companion, Url.Companion.class, "parse", "parse(Ljava/lang/String;Laws/smithy/kotlin/runtime/net/url/UrlEncoding;)Laws/smithy/kotlin/runtime/net/url/Url;", 0);
        companion.getClass();
        AwsEndpointUrl = EnvironmentSetting.Companion.invoke$lambda$0((Function1) EnvironmentSetting.Companion.invoke(awsSdkSetting$AwsEndpointUrl$1).f$0, "aws.endpointUrl", "AWS_ENDPOINT_URL");
        AwsIgnoreEndpointUrls = EnvironmentSettingKt.getBoolEnvSetting().invoke("aws.ignoreConfiguredEndpointUrls", "AWS_IGNORE_CONFIGURED_ENDPOINT_URLS");
        AwsAccountIdEndpointMode = new EnvironmentSetting<>(new Function1<String, AccountIdEndpointMode>() { // from class: aws.sdk.kotlin.runtime.config.AwsSdkSetting$special$$inlined$enumEnvSetting$2
            @Override // kotlin.jvm.functions.Function1
            public final AccountIdEndpointMode invoke(String str) {
                AccountIdEndpointMode accountIdEndpointMode;
                String strValue = str;
                Intrinsics.checkNotNullParameter(strValue, "strValue");
                AccountIdEndpointMode[] accountIdEndpointModeArrValues = AccountIdEndpointMode.values();
                int length = accountIdEndpointModeArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        accountIdEndpointMode = null;
                        break;
                    }
                    accountIdEndpointMode = accountIdEndpointModeArrValues[i2];
                    if (StringsKt__StringsJVMKt.equals(accountIdEndpointMode.name(), strValue, true)) {
                        break;
                    }
                    i2++;
                }
                if (accountIdEndpointMode != null) {
                    return accountIdEndpointMode;
                }
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Value ", strValue, " is not supported, should be one of ");
                sbM.append(ArraysKt___ArraysKt.joinToString$default(accountIdEndpointModeArrValues, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                throw new ClientException(sbM.toString());
            }
        }, "aws.accountIdEndpointMode", "AWS_ACCOUNT_ID_ENDPOINT_MODE", null);
        AwsDisableRequestCompression = EnvironmentSettingKt.getBoolEnvSetting().invoke("aws.disableRequestCompression", "AWS_DISABLE_REQUEST_COMPRESSION");
        AwsRequestMinCompressionSizeBytes = EnvironmentSettingKt.getLongEnvSetting().invoke("aws.requestMinCompressionSizeBytes", "AWS_REQUEST_MIN_COMPRESSION_SIZE_BYTES");
        AwsSigV4aSigningRegionSet = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.sigV4aSigningRegionSet", "AWS_SIGV4A_SIGNING_REGION_SET");
        AwsEndpointDiscoveryEnabled = EnvironmentSettingKt.getBoolEnvSetting().invoke("aws.endpointDiscoveryEnabled", "AWS_ENABLE_ENDPOINT_DISCOVERY");
        AwsRequestChecksumCalculation = new EnvironmentSetting<>(new Function1<String, RequestHttpChecksumConfig>() { // from class: aws.sdk.kotlin.runtime.config.AwsSdkSetting$special$$inlined$enumEnvSetting$3
            @Override // kotlin.jvm.functions.Function1
            public final RequestHttpChecksumConfig invoke(String str) {
                RequestHttpChecksumConfig requestHttpChecksumConfig;
                String strValue = str;
                Intrinsics.checkNotNullParameter(strValue, "strValue");
                RequestHttpChecksumConfig[] requestHttpChecksumConfigArrValues = RequestHttpChecksumConfig.values();
                int length = requestHttpChecksumConfigArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        requestHttpChecksumConfig = null;
                        break;
                    }
                    requestHttpChecksumConfig = requestHttpChecksumConfigArrValues[i2];
                    if (StringsKt__StringsJVMKt.equals(requestHttpChecksumConfig.name(), strValue, true)) {
                        break;
                    }
                    i2++;
                }
                if (requestHttpChecksumConfig != null) {
                    return requestHttpChecksumConfig;
                }
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Value ", strValue, " is not supported, should be one of ");
                sbM.append(ArraysKt___ArraysKt.joinToString$default(requestHttpChecksumConfigArrValues, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                throw new ClientException(sbM.toString());
            }
        }, "aws.requestChecksumCalculation", "AWS_REQUEST_CHECKSUM_CALCULATION", null);
        AwsResponseChecksumValidation = new EnvironmentSetting<>(new Function1<String, ResponseHttpChecksumConfig>() { // from class: aws.sdk.kotlin.runtime.config.AwsSdkSetting$special$$inlined$enumEnvSetting$4
            @Override // kotlin.jvm.functions.Function1
            public final ResponseHttpChecksumConfig invoke(String str) {
                ResponseHttpChecksumConfig responseHttpChecksumConfig;
                String strValue = str;
                Intrinsics.checkNotNullParameter(strValue, "strValue");
                ResponseHttpChecksumConfig[] responseHttpChecksumConfigArrValues = ResponseHttpChecksumConfig.values();
                int length = responseHttpChecksumConfigArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        responseHttpChecksumConfig = null;
                        break;
                    }
                    responseHttpChecksumConfig = responseHttpChecksumConfigArrValues[i2];
                    if (StringsKt__StringsJVMKt.equals(responseHttpChecksumConfig.name(), strValue, true)) {
                        break;
                    }
                    i2++;
                }
                if (responseHttpChecksumConfig != null) {
                    return responseHttpChecksumConfig;
                }
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Value ", strValue, " is not supported, should be one of ");
                sbM.append(ArraysKt___ArraysKt.joinToString$default(responseHttpChecksumConfigArrValues, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                throw new ClientException(sbM.toString());
            }
        }, "aws.responseChecksumValidation", "AWS_RESPONSE_CHECKSUM_VALIDATION", null);
        AwsAuthSchemePreference = EnvironmentSettingKt.getStrEnvSetting().invoke("aws.authSchemePreference", "AWS_AUTH_SCHEME_PREFERENCE");
    }

    private AwsSdkSetting() {
    }

    public static EnvironmentSetting getAwsAccessKeyId() {
        return AwsAccessKeyId;
    }

    public static EnvironmentSetting getAwsAccountId() {
        return AwsAccountId;
    }

    public static EnvironmentSetting getAwsAccountIdEndpointMode() {
        return AwsAccountIdEndpointMode;
    }

    public static EnvironmentSetting getAwsAppId() {
        return AwsAppId;
    }

    public static EnvironmentSetting getAwsAuthSchemePreference() {
        return AwsAuthSchemePreference;
    }

    public static EnvironmentSetting getAwsConfigFile() {
        return AwsConfigFile;
    }

    public static EnvironmentSetting getAwsContainerAuthorizationToken() {
        return AwsContainerAuthorizationToken;
    }

    public static EnvironmentSetting getAwsContainerAuthorizationTokenFile() {
        return AwsContainerAuthorizationTokenFile;
    }

    public static EnvironmentSetting getAwsContainerCredentialsFullUri() {
        return AwsContainerCredentialsFullUri;
    }

    public static EnvironmentSetting getAwsContainerCredentialsRelativeUri() {
        return AwsContainerCredentialsRelativeUri;
    }

    public static EnvironmentSetting getAwsDisableRequestCompression() {
        return AwsDisableRequestCompression;
    }

    public static EnvironmentSetting getAwsEc2InstanceProfileName() {
        return AwsEc2InstanceProfileName;
    }

    public static EnvironmentSetting getAwsEc2MetadataDisabled() {
        return AwsEc2MetadataDisabled;
    }

    public static EnvironmentSetting getAwsEc2MetadataServiceEndpoint() {
        return AwsEc2MetadataServiceEndpoint;
    }

    public static EnvironmentSetting getAwsEc2MetadataServiceEndpointMode() {
        return AwsEc2MetadataServiceEndpointMode;
    }

    public static EnvironmentSetting getAwsEndpointDiscoveryEnabled() {
        return AwsEndpointDiscoveryEnabled;
    }

    public static EnvironmentSetting getAwsEndpointUrl() {
        return AwsEndpointUrl;
    }

    public static EnvironmentSetting getAwsIgnoreEndpointUrls() {
        return AwsIgnoreEndpointUrls;
    }

    public static EnvironmentSetting getAwsMaxAttempts() {
        return AwsMaxAttempts;
    }

    public static EnvironmentSetting getAwsProfile() {
        return AwsProfile;
    }

    public static EnvironmentSetting getAwsRegion() {
        return AwsRegion;
    }

    public static EnvironmentSetting getAwsRequestChecksumCalculation() {
        return AwsRequestChecksumCalculation;
    }

    public static EnvironmentSetting getAwsRequestMinCompressionSizeBytes() {
        return AwsRequestMinCompressionSizeBytes;
    }

    public static EnvironmentSetting getAwsResponseChecksumValidation() {
        return AwsResponseChecksumValidation;
    }

    public static EnvironmentSetting getAwsRetryMode() {
        return AwsRetryMode;
    }

    public static EnvironmentSetting getAwsRoleArn() {
        return AwsRoleArn;
    }

    public static EnvironmentSetting getAwsRoleSessionName() {
        return AwsRoleSessionName;
    }

    public static EnvironmentSetting getAwsSecretAccessKey() {
        return AwsSecretAccessKey;
    }

    public static EnvironmentSetting getAwsSessionToken() {
        return AwsSessionToken;
    }

    public static EnvironmentSetting getAwsSharedCredentialsFile() {
        return AwsSharedCredentialsFile;
    }

    public static EnvironmentSetting getAwsSigV4aSigningRegionSet() {
        return AwsSigV4aSigningRegionSet;
    }

    public static EnvironmentSetting getAwsUseDualStackEndpoint() {
        return AwsUseDualStackEndpoint;
    }

    public static EnvironmentSetting getAwsUseFipsEndpoint() {
        return AwsUseFipsEndpoint;
    }

    public static EnvironmentSetting getAwsWebIdentityTokenFile() {
        return AwsWebIdentityTokenFile;
    }
}
