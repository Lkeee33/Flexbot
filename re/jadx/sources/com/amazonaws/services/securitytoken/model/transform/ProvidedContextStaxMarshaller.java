package com.amazonaws.services.securitytoken.model.transform;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.ProvidedContext;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class ProvidedContextStaxMarshaller {
    private static ProvidedContextStaxMarshaller instance;

    public static ProvidedContextStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new ProvidedContextStaxMarshaller();
        }
        return instance;
    }

    public void marshall(ProvidedContext providedContext, Request<?> request, String str) {
        if (providedContext.getProviderArn() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "ProviderArn"), StringUtils.fromString(providedContext.getProviderArn()));
        }
        if (providedContext.getContextAssertion() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "ContextAssertion"), StringUtils.fromString(providedContext.getContextAssertion()));
        }
    }
}
