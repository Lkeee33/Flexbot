package com.amazon.rabbit.android.dvic.business.servicegateway;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.HTTPResponse;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: DVICServiceGateway.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J$\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J$\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&J$\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&J$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&J$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&J$\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/servicegateway/DVICServiceGateway;", "", "getDriverToVehicleStateServiceRequest", "Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", "Lcom/google/gson/JsonObject;", "Lorg/json/JSONObject;", "sessionId", "", "retryCounter", "", "getVehicleStatusServiceRequest", "vin", "submitCheckInInspectionReportServiceRequest", "requestPayload", "submitCheckInScannedVehicleServiceRequest", "submitCheckOutInspectionReportServiceRequest", "submitCheckOutScannedVehicleServiceRequest", "submitRepairCertificationServiceRequest", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DVICServiceGateway {
    HTTPResponse<JsonObject, JSONObject> getDriverToVehicleStateServiceRequest(String sessionId, double retryCounter) throws NetworkFailureException, GatewayException;

    HTTPResponse<JsonObject, JSONObject> getVehicleStatusServiceRequest(String vin, double retryCounter) throws NetworkFailureException, GatewayException;

    HTTPResponse<JsonObject, JSONObject> submitCheckInInspectionReportServiceRequest(JsonObject requestPayload, double retryCounter) throws NetworkFailureException, GatewayException;

    HTTPResponse<JsonObject, JSONObject> submitCheckInScannedVehicleServiceRequest(JsonObject requestPayload, double retryCounter) throws NetworkFailureException, GatewayException;

    HTTPResponse<JsonObject, JSONObject> submitCheckOutInspectionReportServiceRequest(JsonObject requestPayload, double retryCounter) throws NetworkFailureException, GatewayException;

    HTTPResponse<JsonObject, JSONObject> submitCheckOutScannedVehicleServiceRequest(JsonObject requestPayload, double retryCounter) throws NetworkFailureException, GatewayException;

    HTTPResponse<JsonObject, JSONObject> submitRepairCertificationServiceRequest(JsonObject requestPayload, double retryCounter) throws NetworkFailureException, GatewayException;
}
