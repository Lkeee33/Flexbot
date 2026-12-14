package com.amazon.rabbit.android.payments.mposprovider.rabbitinterface;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import com.amazon.rabbit.android.payments.mposprovider.mpos.MposOperationStatusCode;
import com.amazon.rabbit.android.payments.mposprovider.mpos.MposTransactionState;
import com.amazon.rabbit.android.payments.mposprovider.mpos.ezetap.EzeTapPaymentRequest;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MposProviderSDK.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH&J\"\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00102\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\nH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\nH&J\u001e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&J&\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\u001d\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001eH&J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001eH&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u001eH&J\b\u0010'\u001a\u00020\u0003H&J\u0012\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H&J\u0010\u0010,\u001a\u00020\n2\u0006\u0010*\u001a\u00020+H&J\u0016\u0010-\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H&J\u001e\u0010.\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020+2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u000201H&J(\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010+2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H&JF\u00104\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00103\u001a\u00020\b2\u0006\u0010*\u001a\u00020+2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&JT\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010062\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00103\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010+2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&J\u001e\u00107\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\n2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H&J\u0018\u00109\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\nH&¨\u0006:À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/payments/mposprovider/rabbitinterface/MposProviderSDK;", "", "prepareMposDevice", "", "activity", "Landroid/app/Activity;", "initMposSDK", "requestCode", "", "appMode", "", "deviceId", "startMposTransaction", "paymentRequest", "Lcom/amazon/rabbit/android/payments/mposprovider/mpos/ezetap/EzeTapPaymentRequest;", "getMposTransactionState", "Lcom/amazon/rabbit/android/payments/mposprovider/mpos/MposTransactionState;", "trackingId", "setMposTransactionState", "newState", "", "deleteMposTransactionState", "deleteMposPaidTrList", "stopKey", "getTransactionStatusFromHistoryAndUpdateStatus", "historyData", "trackingIds", "checkPendingTransaction", "getBulkTransactionStatus", "wasUserPromptedToPrepareMpos", "", "setUserPromptedToInitializeMpos", "wasUserPrompted", "shouldReinitializeMpos", "isRetryCheckRequired", "isTrainingBuild", "recordMposDevicePrepareTime", "recordMposPrepareMetric", "success", "recordLastFailedTime", "getstatusCodeForPrepareFailed", "Lcom/amazon/rabbit/android/payments/mposprovider/mpos/MposOperationStatusCode;", "data", "Landroid/content/Intent;", "getErrorCode", "getCurrentTransactionState", "getCurrentTransactionStateFromMPOSAndUpdateStatus", "setHandler", "handler", "Landroid/os/Handler;", "handleMposTransactionHistoryActivityResult", "resultCode", "handleMposPayActivityResult", "handleMposBulkTransactionStatusActivityResult", "", "setTrsPaidByPaylink", "trsPaid", "getTrsPaidByPaylink", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MposProviderSDK {
    void checkPendingTransaction(Activity activity, String deviceId);

    void deleteMposPaidTrList(String stopKey);

    void deleteMposTransactionState(String trackingId);

    void getBulkTransactionStatus(Activity activity, List<String> trackingIds, int requestCode);

    MposTransactionState getCurrentTransactionState(List<String> trackingIds);

    MposTransactionState getCurrentTransactionStateFromMPOSAndUpdateStatus(Intent historyData, List<String> trackingIds);

    String getErrorCode(Intent data);

    MposTransactionState getMposTransactionState(String trackingId);

    MposTransactionState getTransactionStatusFromHistoryAndUpdateStatus(String historyData, List<String> trackingIds);

    List<String> getTrsPaidByPaylink(String stopKey);

    MposOperationStatusCode getstatusCodeForPrepareFailed(Intent data);

    Map<String, MposTransactionState> handleMposBulkTransactionStatusActivityResult(Activity activity, int resultCode, Intent data, List<String> trackingIds, int requestCode, String appMode, String deviceId);

    MposTransactionState handleMposPayActivityResult(Activity activity, int resultCode, Intent data, List<String> trackingIds, int requestCode, String appMode, String deviceId);

    MposTransactionState handleMposTransactionHistoryActivityResult(int resultCode, Intent data, List<String> trackingIds);

    void initMposSDK(Activity activity, int requestCode, String appMode, String deviceId);

    void prepareMposDevice(Activity activity);

    void recordLastFailedTime();

    void recordMposDevicePrepareTime();

    void recordMposPrepareMetric(boolean success);

    void setHandler(Handler handler);

    void setMposTransactionState(MposTransactionState newState, List<String> trackingId);

    void setTrsPaidByPaylink(String stopKey, List<String> trsPaid);

    void setUserPromptedToInitializeMpos(boolean wasUserPrompted);

    boolean shouldReinitializeMpos(boolean isRetryCheckRequired, boolean isTrainingBuild);

    void startMposTransaction(EzeTapPaymentRequest paymentRequest);

    boolean wasUserPromptedToPrepareMpos();
}
