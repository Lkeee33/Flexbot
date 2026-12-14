package aws.smithy.kotlin.runtime.util;

import java.util.Map;

/* JADX INFO: compiled from: EnvironmentProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface EnvironmentProvider {
    Map<String, String> getAllEnvVars();

    String getenv(String str);
}
