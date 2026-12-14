package com.amazonaws.services.securitytoken.model.transform;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.platform.aspects.AspectsInterpreter;
import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.PolicyDescriptorType;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class PolicyDescriptorTypeStaxMarshaller {
    private static PolicyDescriptorTypeStaxMarshaller instance;

    public static PolicyDescriptorTypeStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new PolicyDescriptorTypeStaxMarshaller();
        }
        return instance;
    }

    public void marshall(PolicyDescriptorType policyDescriptorType, Request<?> request, String str) {
        if (policyDescriptorType.getArn() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, AspectsInterpreter.RUNTIME_RESOURCE), StringUtils.fromString(policyDescriptorType.getArn()));
        }
    }
}
