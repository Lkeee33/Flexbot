package aws.sdk.kotlin.runtime.config;

/* JADX INFO: compiled from: AwsSdkClientConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface AwsSdkClientConfig$Builder {
    String getApplicationId();

    String getRegion();

    Boolean getUseDualStack();

    Boolean getUseFips();

    void setApplicationId(String str);

    void setRegion(String str);

    void setUseDualStack(Boolean bool);

    void setUseFips(Boolean bool);
}
