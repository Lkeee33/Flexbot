package com.amazon.rabbit.android.data.tcs;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.transcommunication.CallMetadataType;
import com.amazon.transcommunication.CommunicationMedium;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public interface TcsGateway {
    public static final Long UNKNOWN_WAIT_TIME = -100L;

    Long getContactStatus();

    boolean initiateCallToAgent(String str, String str2, String str3, Map<CallMetadataType, String> map) throws NetworkFailureException, GatewayException;

    boolean initiateCallToCustomer(String str, String str2, String str3, String str4, Map<CallMetadataType, String> map) throws NetworkFailureException, GatewayException;

    String initiateOTPVerification(String str, CommunicationMedium communicationMedium, String str2, String str3, String str4) throws NetworkFailureException, GatewayException;

    boolean verifyOTP(String str, CommunicationMedium communicationMedium, String str2, String str3, String str4, String str5) throws NetworkFailureException, GatewayException;
}
