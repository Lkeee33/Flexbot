package aws.sdk.kotlin.runtime.config.profile;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AwsConfigLoader.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AwsConfigurationSource {
    public final String configPath;
    public final String credentialsPath;
    public final String profile;

    public AwsConfigurationSource(String profile, String configPath, String credentialsPath) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(configPath, "configPath");
        Intrinsics.checkNotNullParameter(credentialsPath, "credentialsPath");
        this.profile = profile;
        this.configPath = configPath;
        this.credentialsPath = credentialsPath;
    }

    public static AwsConfigurationSource copy$default(AwsConfigurationSource awsConfigurationSource, String profile, String configPath, String credentialsPath, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            profile = awsConfigurationSource.profile;
        }
        if ((i2 & 2) != 0) {
            configPath = awsConfigurationSource.configPath;
        }
        if ((i2 & 4) != 0) {
            credentialsPath = awsConfigurationSource.credentialsPath;
        }
        awsConfigurationSource.getClass();
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(configPath, "configPath");
        Intrinsics.checkNotNullParameter(credentialsPath, "credentialsPath");
        return new AwsConfigurationSource(profile, configPath, credentialsPath);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwsConfigurationSource)) {
            return false;
        }
        AwsConfigurationSource awsConfigurationSource = (AwsConfigurationSource) obj;
        return Intrinsics.areEqual(this.profile, awsConfigurationSource.profile) && Intrinsics.areEqual(this.configPath, awsConfigurationSource.configPath) && Intrinsics.areEqual(this.credentialsPath, awsConfigurationSource.credentialsPath);
    }

    public final int hashCode() {
        return this.credentialsPath.hashCode() + c$$ExternalSyntheticOutline0.m(this.profile.hashCode() * 31, 31, this.configPath);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AwsConfigurationSource(profile=");
        sb.append(this.profile);
        sb.append(", configPath=");
        sb.append(this.configPath);
        sb.append(", credentialsPath=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.credentialsPath, sb);
    }
}
