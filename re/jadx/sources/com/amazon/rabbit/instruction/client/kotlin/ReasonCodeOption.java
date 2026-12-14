package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReasonCodeOption.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b<\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001gB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010c\u001a\u00020)2\b\u0010d\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010e\u001a\u00020fH\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0019\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0013\u0010$\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u0019\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0015R\u0015\u0010(\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b(\u0010*R\u0015\u0010,\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b,\u0010*R\u0015\u0010-\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b-\u0010*R\u0015\u0010.\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b.\u0010*R\u0015\u0010/\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b0\u0010*R\u0015\u00101\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b2\u0010*R\u0015\u00103\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b4\u0010*R\u0015\u00105\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b6\u0010*R\u0015\u00107\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b7\u0010*R\u0015\u00108\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b8\u0010*R\u0015\u00109\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b:\u0010*R\u0013\u0010;\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\tR\u0019\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0015R\u0013\u0010?\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\tR\u0015\u0010A\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bB\u0010*R\u0015\u0010C\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bD\u0010*R\u0015\u0010E\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bF\u0010*R\u0015\u0010G\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bH\u0010*R\u0015\u0010I\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bJ\u0010*R\u0015\u0010K\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bK\u0010*R\u0015\u0010L\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bL\u0010*R\u0015\u0010M\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bM\u0010*R\u0015\u0010N\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bN\u0010*R\u0015\u0010O\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bP\u0010*R\u0015\u0010Q\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bR\u0010*R\u0015\u0010S\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bT\u0010*R\u0015\u0010U\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bV\u0010*R\u0015\u0010W\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bX\u0010*R\u0015\u0010Y\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bZ\u0010*R\u0015\u0010[\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b\\\u0010*R\u0015\u0010]\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b^\u0010*R\u0015\u0010_\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\b`\u0010*R\u0015\u0010a\u001a\u0004\u0018\u00010)¢\u0006\n\n\u0002\u0010+\u001a\u0004\bb\u0010*¨\u0006h"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption$Builder;)V", "reasonCode", "", "getReasonCode", "()Ljava/lang/String;", "fulfillmentReasonCode", "getFulfillmentReasonCode", "statusCode", "getStatusCode", "itemReasonCode", "getItemReasonCode", "itemStatusCode", "getItemStatusCode", "hideForTrInstructions", "", "getHideForTrInstructions", "()Ljava/util/List;", "showForTrInstructions", "getShowForTrInstructions", "showForTrPickupInstruction", "getShowForTrPickupInstruction", "showForOperationLevels", "getShowForOperationLevels", "showForLockState", "getShowForLockState", "hideForTrClientIds", "getHideForTrClientIds", "showForTrClientIds", "getShowForTrClientIds", "showForOperationAttributes", "getShowForOperationAttributes", "pickupReasonCodeForExchange", "getPickupReasonCodeForExchange", "reasonCodeInstructions", "getReasonCodeInstructions", "isRecipientNameRequired", "", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "isLockerNumberMandatory", "isDoorNumberRequired", "isPhotoOnDelivery", "requiresCustomerNotes", "getRequiresCustomerNotes", "checkDimensions", "getCheckDimensions", "autopopulateCustomerName", "getAutopopulateCustomerName", "launchDeliveryBoxActivity", "getLaunchDeliveryBoxActivity", "isAccessCodeMandatory", "isSignatureRequired", "showOption", "getShowOption", "fallbackReasonCode", "getFallbackReasonCode", "showForDeliveryMethods", "getShowForDeliveryMethods", "returnMenuReason", "getReturnMenuReason", "requireCustomerPresence", "getRequireCustomerPresence", "canOperateOnOrder", "getCanOperateOnOrder", "canOperateOnPackages", "getCanOperateOnPackages", "showInMenu", "getShowInMenu", "availableOutsideGeofence", "getAvailableOutsideGeofence", "isValidForGroupReturn", "isItemVerificationOption", "isAttended", "isRadEligible", "recipientNameRequired", "getRecipientNameRequired", "lockerNumberMandatory", "getLockerNumberMandatory", "doorNumberRequired", "getDoorNumberRequired", "photoOnDelivery", "getPhotoOnDelivery", "accessCodeMandatory", "getAccessCodeMandatory", "signatureRequired", "getSignatureRequired", "validForGroupReturn", "getValidForGroupReturn", "itemVerificationOption", "getItemVerificationOption", "attended", "getAttended", "radEligible", "getRadEligible", "equals", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReasonCodeOption {
    private final Boolean accessCodeMandatory;
    private final Boolean attended;
    private final Boolean autopopulateCustomerName;
    private final Boolean availableOutsideGeofence;
    private final Boolean canOperateOnOrder;
    private final Boolean canOperateOnPackages;
    private final Boolean checkDimensions;
    private final Boolean doorNumberRequired;
    private final String fallbackReasonCode;
    private final String fulfillmentReasonCode;
    private final List<String> hideForTrClientIds;
    private final List<String> hideForTrInstructions;
    private final Boolean isAccessCodeMandatory;
    private final Boolean isAttended;
    private final Boolean isDoorNumberRequired;
    private final Boolean isItemVerificationOption;
    private final Boolean isLockerNumberMandatory;
    private final Boolean isPhotoOnDelivery;
    private final Boolean isRadEligible;
    private final Boolean isRecipientNameRequired;
    private final Boolean isSignatureRequired;
    private final Boolean isValidForGroupReturn;
    private final String itemReasonCode;
    private final String itemStatusCode;
    private final Boolean itemVerificationOption;
    private final Boolean launchDeliveryBoxActivity;
    private final Boolean lockerNumberMandatory;
    private final Boolean photoOnDelivery;
    private final String pickupReasonCodeForExchange;
    private final Boolean radEligible;
    private final String reasonCode;
    private final List<String> reasonCodeInstructions;
    private final Boolean recipientNameRequired;
    private final Boolean requireCustomerPresence;
    private final Boolean requiresCustomerNotes;
    private final String returnMenuReason;
    private final List<String> showForDeliveryMethods;
    private final List<String> showForLockState;
    private final List<String> showForOperationAttributes;
    private final List<String> showForOperationLevels;
    private final List<String> showForTrClientIds;
    private final List<String> showForTrInstructions;
    private final List<String> showForTrPickupInstruction;
    private final Boolean showInMenu;
    private final Boolean showOption;
    private final Boolean signatureRequired;
    private final String statusCode;
    private final Boolean validForGroupReturn;

    /* JADX INFO: compiled from: ReasonCodeOption.kt */
    @Metadata(d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b \n\u0002\u0010\u000b\n\u0003\b\u0097\u0001\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u009e\u0001\u001a\u00020\u00002\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u009f\u0001\u001a\u00020\u00002\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0005J\u0012\u0010 \u0001\u001a\u00020\u00002\t\u0010 \u0001\u001a\u0004\u0018\u00010\u0005J\u0012\u0010¡\u0001\u001a\u00020\u00002\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u0005J\u0012\u0010¢\u0001\u001a\u00020\u00002\t\u0010¢\u0001\u001a\u0004\u0018\u00010\u0005J\u0018\u0010£\u0001\u001a\u00020\u00002\u000f\u0010£\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0018\u0010¤\u0001\u001a\u00020\u00002\u000f\u0010¤\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0018\u0010¥\u0001\u001a\u00020\u00002\u000f\u0010¥\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0018\u0010¦\u0001\u001a\u00020\u00002\u000f\u0010¦\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0018\u0010§\u0001\u001a\u00020\u00002\u000f\u0010§\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0018\u0010¨\u0001\u001a\u00020\u00002\u000f\u0010¨\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0018\u0010©\u0001\u001a\u00020\u00002\u000f\u0010©\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0018\u0010ª\u0001\u001a\u00020\u00002\u000f\u0010ª\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0012\u0010«\u0001\u001a\u00020\u00002\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0005J\u0018\u0010¬\u0001\u001a\u00020\u00002\u000f\u0010¬\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0018\u0010\u00ad\u0001\u001a\u00020\u00002\t\u0010\u00ad\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010¯\u0001\u001a\u00020\u00002\t\u0010¯\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010°\u0001\u001a\u00020\u00002\t\u0010°\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010±\u0001\u001a\u00020\u00002\t\u0010±\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010²\u0001\u001a\u00020\u00002\t\u0010²\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010³\u0001\u001a\u00020\u00002\t\u0010³\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010´\u0001\u001a\u00020\u00002\t\u0010´\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010µ\u0001\u001a\u00020\u00002\t\u0010µ\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010¶\u0001\u001a\u00020\u00002\t\u0010¶\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010·\u0001\u001a\u00020\u00002\t\u0010·\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010¸\u0001\u001a\u00020\u00002\t\u0010¸\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0012\u0010¹\u0001\u001a\u00020\u00002\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u0005J\u0018\u0010º\u0001\u001a\u00020\u00002\u000f\u0010º\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0012\u0010»\u0001\u001a\u00020\u00002\t\u0010»\u0001\u001a\u0004\u0018\u00010\u0005J\u0018\u0010¼\u0001\u001a\u00020\u00002\t\u0010¼\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010½\u0001\u001a\u00020\u00002\t\u0010½\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010¾\u0001\u001a\u00020\u00002\t\u0010¾\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010¿\u0001\u001a\u00020\u00002\t\u0010¿\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010À\u0001\u001a\u00020\u00002\t\u0010À\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Á\u0001\u001a\u00020\u00002\t\u0010Á\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Â\u0001\u001a\u00020\u00002\t\u0010Â\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Ã\u0001\u001a\u00020\u00002\t\u0010Ã\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Ä\u0001\u001a\u00020\u00002\t\u0010Ä\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Å\u0001\u001a\u00020\u00002\t\u0010Å\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Æ\u0001\u001a\u00020\u00002\t\u0010Æ\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Ç\u0001\u001a\u00020\u00002\t\u0010Ç\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010È\u0001\u001a\u00020\u00002\t\u0010È\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010É\u0001\u001a\u00020\u00002\t\u0010É\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Ê\u0001\u001a\u00020\u00002\t\u0010Ê\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Ë\u0001\u001a\u00020\u00002\t\u0010Ë\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Ì\u0001\u001a\u00020\u00002\t\u0010Ì\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Í\u0001\u001a\u00020\u00002\t\u0010Í\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\u0018\u0010Î\u0001\u001a\u00020\u00002\t\u0010Î\u0001\u001a\u0004\u0018\u000108¢\u0006\u0003\u0010®\u0001J\b\u0010Ï\u0001\u001a\u00030Ð\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\"\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\"\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR\"\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\"\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\"\u00104\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0019\"\u0004\b6\u0010\u001bR\u001e\u00107\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010>\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R\u001e\u0010A\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bB\u0010:\"\u0004\bC\u0010<R\u001e\u0010D\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bE\u0010:\"\u0004\bF\u0010<R\u001e\u0010G\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bH\u0010:\"\u0004\bI\u0010<R\u001e\u0010J\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bK\u0010:\"\u0004\bL\u0010<R\u001e\u0010M\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bN\u0010:\"\u0004\bO\u0010<R\u001e\u0010P\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bQ\u0010:\"\u0004\bR\u0010<R\u001e\u0010S\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bT\u0010:\"\u0004\bU\u0010<R\u001e\u0010V\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bW\u0010:\"\u0004\bX\u0010<R\u001e\u0010Y\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bZ\u0010:\"\u0004\b[\u0010<R\u001c\u0010\\\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0007\"\u0004\b^\u0010\tR\"\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0019\"\u0004\ba\u0010\u001bR\u001c\u0010b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0007\"\u0004\bd\u0010\tR\u001e\u0010e\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bf\u0010:\"\u0004\bg\u0010<R\u001e\u0010h\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bi\u0010:\"\u0004\bj\u0010<R\u001e\u0010k\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bl\u0010:\"\u0004\bm\u0010<R\u001e\u0010n\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bo\u0010:\"\u0004\bp\u0010<R\u001e\u0010q\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\br\u0010:\"\u0004\bs\u0010<R\u001e\u0010t\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bu\u0010:\"\u0004\bv\u0010<R\u001e\u0010w\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\bx\u0010:\"\u0004\by\u0010<R\u001e\u0010z\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b{\u0010:\"\u0004\b|\u0010<R\u001e\u0010}\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b~\u0010:\"\u0004\b\u007f\u0010<R!\u0010\u0080\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u0081\u0001\u0010:\"\u0005\b\u0082\u0001\u0010<R!\u0010\u0083\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u0084\u0001\u0010:\"\u0005\b\u0085\u0001\u0010<R!\u0010\u0086\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u0087\u0001\u0010:\"\u0005\b\u0088\u0001\u0010<R!\u0010\u0089\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u008a\u0001\u0010:\"\u0005\b\u008b\u0001\u0010<R!\u0010\u008c\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u008d\u0001\u0010:\"\u0005\b\u008e\u0001\u0010<R!\u0010\u008f\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u0090\u0001\u0010:\"\u0005\b\u0091\u0001\u0010<R!\u0010\u0092\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u0093\u0001\u0010:\"\u0005\b\u0094\u0001\u0010<R!\u0010\u0095\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u0096\u0001\u0010:\"\u0005\b\u0097\u0001\u0010<R!\u0010\u0098\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u0099\u0001\u0010:\"\u0005\b\u009a\u0001\u0010<R!\u0010\u009b\u0001\u001a\u0004\u0018\u000108X\u0080\u000e¢\u0006\u0012\n\u0002\u0010=\u001a\u0005\b\u009c\u0001\u0010:\"\u0005\b\u009d\u0001\u0010<¨\u0006Ñ\u0001"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption$Builder;", "", "<init>", "()V", "internalreasonCode", "", "getInternalreasonCode$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalreasonCode$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalfulfillmentReasonCode", "getInternalfulfillmentReasonCode$RabbitInstructionServiceClient_Kotlin_release", "setInternalfulfillmentReasonCode$RabbitInstructionServiceClient_Kotlin_release", "internalstatusCode", "getInternalstatusCode$RabbitInstructionServiceClient_Kotlin_release", "setInternalstatusCode$RabbitInstructionServiceClient_Kotlin_release", "internalitemReasonCode", "getInternalitemReasonCode$RabbitInstructionServiceClient_Kotlin_release", "setInternalitemReasonCode$RabbitInstructionServiceClient_Kotlin_release", "internalitemStatusCode", "getInternalitemStatusCode$RabbitInstructionServiceClient_Kotlin_release", "setInternalitemStatusCode$RabbitInstructionServiceClient_Kotlin_release", "internalhideForTrInstructions", "", "getInternalhideForTrInstructions$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalhideForTrInstructions$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalshowForTrInstructions", "getInternalshowForTrInstructions$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowForTrInstructions$RabbitInstructionServiceClient_Kotlin_release", "internalshowForTrPickupInstruction", "getInternalshowForTrPickupInstruction$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowForTrPickupInstruction$RabbitInstructionServiceClient_Kotlin_release", "internalshowForOperationLevels", "getInternalshowForOperationLevels$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowForOperationLevels$RabbitInstructionServiceClient_Kotlin_release", "internalshowForLockState", "getInternalshowForLockState$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowForLockState$RabbitInstructionServiceClient_Kotlin_release", "internalhideForTrClientIds", "getInternalhideForTrClientIds$RabbitInstructionServiceClient_Kotlin_release", "setInternalhideForTrClientIds$RabbitInstructionServiceClient_Kotlin_release", "internalshowForTrClientIds", "getInternalshowForTrClientIds$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowForTrClientIds$RabbitInstructionServiceClient_Kotlin_release", "internalshowForOperationAttributes", "getInternalshowForOperationAttributes$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowForOperationAttributes$RabbitInstructionServiceClient_Kotlin_release", "internalpickupReasonCodeForExchange", "getInternalpickupReasonCodeForExchange$RabbitInstructionServiceClient_Kotlin_release", "setInternalpickupReasonCodeForExchange$RabbitInstructionServiceClient_Kotlin_release", "internalreasonCodeInstructions", "getInternalreasonCodeInstructions$RabbitInstructionServiceClient_Kotlin_release", "setInternalreasonCodeInstructions$RabbitInstructionServiceClient_Kotlin_release", "internalisRecipientNameRequired", "", "getInternalisRecipientNameRequired$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalisRecipientNameRequired$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalisLockerNumberMandatory", "getInternalisLockerNumberMandatory$RabbitInstructionServiceClient_Kotlin_release", "setInternalisLockerNumberMandatory$RabbitInstructionServiceClient_Kotlin_release", "internalisDoorNumberRequired", "getInternalisDoorNumberRequired$RabbitInstructionServiceClient_Kotlin_release", "setInternalisDoorNumberRequired$RabbitInstructionServiceClient_Kotlin_release", "internalisPhotoOnDelivery", "getInternalisPhotoOnDelivery$RabbitInstructionServiceClient_Kotlin_release", "setInternalisPhotoOnDelivery$RabbitInstructionServiceClient_Kotlin_release", "internalrequiresCustomerNotes", "getInternalrequiresCustomerNotes$RabbitInstructionServiceClient_Kotlin_release", "setInternalrequiresCustomerNotes$RabbitInstructionServiceClient_Kotlin_release", "internalcheckDimensions", "getInternalcheckDimensions$RabbitInstructionServiceClient_Kotlin_release", "setInternalcheckDimensions$RabbitInstructionServiceClient_Kotlin_release", "internalautopopulateCustomerName", "getInternalautopopulateCustomerName$RabbitInstructionServiceClient_Kotlin_release", "setInternalautopopulateCustomerName$RabbitInstructionServiceClient_Kotlin_release", "internallaunchDeliveryBoxActivity", "getInternallaunchDeliveryBoxActivity$RabbitInstructionServiceClient_Kotlin_release", "setInternallaunchDeliveryBoxActivity$RabbitInstructionServiceClient_Kotlin_release", "internalisAccessCodeMandatory", "getInternalisAccessCodeMandatory$RabbitInstructionServiceClient_Kotlin_release", "setInternalisAccessCodeMandatory$RabbitInstructionServiceClient_Kotlin_release", "internalisSignatureRequired", "getInternalisSignatureRequired$RabbitInstructionServiceClient_Kotlin_release", "setInternalisSignatureRequired$RabbitInstructionServiceClient_Kotlin_release", "internalshowOption", "getInternalshowOption$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowOption$RabbitInstructionServiceClient_Kotlin_release", "internalfallbackReasonCode", "getInternalfallbackReasonCode$RabbitInstructionServiceClient_Kotlin_release", "setInternalfallbackReasonCode$RabbitInstructionServiceClient_Kotlin_release", "internalshowForDeliveryMethods", "getInternalshowForDeliveryMethods$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowForDeliveryMethods$RabbitInstructionServiceClient_Kotlin_release", "internalreturnMenuReason", "getInternalreturnMenuReason$RabbitInstructionServiceClient_Kotlin_release", "setInternalreturnMenuReason$RabbitInstructionServiceClient_Kotlin_release", "internalrequireCustomerPresence", "getInternalrequireCustomerPresence$RabbitInstructionServiceClient_Kotlin_release", "setInternalrequireCustomerPresence$RabbitInstructionServiceClient_Kotlin_release", "internalcanOperateOnOrder", "getInternalcanOperateOnOrder$RabbitInstructionServiceClient_Kotlin_release", "setInternalcanOperateOnOrder$RabbitInstructionServiceClient_Kotlin_release", "internalcanOperateOnPackages", "getInternalcanOperateOnPackages$RabbitInstructionServiceClient_Kotlin_release", "setInternalcanOperateOnPackages$RabbitInstructionServiceClient_Kotlin_release", "internalshowInMenu", "getInternalshowInMenu$RabbitInstructionServiceClient_Kotlin_release", "setInternalshowInMenu$RabbitInstructionServiceClient_Kotlin_release", "internalavailableOutsideGeofence", "getInternalavailableOutsideGeofence$RabbitInstructionServiceClient_Kotlin_release", "setInternalavailableOutsideGeofence$RabbitInstructionServiceClient_Kotlin_release", "internalisValidForGroupReturn", "getInternalisValidForGroupReturn$RabbitInstructionServiceClient_Kotlin_release", "setInternalisValidForGroupReturn$RabbitInstructionServiceClient_Kotlin_release", "internalisItemVerificationOption", "getInternalisItemVerificationOption$RabbitInstructionServiceClient_Kotlin_release", "setInternalisItemVerificationOption$RabbitInstructionServiceClient_Kotlin_release", "internalisAttended", "getInternalisAttended$RabbitInstructionServiceClient_Kotlin_release", "setInternalisAttended$RabbitInstructionServiceClient_Kotlin_release", "internalisRadEligible", "getInternalisRadEligible$RabbitInstructionServiceClient_Kotlin_release", "setInternalisRadEligible$RabbitInstructionServiceClient_Kotlin_release", "internalrecipientNameRequired", "getInternalrecipientNameRequired$RabbitInstructionServiceClient_Kotlin_release", "setInternalrecipientNameRequired$RabbitInstructionServiceClient_Kotlin_release", "internallockerNumberMandatory", "getInternallockerNumberMandatory$RabbitInstructionServiceClient_Kotlin_release", "setInternallockerNumberMandatory$RabbitInstructionServiceClient_Kotlin_release", "internaldoorNumberRequired", "getInternaldoorNumberRequired$RabbitInstructionServiceClient_Kotlin_release", "setInternaldoorNumberRequired$RabbitInstructionServiceClient_Kotlin_release", "internalphotoOnDelivery", "getInternalphotoOnDelivery$RabbitInstructionServiceClient_Kotlin_release", "setInternalphotoOnDelivery$RabbitInstructionServiceClient_Kotlin_release", "internalaccessCodeMandatory", "getInternalaccessCodeMandatory$RabbitInstructionServiceClient_Kotlin_release", "setInternalaccessCodeMandatory$RabbitInstructionServiceClient_Kotlin_release", "internalsignatureRequired", "getInternalsignatureRequired$RabbitInstructionServiceClient_Kotlin_release", "setInternalsignatureRequired$RabbitInstructionServiceClient_Kotlin_release", "internalvalidForGroupReturn", "getInternalvalidForGroupReturn$RabbitInstructionServiceClient_Kotlin_release", "setInternalvalidForGroupReturn$RabbitInstructionServiceClient_Kotlin_release", "internalitemVerificationOption", "getInternalitemVerificationOption$RabbitInstructionServiceClient_Kotlin_release", "setInternalitemVerificationOption$RabbitInstructionServiceClient_Kotlin_release", "internalattended", "getInternalattended$RabbitInstructionServiceClient_Kotlin_release", "setInternalattended$RabbitInstructionServiceClient_Kotlin_release", "internalradEligible", "getInternalradEligible$RabbitInstructionServiceClient_Kotlin_release", "setInternalradEligible$RabbitInstructionServiceClient_Kotlin_release", "reasonCode", "fulfillmentReasonCode", "statusCode", "itemReasonCode", "itemStatusCode", "hideForTrInstructions", "showForTrInstructions", "showForTrPickupInstruction", "showForOperationLevels", "showForLockState", "hideForTrClientIds", "showForTrClientIds", "showForOperationAttributes", "pickupReasonCodeForExchange", "reasonCodeInstructions", "isRecipientNameRequired", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption$Builder;", "isLockerNumberMandatory", "isDoorNumberRequired", "isPhotoOnDelivery", "requiresCustomerNotes", "checkDimensions", "autopopulateCustomerName", "launchDeliveryBoxActivity", "isAccessCodeMandatory", "isSignatureRequired", "showOption", "fallbackReasonCode", "showForDeliveryMethods", "returnMenuReason", "requireCustomerPresence", "canOperateOnOrder", "canOperateOnPackages", "showInMenu", "availableOutsideGeofence", "isValidForGroupReturn", "isItemVerificationOption", "isAttended", "isRadEligible", "recipientNameRequired", "lockerNumberMandatory", "doorNumberRequired", "photoOnDelivery", "accessCodeMandatory", "signatureRequired", "validForGroupReturn", "itemVerificationOption", "attended", "radEligible", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Boolean internalaccessCodeMandatory;
        private Boolean internalattended;
        private Boolean internalautopopulateCustomerName;
        private Boolean internalavailableOutsideGeofence;
        private Boolean internalcanOperateOnOrder;
        private Boolean internalcanOperateOnPackages;
        private Boolean internalcheckDimensions;
        private Boolean internaldoorNumberRequired;
        private String internalfallbackReasonCode;
        private String internalfulfillmentReasonCode;
        private List<String> internalhideForTrClientIds;
        private List<String> internalhideForTrInstructions;
        private Boolean internalisAccessCodeMandatory;
        private Boolean internalisAttended;
        private Boolean internalisDoorNumberRequired;
        private Boolean internalisItemVerificationOption;
        private Boolean internalisLockerNumberMandatory;
        private Boolean internalisPhotoOnDelivery;
        private Boolean internalisRadEligible;
        private Boolean internalisRecipientNameRequired;
        private Boolean internalisSignatureRequired;
        private Boolean internalisValidForGroupReturn;
        private String internalitemReasonCode;
        private String internalitemStatusCode;
        private Boolean internalitemVerificationOption;
        private Boolean internallaunchDeliveryBoxActivity;
        private Boolean internallockerNumberMandatory;
        private Boolean internalphotoOnDelivery;
        private String internalpickupReasonCodeForExchange;
        private Boolean internalradEligible;
        private String internalreasonCode;
        private List<String> internalreasonCodeInstructions;
        private Boolean internalrecipientNameRequired;
        private Boolean internalrequireCustomerPresence;
        private Boolean internalrequiresCustomerNotes;
        private String internalreturnMenuReason;
        private List<String> internalshowForDeliveryMethods;
        private List<String> internalshowForLockState;
        private List<String> internalshowForOperationAttributes;
        private List<String> internalshowForOperationLevels;
        private List<String> internalshowForTrClientIds;
        private List<String> internalshowForTrInstructions;
        private List<String> internalshowForTrPickupInstruction;
        private Boolean internalshowInMenu;
        private Boolean internalshowOption;
        private Boolean internalsignatureRequired;
        private String internalstatusCode;
        private Boolean internalvalidForGroupReturn;

        public final Builder accessCodeMandatory(Boolean accessCodeMandatory) {
            this.internalaccessCodeMandatory = accessCodeMandatory;
            return this;
        }

        public final Builder attended(Boolean attended) {
            this.internalattended = attended;
            return this;
        }

        public final Builder autopopulateCustomerName(Boolean autopopulateCustomerName) {
            this.internalautopopulateCustomerName = autopopulateCustomerName;
            return this;
        }

        public final Builder availableOutsideGeofence(Boolean availableOutsideGeofence) {
            this.internalavailableOutsideGeofence = availableOutsideGeofence;
            return this;
        }

        public final ReasonCodeOption build() {
            return new ReasonCodeOption(this, null);
        }

        public final Builder canOperateOnOrder(Boolean canOperateOnOrder) {
            this.internalcanOperateOnOrder = canOperateOnOrder;
            return this;
        }

        public final Builder canOperateOnPackages(Boolean canOperateOnPackages) {
            this.internalcanOperateOnPackages = canOperateOnPackages;
            return this;
        }

        public final Builder checkDimensions(Boolean checkDimensions) {
            this.internalcheckDimensions = checkDimensions;
            return this;
        }

        public final Builder doorNumberRequired(Boolean doorNumberRequired) {
            this.internaldoorNumberRequired = doorNumberRequired;
            return this;
        }

        public final Builder fallbackReasonCode(String fallbackReasonCode) {
            this.internalfallbackReasonCode = fallbackReasonCode;
            return this;
        }

        public final Builder fulfillmentReasonCode(String fulfillmentReasonCode) {
            this.internalfulfillmentReasonCode = fulfillmentReasonCode;
            return this;
        }

        /* JADX INFO: renamed from: getInternalaccessCodeMandatory$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalaccessCodeMandatory() {
            return this.internalaccessCodeMandatory;
        }

        /* JADX INFO: renamed from: getInternalattended$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalattended() {
            return this.internalattended;
        }

        /* JADX INFO: renamed from: getInternalautopopulateCustomerName$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalautopopulateCustomerName() {
            return this.internalautopopulateCustomerName;
        }

        /* JADX INFO: renamed from: getInternalavailableOutsideGeofence$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalavailableOutsideGeofence() {
            return this.internalavailableOutsideGeofence;
        }

        /* JADX INFO: renamed from: getInternalcanOperateOnOrder$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalcanOperateOnOrder() {
            return this.internalcanOperateOnOrder;
        }

        /* JADX INFO: renamed from: getInternalcanOperateOnPackages$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalcanOperateOnPackages() {
            return this.internalcanOperateOnPackages;
        }

        /* JADX INFO: renamed from: getInternalcheckDimensions$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalcheckDimensions() {
            return this.internalcheckDimensions;
        }

        /* JADX INFO: renamed from: getInternaldoorNumberRequired$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternaldoorNumberRequired() {
            return this.internaldoorNumberRequired;
        }

        /* JADX INFO: renamed from: getInternalfallbackReasonCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfallbackReasonCode() {
            return this.internalfallbackReasonCode;
        }

        /* JADX INFO: renamed from: getInternalfulfillmentReasonCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfulfillmentReasonCode() {
            return this.internalfulfillmentReasonCode;
        }

        public final List<String> getInternalhideForTrClientIds$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalhideForTrClientIds;
        }

        public final List<String> getInternalhideForTrInstructions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalhideForTrInstructions;
        }

        /* JADX INFO: renamed from: getInternalisAccessCodeMandatory$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisAccessCodeMandatory() {
            return this.internalisAccessCodeMandatory;
        }

        /* JADX INFO: renamed from: getInternalisAttended$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisAttended() {
            return this.internalisAttended;
        }

        /* JADX INFO: renamed from: getInternalisDoorNumberRequired$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisDoorNumberRequired() {
            return this.internalisDoorNumberRequired;
        }

        /* JADX INFO: renamed from: getInternalisItemVerificationOption$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisItemVerificationOption() {
            return this.internalisItemVerificationOption;
        }

        /* JADX INFO: renamed from: getInternalisLockerNumberMandatory$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisLockerNumberMandatory() {
            return this.internalisLockerNumberMandatory;
        }

        /* JADX INFO: renamed from: getInternalisPhotoOnDelivery$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisPhotoOnDelivery() {
            return this.internalisPhotoOnDelivery;
        }

        /* JADX INFO: renamed from: getInternalisRadEligible$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisRadEligible() {
            return this.internalisRadEligible;
        }

        /* JADX INFO: renamed from: getInternalisRecipientNameRequired$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisRecipientNameRequired() {
            return this.internalisRecipientNameRequired;
        }

        /* JADX INFO: renamed from: getInternalisSignatureRequired$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisSignatureRequired() {
            return this.internalisSignatureRequired;
        }

        /* JADX INFO: renamed from: getInternalisValidForGroupReturn$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisValidForGroupReturn() {
            return this.internalisValidForGroupReturn;
        }

        /* JADX INFO: renamed from: getInternalitemReasonCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalitemReasonCode() {
            return this.internalitemReasonCode;
        }

        /* JADX INFO: renamed from: getInternalitemStatusCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalitemStatusCode() {
            return this.internalitemStatusCode;
        }

        /* JADX INFO: renamed from: getInternalitemVerificationOption$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalitemVerificationOption() {
            return this.internalitemVerificationOption;
        }

        /* JADX INFO: renamed from: getInternallaunchDeliveryBoxActivity$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternallaunchDeliveryBoxActivity() {
            return this.internallaunchDeliveryBoxActivity;
        }

        /* JADX INFO: renamed from: getInternallockerNumberMandatory$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternallockerNumberMandatory() {
            return this.internallockerNumberMandatory;
        }

        /* JADX INFO: renamed from: getInternalphotoOnDelivery$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalphotoOnDelivery() {
            return this.internalphotoOnDelivery;
        }

        /* JADX INFO: renamed from: getInternalpickupReasonCodeForExchange$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalpickupReasonCodeForExchange() {
            return this.internalpickupReasonCodeForExchange;
        }

        /* JADX INFO: renamed from: getInternalradEligible$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalradEligible() {
            return this.internalradEligible;
        }

        /* JADX INFO: renamed from: getInternalreasonCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalreasonCode() {
            return this.internalreasonCode;
        }

        public final List<String> getInternalreasonCodeInstructions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalreasonCodeInstructions;
        }

        /* JADX INFO: renamed from: getInternalrecipientNameRequired$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalrecipientNameRequired() {
            return this.internalrecipientNameRequired;
        }

        /* JADX INFO: renamed from: getInternalrequireCustomerPresence$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalrequireCustomerPresence() {
            return this.internalrequireCustomerPresence;
        }

        /* JADX INFO: renamed from: getInternalrequiresCustomerNotes$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalrequiresCustomerNotes() {
            return this.internalrequiresCustomerNotes;
        }

        /* JADX INFO: renamed from: getInternalreturnMenuReason$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalreturnMenuReason() {
            return this.internalreturnMenuReason;
        }

        public final List<String> getInternalshowForDeliveryMethods$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalshowForDeliveryMethods;
        }

        public final List<String> getInternalshowForLockState$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalshowForLockState;
        }

        public final List<String> getInternalshowForOperationAttributes$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalshowForOperationAttributes;
        }

        public final List<String> getInternalshowForOperationLevels$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalshowForOperationLevels;
        }

        public final List<String> getInternalshowForTrClientIds$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalshowForTrClientIds;
        }

        public final List<String> getInternalshowForTrInstructions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalshowForTrInstructions;
        }

        public final List<String> getInternalshowForTrPickupInstruction$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalshowForTrPickupInstruction;
        }

        /* JADX INFO: renamed from: getInternalshowInMenu$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalshowInMenu() {
            return this.internalshowInMenu;
        }

        /* JADX INFO: renamed from: getInternalshowOption$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalshowOption() {
            return this.internalshowOption;
        }

        /* JADX INFO: renamed from: getInternalsignatureRequired$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalsignatureRequired() {
            return this.internalsignatureRequired;
        }

        /* JADX INFO: renamed from: getInternalstatusCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstatusCode() {
            return this.internalstatusCode;
        }

        /* JADX INFO: renamed from: getInternalvalidForGroupReturn$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalvalidForGroupReturn() {
            return this.internalvalidForGroupReturn;
        }

        public final Builder hideForTrClientIds(List<String> hideForTrClientIds) {
            this.internalhideForTrClientIds = hideForTrClientIds;
            return this;
        }

        public final Builder hideForTrInstructions(List<String> hideForTrInstructions) {
            this.internalhideForTrInstructions = hideForTrInstructions;
            return this;
        }

        public final Builder isAccessCodeMandatory(Boolean isAccessCodeMandatory) {
            this.internalisAccessCodeMandatory = isAccessCodeMandatory;
            return this;
        }

        public final Builder isAttended(Boolean isAttended) {
            this.internalisAttended = isAttended;
            return this;
        }

        public final Builder isDoorNumberRequired(Boolean isDoorNumberRequired) {
            this.internalisDoorNumberRequired = isDoorNumberRequired;
            return this;
        }

        public final Builder isItemVerificationOption(Boolean isItemVerificationOption) {
            this.internalisItemVerificationOption = isItemVerificationOption;
            return this;
        }

        public final Builder isLockerNumberMandatory(Boolean isLockerNumberMandatory) {
            this.internalisLockerNumberMandatory = isLockerNumberMandatory;
            return this;
        }

        public final Builder isPhotoOnDelivery(Boolean isPhotoOnDelivery) {
            this.internalisPhotoOnDelivery = isPhotoOnDelivery;
            return this;
        }

        public final Builder isRadEligible(Boolean isRadEligible) {
            this.internalisRadEligible = isRadEligible;
            return this;
        }

        public final Builder isRecipientNameRequired(Boolean isRecipientNameRequired) {
            this.internalisRecipientNameRequired = isRecipientNameRequired;
            return this;
        }

        public final Builder isSignatureRequired(Boolean isSignatureRequired) {
            this.internalisSignatureRequired = isSignatureRequired;
            return this;
        }

        public final Builder isValidForGroupReturn(Boolean isValidForGroupReturn) {
            this.internalisValidForGroupReturn = isValidForGroupReturn;
            return this;
        }

        public final Builder itemReasonCode(String itemReasonCode) {
            this.internalitemReasonCode = itemReasonCode;
            return this;
        }

        public final Builder itemStatusCode(String itemStatusCode) {
            this.internalitemStatusCode = itemStatusCode;
            return this;
        }

        public final Builder itemVerificationOption(Boolean itemVerificationOption) {
            this.internalitemVerificationOption = itemVerificationOption;
            return this;
        }

        public final Builder launchDeliveryBoxActivity(Boolean launchDeliveryBoxActivity) {
            this.internallaunchDeliveryBoxActivity = launchDeliveryBoxActivity;
            return this;
        }

        public final Builder lockerNumberMandatory(Boolean lockerNumberMandatory) {
            this.internallockerNumberMandatory = lockerNumberMandatory;
            return this;
        }

        public final Builder photoOnDelivery(Boolean photoOnDelivery) {
            this.internalphotoOnDelivery = photoOnDelivery;
            return this;
        }

        public final Builder pickupReasonCodeForExchange(String pickupReasonCodeForExchange) {
            this.internalpickupReasonCodeForExchange = pickupReasonCodeForExchange;
            return this;
        }

        public final Builder radEligible(Boolean radEligible) {
            this.internalradEligible = radEligible;
            return this;
        }

        public final Builder reasonCode(String reasonCode) {
            this.internalreasonCode = reasonCode;
            return this;
        }

        public final Builder reasonCodeInstructions(List<String> reasonCodeInstructions) {
            this.internalreasonCodeInstructions = reasonCodeInstructions;
            return this;
        }

        public final Builder recipientNameRequired(Boolean recipientNameRequired) {
            this.internalrecipientNameRequired = recipientNameRequired;
            return this;
        }

        public final Builder requireCustomerPresence(Boolean requireCustomerPresence) {
            this.internalrequireCustomerPresence = requireCustomerPresence;
            return this;
        }

        public final Builder requiresCustomerNotes(Boolean requiresCustomerNotes) {
            this.internalrequiresCustomerNotes = requiresCustomerNotes;
            return this;
        }

        public final Builder returnMenuReason(String returnMenuReason) {
            this.internalreturnMenuReason = returnMenuReason;
            return this;
        }

        public final void setInternalaccessCodeMandatory$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalaccessCodeMandatory = bool;
        }

        public final void setInternalattended$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalattended = bool;
        }

        public final void setInternalautopopulateCustomerName$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalautopopulateCustomerName = bool;
        }

        public final void setInternalavailableOutsideGeofence$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalavailableOutsideGeofence = bool;
        }

        public final void setInternalcanOperateOnOrder$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalcanOperateOnOrder = bool;
        }

        public final void setInternalcanOperateOnPackages$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalcanOperateOnPackages = bool;
        }

        public final void setInternalcheckDimensions$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalcheckDimensions = bool;
        }

        public final void setInternaldoorNumberRequired$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internaldoorNumberRequired = bool;
        }

        public final void setInternalfallbackReasonCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfallbackReasonCode = str;
        }

        public final void setInternalfulfillmentReasonCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfulfillmentReasonCode = str;
        }

        public final void setInternalhideForTrClientIds$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalhideForTrClientIds = list;
        }

        public final void setInternalhideForTrInstructions$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalhideForTrInstructions = list;
        }

        public final void setInternalisAccessCodeMandatory$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisAccessCodeMandatory = bool;
        }

        public final void setInternalisAttended$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisAttended = bool;
        }

        public final void setInternalisDoorNumberRequired$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisDoorNumberRequired = bool;
        }

        public final void setInternalisItemVerificationOption$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisItemVerificationOption = bool;
        }

        public final void setInternalisLockerNumberMandatory$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisLockerNumberMandatory = bool;
        }

        public final void setInternalisPhotoOnDelivery$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisPhotoOnDelivery = bool;
        }

        public final void setInternalisRadEligible$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisRadEligible = bool;
        }

        public final void setInternalisRecipientNameRequired$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisRecipientNameRequired = bool;
        }

        public final void setInternalisSignatureRequired$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisSignatureRequired = bool;
        }

        public final void setInternalisValidForGroupReturn$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisValidForGroupReturn = bool;
        }

        public final void setInternalitemReasonCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalitemReasonCode = str;
        }

        public final void setInternalitemStatusCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalitemStatusCode = str;
        }

        public final void setInternalitemVerificationOption$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalitemVerificationOption = bool;
        }

        public final void setInternallaunchDeliveryBoxActivity$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internallaunchDeliveryBoxActivity = bool;
        }

        public final void setInternallockerNumberMandatory$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internallockerNumberMandatory = bool;
        }

        public final void setInternalphotoOnDelivery$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalphotoOnDelivery = bool;
        }

        public final void setInternalpickupReasonCodeForExchange$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalpickupReasonCodeForExchange = str;
        }

        public final void setInternalradEligible$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalradEligible = bool;
        }

        public final void setInternalreasonCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalreasonCode = str;
        }

        public final void setInternalreasonCodeInstructions$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalreasonCodeInstructions = list;
        }

        public final void setInternalrecipientNameRequired$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalrecipientNameRequired = bool;
        }

        public final void setInternalrequireCustomerPresence$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalrequireCustomerPresence = bool;
        }

        public final void setInternalrequiresCustomerNotes$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalrequiresCustomerNotes = bool;
        }

        public final void setInternalreturnMenuReason$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalreturnMenuReason = str;
        }

        public final void setInternalshowForDeliveryMethods$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalshowForDeliveryMethods = list;
        }

        public final void setInternalshowForLockState$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalshowForLockState = list;
        }

        public final void setInternalshowForOperationAttributes$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalshowForOperationAttributes = list;
        }

        public final void setInternalshowForOperationLevels$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalshowForOperationLevels = list;
        }

        public final void setInternalshowForTrClientIds$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalshowForTrClientIds = list;
        }

        public final void setInternalshowForTrInstructions$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalshowForTrInstructions = list;
        }

        public final void setInternalshowForTrPickupInstruction$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalshowForTrPickupInstruction = list;
        }

        public final void setInternalshowInMenu$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalshowInMenu = bool;
        }

        public final void setInternalshowOption$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalshowOption = bool;
        }

        public final void setInternalsignatureRequired$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalsignatureRequired = bool;
        }

        public final void setInternalstatusCode$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstatusCode = str;
        }

        public final void setInternalvalidForGroupReturn$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalvalidForGroupReturn = bool;
        }

        public final Builder showForDeliveryMethods(List<String> showForDeliveryMethods) {
            this.internalshowForDeliveryMethods = showForDeliveryMethods;
            return this;
        }

        public final Builder showForLockState(List<String> showForLockState) {
            this.internalshowForLockState = showForLockState;
            return this;
        }

        public final Builder showForOperationAttributes(List<String> showForOperationAttributes) {
            this.internalshowForOperationAttributes = showForOperationAttributes;
            return this;
        }

        public final Builder showForOperationLevels(List<String> showForOperationLevels) {
            this.internalshowForOperationLevels = showForOperationLevels;
            return this;
        }

        public final Builder showForTrClientIds(List<String> showForTrClientIds) {
            this.internalshowForTrClientIds = showForTrClientIds;
            return this;
        }

        public final Builder showForTrInstructions(List<String> showForTrInstructions) {
            this.internalshowForTrInstructions = showForTrInstructions;
            return this;
        }

        public final Builder showForTrPickupInstruction(List<String> showForTrPickupInstruction) {
            this.internalshowForTrPickupInstruction = showForTrPickupInstruction;
            return this;
        }

        public final Builder showInMenu(Boolean showInMenu) {
            this.internalshowInMenu = showInMenu;
            return this;
        }

        public final Builder showOption(Boolean showOption) {
            this.internalshowOption = showOption;
            return this;
        }

        public final Builder signatureRequired(Boolean signatureRequired) {
            this.internalsignatureRequired = signatureRequired;
            return this;
        }

        public final Builder statusCode(String statusCode) {
            this.internalstatusCode = statusCode;
            return this;
        }

        public final Builder validForGroupReturn(Boolean validForGroupReturn) {
            this.internalvalidForGroupReturn = validForGroupReturn;
            return this;
        }
    }

    private ReasonCodeOption(Builder builder) {
        this.reasonCode = builder.getInternalreasonCode();
        this.fulfillmentReasonCode = builder.getInternalfulfillmentReasonCode();
        this.statusCode = builder.getInternalstatusCode();
        this.itemReasonCode = builder.getInternalitemReasonCode();
        this.itemStatusCode = builder.getInternalitemStatusCode();
        this.hideForTrInstructions = builder.getInternalhideForTrInstructions$RabbitInstructionServiceClient_Kotlin_release();
        this.showForTrInstructions = builder.getInternalshowForTrInstructions$RabbitInstructionServiceClient_Kotlin_release();
        this.showForTrPickupInstruction = builder.getInternalshowForTrPickupInstruction$RabbitInstructionServiceClient_Kotlin_release();
        this.showForOperationLevels = builder.getInternalshowForOperationLevels$RabbitInstructionServiceClient_Kotlin_release();
        this.showForLockState = builder.getInternalshowForLockState$RabbitInstructionServiceClient_Kotlin_release();
        this.hideForTrClientIds = builder.getInternalhideForTrClientIds$RabbitInstructionServiceClient_Kotlin_release();
        this.showForTrClientIds = builder.getInternalshowForTrClientIds$RabbitInstructionServiceClient_Kotlin_release();
        this.showForOperationAttributes = builder.getInternalshowForOperationAttributes$RabbitInstructionServiceClient_Kotlin_release();
        this.pickupReasonCodeForExchange = builder.getInternalpickupReasonCodeForExchange();
        this.reasonCodeInstructions = builder.getInternalreasonCodeInstructions$RabbitInstructionServiceClient_Kotlin_release();
        this.isRecipientNameRequired = builder.getInternalisRecipientNameRequired();
        this.isLockerNumberMandatory = builder.getInternalisLockerNumberMandatory();
        this.isDoorNumberRequired = builder.getInternalisDoorNumberRequired();
        this.isPhotoOnDelivery = builder.getInternalisPhotoOnDelivery();
        this.requiresCustomerNotes = builder.getInternalrequiresCustomerNotes();
        this.checkDimensions = builder.getInternalcheckDimensions();
        this.autopopulateCustomerName = builder.getInternalautopopulateCustomerName();
        this.launchDeliveryBoxActivity = builder.getInternallaunchDeliveryBoxActivity();
        this.isAccessCodeMandatory = builder.getInternalisAccessCodeMandatory();
        this.isSignatureRequired = builder.getInternalisSignatureRequired();
        this.showOption = builder.getInternalshowOption();
        this.fallbackReasonCode = builder.getInternalfallbackReasonCode();
        this.showForDeliveryMethods = builder.getInternalshowForDeliveryMethods$RabbitInstructionServiceClient_Kotlin_release();
        this.returnMenuReason = builder.getInternalreturnMenuReason();
        this.requireCustomerPresence = builder.getInternalrequireCustomerPresence();
        this.canOperateOnOrder = builder.getInternalcanOperateOnOrder();
        this.canOperateOnPackages = builder.getInternalcanOperateOnPackages();
        this.showInMenu = builder.getInternalshowInMenu();
        this.availableOutsideGeofence = builder.getInternalavailableOutsideGeofence();
        this.isValidForGroupReturn = builder.getInternalisValidForGroupReturn();
        this.isItemVerificationOption = builder.getInternalisItemVerificationOption();
        this.isAttended = builder.getInternalisAttended();
        this.isRadEligible = builder.getInternalisRadEligible();
        this.recipientNameRequired = builder.getInternalrecipientNameRequired();
        this.lockerNumberMandatory = builder.getInternallockerNumberMandatory();
        this.doorNumberRequired = builder.getInternaldoorNumberRequired();
        this.photoOnDelivery = builder.getInternalphotoOnDelivery();
        this.accessCodeMandatory = builder.getInternalaccessCodeMandatory();
        this.signatureRequired = builder.getInternalsignatureRequired();
        this.validForGroupReturn = builder.getInternalvalidForGroupReturn();
        this.itemVerificationOption = builder.getInternalitemVerificationOption();
        this.attended = builder.getInternalattended();
        this.radEligible = builder.getInternalradEligible();
    }

    public /* synthetic */ ReasonCodeOption(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ReasonCodeOption.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ReasonCodeOption");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ReasonCodeOption) other).hashCode()));
    }

    public final Boolean getAccessCodeMandatory() {
        return this.accessCodeMandatory;
    }

    public final Boolean getAttended() {
        return this.attended;
    }

    public final Boolean getAutopopulateCustomerName() {
        return this.autopopulateCustomerName;
    }

    public final Boolean getAvailableOutsideGeofence() {
        return this.availableOutsideGeofence;
    }

    public final Boolean getCanOperateOnOrder() {
        return this.canOperateOnOrder;
    }

    public final Boolean getCanOperateOnPackages() {
        return this.canOperateOnPackages;
    }

    public final Boolean getCheckDimensions() {
        return this.checkDimensions;
    }

    public final Boolean getDoorNumberRequired() {
        return this.doorNumberRequired;
    }

    public final String getFallbackReasonCode() {
        return this.fallbackReasonCode;
    }

    public final String getFulfillmentReasonCode() {
        return this.fulfillmentReasonCode;
    }

    public final List<String> getHideForTrClientIds() {
        return this.hideForTrClientIds;
    }

    public final List<String> getHideForTrInstructions() {
        return this.hideForTrInstructions;
    }

    public final String getItemReasonCode() {
        return this.itemReasonCode;
    }

    public final String getItemStatusCode() {
        return this.itemStatusCode;
    }

    public final Boolean getItemVerificationOption() {
        return this.itemVerificationOption;
    }

    public final Boolean getLaunchDeliveryBoxActivity() {
        return this.launchDeliveryBoxActivity;
    }

    public final Boolean getLockerNumberMandatory() {
        return this.lockerNumberMandatory;
    }

    public final Boolean getPhotoOnDelivery() {
        return this.photoOnDelivery;
    }

    public final String getPickupReasonCodeForExchange() {
        return this.pickupReasonCodeForExchange;
    }

    public final Boolean getRadEligible() {
        return this.radEligible;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final List<String> getReasonCodeInstructions() {
        return this.reasonCodeInstructions;
    }

    public final Boolean getRecipientNameRequired() {
        return this.recipientNameRequired;
    }

    public final Boolean getRequireCustomerPresence() {
        return this.requireCustomerPresence;
    }

    public final Boolean getRequiresCustomerNotes() {
        return this.requiresCustomerNotes;
    }

    public final String getReturnMenuReason() {
        return this.returnMenuReason;
    }

    public final List<String> getShowForDeliveryMethods() {
        return this.showForDeliveryMethods;
    }

    public final List<String> getShowForLockState() {
        return this.showForLockState;
    }

    public final List<String> getShowForOperationAttributes() {
        return this.showForOperationAttributes;
    }

    public final List<String> getShowForOperationLevels() {
        return this.showForOperationLevels;
    }

    public final List<String> getShowForTrClientIds() {
        return this.showForTrClientIds;
    }

    public final List<String> getShowForTrInstructions() {
        return this.showForTrInstructions;
    }

    public final List<String> getShowForTrPickupInstruction() {
        return this.showForTrPickupInstruction;
    }

    public final Boolean getShowInMenu() {
        return this.showInMenu;
    }

    public final Boolean getShowOption() {
        return this.showOption;
    }

    public final Boolean getSignatureRequired() {
        return this.signatureRequired;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final Boolean getValidForGroupReturn() {
        return this.validForGroupReturn;
    }

    public int hashCode() {
        String str = this.reasonCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.fulfillmentReasonCode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.statusCode;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.itemReasonCode;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.itemStatusCode;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<String> list = this.hideForTrInstructions;
        int iHashCode6 = (iHashCode5 + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.showForTrInstructions;
        int iHashCode7 = (iHashCode6 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<String> list3 = this.showForTrPickupInstruction;
        int iHashCode8 = (iHashCode7 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<String> list4 = this.showForOperationLevels;
        int iHashCode9 = (iHashCode8 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<String> list5 = this.showForLockState;
        int iHashCode10 = (iHashCode9 + (list5 != null ? list5.hashCode() : 0)) * 31;
        List<String> list6 = this.hideForTrClientIds;
        int iHashCode11 = (iHashCode10 + (list6 != null ? list6.hashCode() : 0)) * 31;
        List<String> list7 = this.showForTrClientIds;
        int iHashCode12 = (iHashCode11 + (list7 != null ? list7.hashCode() : 0)) * 31;
        List<String> list8 = this.showForOperationAttributes;
        int iHashCode13 = (iHashCode12 + (list8 != null ? list8.hashCode() : 0)) * 31;
        String str6 = this.pickupReasonCodeForExchange;
        int iHashCode14 = (iHashCode13 + (str6 != null ? str6.hashCode() : 0)) * 31;
        List<String> list9 = this.reasonCodeInstructions;
        int iHashCode15 = (iHashCode14 + (list9 != null ? list9.hashCode() : 0)) * 31;
        Boolean bool = this.isRecipientNameRequired;
        int iHashCode16 = (iHashCode15 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        Boolean bool2 = this.isLockerNumberMandatory;
        int iHashCode17 = (iHashCode16 + (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0)) * 31;
        Boolean bool3 = this.isDoorNumberRequired;
        int iHashCode18 = (iHashCode17 + (bool3 != null ? Boolean.hashCode(bool3.booleanValue()) : 0)) * 31;
        Boolean bool4 = this.isPhotoOnDelivery;
        int iHashCode19 = (iHashCode18 + (bool4 != null ? Boolean.hashCode(bool4.booleanValue()) : 0)) * 31;
        Boolean bool5 = this.requiresCustomerNotes;
        int iHashCode20 = (iHashCode19 + (bool5 != null ? Boolean.hashCode(bool5.booleanValue()) : 0)) * 31;
        Boolean bool6 = this.checkDimensions;
        int iHashCode21 = (iHashCode20 + (bool6 != null ? Boolean.hashCode(bool6.booleanValue()) : 0)) * 31;
        Boolean bool7 = this.autopopulateCustomerName;
        int iHashCode22 = (iHashCode21 + (bool7 != null ? Boolean.hashCode(bool7.booleanValue()) : 0)) * 31;
        Boolean bool8 = this.launchDeliveryBoxActivity;
        int iHashCode23 = (iHashCode22 + (bool8 != null ? Boolean.hashCode(bool8.booleanValue()) : 0)) * 31;
        Boolean bool9 = this.isAccessCodeMandatory;
        int iHashCode24 = (iHashCode23 + (bool9 != null ? Boolean.hashCode(bool9.booleanValue()) : 0)) * 31;
        Boolean bool10 = this.isSignatureRequired;
        int iHashCode25 = (iHashCode24 + (bool10 != null ? Boolean.hashCode(bool10.booleanValue()) : 0)) * 31;
        Boolean bool11 = this.showOption;
        int iHashCode26 = (iHashCode25 + (bool11 != null ? Boolean.hashCode(bool11.booleanValue()) : 0)) * 31;
        String str7 = this.fallbackReasonCode;
        int iHashCode27 = (iHashCode26 + (str7 != null ? str7.hashCode() : 0)) * 31;
        List<String> list10 = this.showForDeliveryMethods;
        int iHashCode28 = (iHashCode27 + (list10 != null ? list10.hashCode() : 0)) * 31;
        String str8 = this.returnMenuReason;
        int iHashCode29 = (iHashCode28 + (str8 != null ? str8.hashCode() : 0)) * 31;
        Boolean bool12 = this.requireCustomerPresence;
        int iHashCode30 = (iHashCode29 + (bool12 != null ? Boolean.hashCode(bool12.booleanValue()) : 0)) * 31;
        Boolean bool13 = this.canOperateOnOrder;
        int iHashCode31 = (iHashCode30 + (bool13 != null ? Boolean.hashCode(bool13.booleanValue()) : 0)) * 31;
        Boolean bool14 = this.canOperateOnPackages;
        int iHashCode32 = (iHashCode31 + (bool14 != null ? Boolean.hashCode(bool14.booleanValue()) : 0)) * 31;
        Boolean bool15 = this.showInMenu;
        int iHashCode33 = (iHashCode32 + (bool15 != null ? Boolean.hashCode(bool15.booleanValue()) : 0)) * 31;
        Boolean bool16 = this.availableOutsideGeofence;
        int iHashCode34 = (iHashCode33 + (bool16 != null ? Boolean.hashCode(bool16.booleanValue()) : 0)) * 31;
        Boolean bool17 = this.isValidForGroupReturn;
        int iHashCode35 = (iHashCode34 + (bool17 != null ? Boolean.hashCode(bool17.booleanValue()) : 0)) * 31;
        Boolean bool18 = this.isItemVerificationOption;
        int iHashCode36 = (iHashCode35 + (bool18 != null ? Boolean.hashCode(bool18.booleanValue()) : 0)) * 31;
        Boolean bool19 = this.isAttended;
        int iHashCode37 = (iHashCode36 + (bool19 != null ? Boolean.hashCode(bool19.booleanValue()) : 0)) * 31;
        Boolean bool20 = this.isRadEligible;
        int iHashCode38 = (iHashCode37 + (bool20 != null ? Boolean.hashCode(bool20.booleanValue()) : 0)) * 31;
        Boolean bool21 = this.recipientNameRequired;
        int iHashCode39 = (iHashCode38 + (bool21 != null ? Boolean.hashCode(bool21.booleanValue()) : 0)) * 31;
        Boolean bool22 = this.lockerNumberMandatory;
        int iHashCode40 = (iHashCode39 + (bool22 != null ? Boolean.hashCode(bool22.booleanValue()) : 0)) * 31;
        Boolean bool23 = this.doorNumberRequired;
        int iHashCode41 = (iHashCode40 + (bool23 != null ? Boolean.hashCode(bool23.booleanValue()) : 0)) * 31;
        Boolean bool24 = this.photoOnDelivery;
        int iHashCode42 = (iHashCode41 + (bool24 != null ? Boolean.hashCode(bool24.booleanValue()) : 0)) * 31;
        Boolean bool25 = this.accessCodeMandatory;
        int iHashCode43 = (iHashCode42 + (bool25 != null ? Boolean.hashCode(bool25.booleanValue()) : 0)) * 31;
        Boolean bool26 = this.signatureRequired;
        int iHashCode44 = (iHashCode43 + (bool26 != null ? Boolean.hashCode(bool26.booleanValue()) : 0)) * 31;
        Boolean bool27 = this.validForGroupReturn;
        int iHashCode45 = (iHashCode44 + (bool27 != null ? Boolean.hashCode(bool27.booleanValue()) : 0)) * 31;
        Boolean bool28 = this.itemVerificationOption;
        int iHashCode46 = (iHashCode45 + (bool28 != null ? Boolean.hashCode(bool28.booleanValue()) : 0)) * 31;
        Boolean bool29 = this.attended;
        int iHashCode47 = (iHashCode46 + (bool29 != null ? Boolean.hashCode(bool29.booleanValue()) : 0)) * 31;
        Boolean bool30 = this.radEligible;
        return iHashCode47 + (bool30 != null ? Boolean.hashCode(bool30.booleanValue()) : 0);
    }

    /* JADX INFO: renamed from: isAccessCodeMandatory, reason: from getter */
    public final Boolean getIsAccessCodeMandatory() {
        return this.isAccessCodeMandatory;
    }

    /* JADX INFO: renamed from: isAttended, reason: from getter */
    public final Boolean getIsAttended() {
        return this.isAttended;
    }

    /* JADX INFO: renamed from: isDoorNumberRequired, reason: from getter */
    public final Boolean getIsDoorNumberRequired() {
        return this.isDoorNumberRequired;
    }

    /* JADX INFO: renamed from: isItemVerificationOption, reason: from getter */
    public final Boolean getIsItemVerificationOption() {
        return this.isItemVerificationOption;
    }

    /* JADX INFO: renamed from: isLockerNumberMandatory, reason: from getter */
    public final Boolean getIsLockerNumberMandatory() {
        return this.isLockerNumberMandatory;
    }

    /* JADX INFO: renamed from: isPhotoOnDelivery, reason: from getter */
    public final Boolean getIsPhotoOnDelivery() {
        return this.isPhotoOnDelivery;
    }

    /* JADX INFO: renamed from: isRadEligible, reason: from getter */
    public final Boolean getIsRadEligible() {
        return this.isRadEligible;
    }

    /* JADX INFO: renamed from: isRecipientNameRequired, reason: from getter */
    public final Boolean getIsRecipientNameRequired() {
        return this.isRecipientNameRequired;
    }

    /* JADX INFO: renamed from: isSignatureRequired, reason: from getter */
    public final Boolean getIsSignatureRequired() {
        return this.isSignatureRequired;
    }

    /* JADX INFO: renamed from: isValidForGroupReturn, reason: from getter */
    public final Boolean getIsValidForGroupReturn() {
        return this.isValidForGroupReturn;
    }
}
