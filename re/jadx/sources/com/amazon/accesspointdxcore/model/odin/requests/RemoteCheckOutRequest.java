package com.amazon.accesspointdxcore.model.odin.requests;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.InputStream;

/* JADX INFO: loaded from: classes22.dex */
public class RemoteCheckOutRequest implements OdinRequest {
    private String accessPointId;
    private InputStream checkInData;

    public RemoteCheckOutRequest(String str, InputStream inputStream) {
        if (str == null) {
            throw new NullPointerException("accessPointId is marked non-null but is null");
        }
        if (inputStream == null) {
            throw new NullPointerException("checkInData is marked non-null but is null");
        }
        this.accessPointId = str;
        this.checkInData = inputStream;
    }

    public String getAccessPointId() {
        return this.accessPointId;
    }

    public InputStream getCheckInData() {
        return this.checkInData;
    }

    public String toString() {
        return "RemoteCheckOutRequest(accessPointId=" + getAccessPointId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
