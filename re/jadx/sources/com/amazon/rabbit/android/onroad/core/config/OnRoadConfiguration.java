package com.amazon.rabbit.android.onroad.core.config;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.commonModels.VolumeDimensions;
import com.amazon.rabbit.android.onroad.core.avd.data.AgeVerifiedDeliveryConfiguration;
import com.amazon.rabbit.android.onroad.core.data.disposition.BaseDispositionOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.CancelExchangeOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.DeliveryOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.FallbackOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.ReturnOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.ServicesCanceledOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.UnPickupableOption;
import com.amazon.rabbit.android.onroad.core.data.disposition.UndeliverableOption;
import com.amazon.rabbit.android.presentation.reason.ReturnMenuReason;
import com.amazon.rabbit.android.shared.data.time.TimeWindow;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnRoadConfiguration.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0018\u0010W\u001a\b\u0012\u0004\u0012\u00020X0\t2\b\u0010Y\u001a\u0004\u0018\u00010ZH&J\u000e\u0010[\u001a\b\u0012\u0004\u0012\u00020X0\tH&J\u000e\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u001c\u0010]\u001a\u0004\u0018\u00010X2\u0006\u0010^\u001a\u00020_2\b\u0010Y\u001a\u0004\u0018\u00010ZH&J\u0012\u0010`\u001a\u0004\u0018\u00010\n2\u0006\u0010^\u001a\u00020_H&J\u0012\u0010a\u001a\u0004\u0018\u00010b2\u0006\u0010^\u001a\u00020_H&J\u0012\u0010c\u001a\u0004\u0018\u00010\n2\u0006\u0010^\u001a\u00020_H&J\u0010\u0010d\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\tH&J\u0012\u0010e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010^\u001a\u00020_H&J\u0012\u0010f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010g\u001a\u00020hH&J\u0012\u0010i\u001a\u0004\u0018\u00010\u001a2\u0006\u0010g\u001a\u00020hH&J\b\u0010j\u001a\u00020#H&J\b\u0010k\u001a\u00020#H&J\b\u0010l\u001a\u00020#H&J\b\u0010m\u001a\u00020#H&J\b\u0010n\u001a\u00020#H&J\b\u0010o\u001a\u00020#H&J\b\u0010p\u001a\u00020#H&J\b\u0010q\u001a\u00020#H&J\b\u0010r\u001a\u00020#H&J\b\u0010s\u001a\u00020#H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\fR\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\fR\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\fR\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\fR\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\fR\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010$R\u0012\u0010%\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010$R\u0012\u0010&\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0012\u0010'\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010$R\u0012\u0010(\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010$R\u0012\u0010)\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010$R\u0012\u0010*\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010$R\u0012\u0010+\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010$R\u0012\u0010-\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010$R\u0018\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\fR\u0018\u00101\u001a\b\u0012\u0004\u0012\u00020/0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\fR\u0012\u00103\u001a\u000204X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0012\u00107\u001a\u000204X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00106R\u0012\u00109\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010$R\u0012\u0010:\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010$R\u0012\u0010;\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010$R\u0012\u0010<\u001a\u00020=X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0012\u0010@\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010$R\u0012\u0010A\u001a\u00020BX¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0012\u0010E\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010$R\u0012\u0010F\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010$R\u0012\u0010G\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010$R\u0012\u0010H\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010$R\u0012\u0010I\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010$R\u0012\u0010J\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010$R\u0012\u0010K\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010$R\u0012\u0010L\u001a\u000204X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u00106R\u0012\u0010N\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010$R\u0012\u0010P\u001a\u00020QX¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0012\u0010T\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010$R\u0012\u0010V\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010$¨\u0006tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfiguration;", "", "mailSlotDimensions", "Lcom/amazon/rabbit/android/data/commonModels/VolumeDimensions;", "getMailSlotDimensions", "()Lcom/amazon/rabbit/android/data/commonModels/VolumeDimensions;", "alternateMailSlotDimensions", "getAlternateMailSlotDimensions", "undeliverableOptions", "", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/UndeliverableOption;", "getUndeliverableOptions", "()Ljava/util/List;", "cancelExchangeOptions", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/CancelExchangeOption;", "getCancelExchangeOptions", "fallbackOptions", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/FallbackOption;", "getFallbackOptions", "unPickupableOptions", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/UnPickupableOption;", "getUnPickupableOptions", "servicesCanceledOptions", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/ServicesCanceledOption;", "getServicesCanceledOptions", "returnOptions", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/ReturnOption;", "getReturnOptions", "returnOptionsForExchange", "getReturnOptionsForExchange", "returnOptionsForSpoo", "getReturnOptionsForSpoo", "partialRejectsReturnOptions", "getPartialRejectsReturnOptions", "isEnableStopRegrouping", "", "()Z", "isEnableDeliveryGeofencing", "isEnableCallCustomerDirectly", "isCustomerVerifiedDelivery", "isEnableNoSequencing", "isEnableBarcodeTruncation", "isCollectingGeotraces", "showSignatureForPickup", "getShowSignatureForPickup", "isEnableServiceAreaSelection", "cReturnPickupWindows", "Lcom/amazon/rabbit/android/shared/data/time/TimeWindow;", "getCReturnPickupWindows", "mfnPickupWindows", "getMfnPickupWindows", "stationCheckInRadius", "", "getStationCheckInRadius", "()I", "waypointCheckInRadius", "getWaypointCheckInRadius", "isCardPaymentSupported", "isEnableDoorstepCashLoad", "isSaveCustomerCardFeatureEnabled", "maxOverpay", "Ljava/math/BigDecimal;", "getMaxOverpay", "()Ljava/math/BigDecimal;", "isEnablePickupLateTag", "ageVerifiedDeliveryConfiguration", "Lcom/amazon/rabbit/android/onroad/core/avd/data/AgeVerifiedDeliveryConfiguration;", "getAgeVerifiedDeliveryConfiguration", "()Lcom/amazon/rabbit/android/onroad/core/avd/data/AgeVerifiedDeliveryConfiguration;", "isShowNavigationDisclaimer", "isEnableCallDispatcher", "isDockDoorScanRequired", "isEnableAgeVerificationChallenge", "isShowNoRecipientNeededMessage", "isShowDoNotDisturbMessage", "isDisableSkipStopDialog", "geocodeScopeFilterCriterion", "getGeocodeScopeFilterCriterion", "showMailboxDeliveryWarning", "getShowMailboxDeliveryWarning", "defaultCurrency", "", "getDefaultCurrency", "()Ljava/lang/String;", "showContainerInfoOnDelivery", "getShowContainerInfoOnDelivery", "isGroupStopsExperienceEnabled", "getDeliveryOptions", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "getIndiaUnattendedDeliveryOptions", "getIndiaUnattendedUndeliverableOptions", "getDeliverableOptionByReasonCode", "reasonCode", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "getUndeliverableOptionByReasonCode", "getExceptionReasonByReasonCode", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/BaseDispositionOption;", "getIndiaUnattendedUndeliverableOptionByReasonCode", "getAcceptableGeocodeScopes", "getCancelExchangeOptionByReasonCode", "getReturnOptionByMenuReason", "menuReason", "Lcom/amazon/rabbit/android/presentation/reason/ReturnMenuReason;", "getPartialRejectsReturnOptionsByMenuReason", "shouldCallCustomerForException", "showFullAddress", "shouldSyncPickupEventsInPriority", "shouldFilterGeocodeByScope", "shouldGenerateStationStopForDP", "isCustomerVerifiedDeliveryEnhancedExperience", "isSellerVerifiedDelivery", "shouldGenerateCashUpdateAction", "isRetriggerOTPEnabled", "isRabbitCacheNtpSkewEnabled", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnRoadConfiguration {
    List<Integer> getAcceptableGeocodeScopes();

    AgeVerifiedDeliveryConfiguration getAgeVerifiedDeliveryConfiguration();

    VolumeDimensions getAlternateMailSlotDimensions();

    List<TimeWindow> getCReturnPickupWindows();

    CancelExchangeOption getCancelExchangeOptionByReasonCode(TransportObjectReason reasonCode);

    List<CancelExchangeOption> getCancelExchangeOptions();

    String getDefaultCurrency();

    DeliveryOption getDeliverableOptionByReasonCode(TransportObjectReason reasonCode, WeblabManager weblabManager);

    List<DeliveryOption> getDeliveryOptions(WeblabManager weblabManager);

    BaseDispositionOption getExceptionReasonByReasonCode(TransportObjectReason reasonCode);

    List<FallbackOption> getFallbackOptions();

    int getGeocodeScopeFilterCriterion();

    List<DeliveryOption> getIndiaUnattendedDeliveryOptions();

    UndeliverableOption getIndiaUnattendedUndeliverableOptionByReasonCode(TransportObjectReason reasonCode);

    List<UndeliverableOption> getIndiaUnattendedUndeliverableOptions();

    VolumeDimensions getMailSlotDimensions();

    BigDecimal getMaxOverpay();

    List<TimeWindow> getMfnPickupWindows();

    List<ReturnOption> getPartialRejectsReturnOptions();

    ReturnOption getPartialRejectsReturnOptionsByMenuReason(ReturnMenuReason menuReason);

    ReturnOption getReturnOptionByMenuReason(ReturnMenuReason menuReason);

    List<ReturnOption> getReturnOptions();

    List<ReturnOption> getReturnOptionsForExchange();

    List<ReturnOption> getReturnOptionsForSpoo();

    List<ServicesCanceledOption> getServicesCanceledOptions();

    boolean getShowContainerInfoOnDelivery();

    boolean getShowMailboxDeliveryWarning();

    boolean getShowSignatureForPickup();

    int getStationCheckInRadius();

    List<UnPickupableOption> getUnPickupableOptions();

    UndeliverableOption getUndeliverableOptionByReasonCode(TransportObjectReason reasonCode);

    List<UndeliverableOption> getUndeliverableOptions();

    int getWaypointCheckInRadius();

    boolean isCardPaymentSupported();

    boolean isCollectingGeotraces();

    boolean isCustomerVerifiedDelivery();

    boolean isCustomerVerifiedDeliveryEnhancedExperience();

    boolean isDisableSkipStopDialog();

    boolean isDockDoorScanRequired();

    boolean isEnableAgeVerificationChallenge();

    boolean isEnableBarcodeTruncation();

    boolean isEnableCallCustomerDirectly();

    boolean isEnableCallDispatcher();

    boolean isEnableDeliveryGeofencing();

    boolean isEnableDoorstepCashLoad();

    boolean isEnableNoSequencing();

    boolean isEnablePickupLateTag();

    boolean isEnableServiceAreaSelection();

    boolean isEnableStopRegrouping();

    boolean isGroupStopsExperienceEnabled();

    boolean isRabbitCacheNtpSkewEnabled();

    boolean isRetriggerOTPEnabled();

    boolean isSaveCustomerCardFeatureEnabled();

    boolean isSellerVerifiedDelivery();

    boolean isShowDoNotDisturbMessage();

    boolean isShowNavigationDisclaimer();

    boolean isShowNoRecipientNeededMessage();

    boolean shouldCallCustomerForException();

    boolean shouldFilterGeocodeByScope();

    boolean shouldGenerateCashUpdateAction();

    boolean shouldGenerateStationStopForDP();

    boolean shouldSyncPickupEventsInPriority();

    boolean showFullAddress();
}
