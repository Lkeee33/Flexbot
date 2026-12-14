package com.amazonaws.services.iot.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.iot.model.CancelDetectMitigationActionsTaskRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes18.dex */
public class CancelDetectMitigationActionsTaskRequestMarshaller implements Marshaller<Request<CancelDetectMitigationActionsTaskRequest>, CancelDetectMitigationActionsTaskRequest> {
    @Override // com.amazonaws.transform.Marshaller
    public Request<CancelDetectMitigationActionsTaskRequest> marshall(CancelDetectMitigationActionsTaskRequest cancelDetectMitigationActionsTaskRequest) {
        if (cancelDetectMitigationActionsTaskRequest == null) {
            throw new AmazonClientException("Invalid argument passed to marshall(CancelDetectMitigationActionsTaskRequest)");
        }
        DefaultRequest defaultRequest = new DefaultRequest(cancelDetectMitigationActionsTaskRequest, "AWSIot");
        defaultRequest.setHttpMethod(HttpMethodName.PUT);
        defaultRequest.setResourcePath("/detect/mitigationactions/tasks/{taskId}/cancel".replace("{taskId}", cancelDetectMitigationActionsTaskRequest.getTaskId() == null ? "" : StringUtils.fromString(cancelDetectMitigationActionsTaskRequest.getTaskId())));
        defaultRequest.addHeader("Content-Length", WebrtcBuildVersion.maint_version);
        defaultRequest.setContent(new ByteArrayInputStream(new byte[0]));
        if (!defaultRequest.getHeaders().containsKey("Content-Type")) {
            defaultRequest.addHeader("Content-Type", "application/x-amz-json-1.0");
        }
        return defaultRequest;
    }
}
