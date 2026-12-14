package aws.smithy.kotlin.runtime.client.config;

/* JADX INFO: compiled from: HttpChecksumConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpChecksumConfig$Builder {
    RequestHttpChecksumConfig getRequestChecksumCalculation();

    ResponseHttpChecksumConfig getResponseChecksumValidation();

    void setRequestChecksumCalculation();

    void setResponseChecksumValidation();
}
