package com.amazon.rabbit.android.business.tasks.callcustomer;

import com.amazon.transcommunication.CallMetadataType;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: InitiateCallToCustomerRequestManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/tasks/callcustomer/InitiateCallToCustomerRequestManager;", "", "submitInitiateCallToCustomerRequest", "", "customerPhoneNumber", "", "customerCountryCode", "customerStateCode", "callMetadataMap", "", "Lcom/amazon/transcommunication/CallMetadataType;", "initiateCallToCustomerRequestCallback", "Lcom/amazon/rabbit/android/business/tasks/callcustomer/InitiateCallToCustomerRequestCallback;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InitiateCallToCustomerRequestManager {
    void submitInitiateCallToCustomerRequest(String customerPhoneNumber, String customerCountryCode, String customerStateCode, Map<CallMetadataType, String> callMetadataMap, InitiateCallToCustomerRequestCallback initiateCallToCustomerRequestCallback);
}
