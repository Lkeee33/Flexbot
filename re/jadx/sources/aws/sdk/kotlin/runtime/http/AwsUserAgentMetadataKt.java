package aws.sdk.kotlin.runtime.http;

import aws.sdk.kotlin.runtime.http.operation.CustomUserAgentMetadata;
import aws.smithy.kotlin.runtime.util.OperatingSystem;
import aws.smithy.kotlin.runtime.util.PlatformEnvironProvider;
import aws.smithy.kotlin.runtime.util.PlatformProvider;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import io.ktor.util.date.GMTDateParser;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AwsUserAgentMetadata.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AwsUserAgentMetadataKt {
    public static final String AWS_APP_ID_ENV = "AWS_SDK_UA_APP_ID";
    public static final String AWS_APP_ID_PROP = "aws.userAgentAppId";
    public static final String AWS_EXECUTION_ENV = "AWS_EXECUTION_ENV";
    public static final int BUSINESS_METRICS_MAX_LENGTH = 1024;
    public static final String FRAMEWORK_METADATA_ENV = "AWS_FRAMEWORK_METADATA";
    public static final String FRAMEWORK_METADATA_PROP = "aws.frameworkMetadata";
    private static final String USER_AGENT_SPEC_VERSION = "2.1";
    private static final Set<Character> VALID_TCHAR_NO_HASH = SetsKt__SetsKt.setOf((Object[]) new Character[]{'!', '$', '%', '&', '\'', Character.valueOf(GMTDateParser.ANY), '+', '-', '.', '^', '_', '`', '|', '~'});

    private static final ExecutionEnvMetadata detectExecEnv(PlatformEnvironProvider platformEnvironProvider) {
        String str = platformEnvironProvider.getenv(AWS_EXECUTION_ENV);
        if (str != null) {
            return new ExecutionEnvMetadata(str);
        }
        return null;
    }

    private static final String encodeUaToken(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == ' ') {
                sb.append("_");
            } else if (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || (('0' <= cCharAt && cCharAt < ':') || VALID_TCHAR_NO_HASH.contains(Character.valueOf(cCharAt))))) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static final AwsUserAgentMetadata loadAwsUserAgentMetadataFromEnvironment(PlatformProvider provider, ApiMetadata apiMeta, String str) {
        String str2;
        FrameworkMetadata frameworkMetadata;
        Intrinsics.checkNotNullParameter(provider, "platform");
        Intrinsics.checkNotNullParameter(apiMeta, "apiMeta");
        SdkMetadata sdkMetadata = new SdkMetadata("kotlin", apiMeta.version);
        OperatingSystem operatingSystemOsInfo = provider.osInfo();
        OsMetadata osMetadata = new OsMetadata(operatingSystemOsInfo.family, operatingSystemOsInfo.version);
        LanguageMetadata languageMetadataPlatformLanguageMetadata = AwsUserAgentMetadataJvmKt.platformLanguageMetadata();
        if (str == null) {
            String property = provider.getProperty(AWS_APP_ID_PROP);
            if (property == null) {
                property = provider.getenv(AWS_APP_ID_ENV);
            }
            str2 = property;
        } else {
            str2 = str;
        }
        FrameworkMetadata.Companion.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        String property2 = provider.getProperty(FRAMEWORK_METADATA_PROP);
        if (property2 == null) {
            property2 = provider.getenv(FRAMEWORK_METADATA_ENV);
        }
        String str3 = property2;
        if (str3 != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new char[]{AbstractJsonLexerKt.COLON}, false, 2, 2, (Object) null);
            if (listSplit$default.size() != 2) {
                throw new IllegalStateException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Invalid value for FRAMEWORK_METADATA: ", str3, "; must be of the form `name:version`").toString());
            }
            frameworkMetadata = new FrameworkMetadata((String) listSplit$default.get(0), (String) listSplit$default.get(1));
        } else {
            frameworkMetadata = null;
        }
        FrameworkMetadata frameworkMetadata2 = frameworkMetadata;
        CustomUserAgentMetadata.INSTANCE.getClass();
        return new AwsUserAgentMetadata(sdkMetadata, apiMeta, osMetadata, languageMetadataPlatformLanguageMetadata, detectExecEnv(provider), frameworkMetadata2, str2, CustomUserAgentMetadata.Companion.fromEnvironment$aws_http(provider));
    }

    public static /* synthetic */ AwsUserAgentMetadata loadAwsUserAgentMetadataFromEnvironment$default(PlatformProvider platformProvider, ApiMetadata apiMetadata, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        return loadAwsUserAgentMetadataFromEnvironment(platformProvider, apiMetadata, str);
    }

    public static final String uaPair(String category, String key, String str) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            return encodeUaToken(category) + '/' + encodeUaToken(key);
        }
        return encodeUaToken(category) + '/' + encodeUaToken(key) + '#' + encodeUaToken(str);
    }

    public static /* synthetic */ String uaPair$default(String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        return uaPair(str, str2, str3);
    }
}
