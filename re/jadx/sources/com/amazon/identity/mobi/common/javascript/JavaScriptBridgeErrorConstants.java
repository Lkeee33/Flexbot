package com.amazon.identity.mobi.common.javascript;

import com.amazon.identity.mobi.common.javascript.type.JavaScriptBridgeError;
import com.amazon.identity.mobi.common.javascript.type.JavaScriptBridgeErrorDetails;

/* JADX INFO: loaded from: classes24.dex */
public final class JavaScriptBridgeErrorConstants {
    public static final JavaScriptBridgeError GENERAL_ERROR;
    public static final JavaScriptBridgeErrorDetails GENERAL_ERROR_DETAILS;
    public static final JavaScriptBridgeError INPUT_ERROR;
    public static final JavaScriptBridgeErrorDetails INPUT_ERROR_DETAILS;
    public static final JavaScriptBridgeError NOT_SUPPORTED_ERROR;
    public static final JavaScriptBridgeErrorDetails NOT_SUPPORTED_ERROR_DETAILS;
    public static final JavaScriptBridgeError SERVICE_ERROR;
    public static final JavaScriptBridgeErrorDetails SERVICE_ERROR_DETAILS;

    static {
        JavaScriptBridgeErrorDetails javaScriptBridgeErrorDetailsBuild = JavaScriptBridgeErrorDetails.builder().mapErrorMessage("The API input is invalid JSON").build();
        INPUT_ERROR_DETAILS = javaScriptBridgeErrorDetailsBuild;
        JavaScriptBridgeErrorDetails javaScriptBridgeErrorDetailsBuild2 = JavaScriptBridgeErrorDetails.builder().mapErrorMessage("An internal MAP error exception occurred").build();
        GENERAL_ERROR_DETAILS = javaScriptBridgeErrorDetailsBuild2;
        JavaScriptBridgeErrorDetails javaScriptBridgeErrorDetailsBuild3 = JavaScriptBridgeErrorDetails.builder().mapErrorMessage("This call is unsupported in MAP").build();
        NOT_SUPPORTED_ERROR_DETAILS = javaScriptBridgeErrorDetailsBuild3;
        JavaScriptBridgeErrorDetails javaScriptBridgeErrorDetailsBuild4 = JavaScriptBridgeErrorDetails.builder().mapErrorMessage("A backend service error occurred").build();
        SERVICE_ERROR_DETAILS = javaScriptBridgeErrorDetailsBuild4;
        INPUT_ERROR = JavaScriptBridgeError.builder().errorCode("Input_Error").errorDetails(javaScriptBridgeErrorDetailsBuild).build();
        GENERAL_ERROR = JavaScriptBridgeError.builder().errorCode("General_Error").errorDetails(javaScriptBridgeErrorDetailsBuild2).build();
        NOT_SUPPORTED_ERROR = JavaScriptBridgeError.builder().errorCode("Not_Supported").errorDetails(javaScriptBridgeErrorDetailsBuild3).build();
        SERVICE_ERROR = JavaScriptBridgeError.builder().errorCode("Service_Error").errorDetails(javaScriptBridgeErrorDetailsBuild4).build();
    }

    private JavaScriptBridgeErrorConstants() {
    }
}
