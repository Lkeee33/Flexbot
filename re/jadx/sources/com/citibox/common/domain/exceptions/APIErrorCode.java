package com.citibox.common.domain.exceptions;

import com.amazon.minerva.client.thirdparty.transport.UploadResult;
import com.amazon.rabbit.android.presentation.scan.spoo.SpooVerifyInteractor;
import com.amazon.rabbit.android.raus.UpdaterImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: APIErrorCode.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bM\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bO¨\u0006P"}, d2 = {"Lcom/citibox/common/domain/exceptions/APIErrorCode;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", SpooVerifyInteractor.REASON_INVALID_DATA, UploadResult.UNEXPECTED_ERROR, "PERMISSION_DENIED", UpdaterImpl.NOT_FOUND, "NOT_AVAILABLE_FOR_USER", "USER_BLOCKED", "USER_NOT_FOUND", "COURIER_BLOCKED", "CARRIER_BLOCKED", "INVALID_CREDENTIALS", "INVALID_REFRESH_TOKEN", "NOT_AUTHENTICATED", "UNAUTHORIZED", "INVALID_USER_TYPE", "UNAUTHORIZED_USER", "USER_ALREADY_REGISTERED", "USER_ALREADY_REGISTERED_WITH_DIFFERENT_USER_TYPE", "EMAIL_ALREADY_IN_USE", "PHONE_CODE_NOT_FOUND", "INVALID_PIN", "TASK_NOT_EXISTS", "TASK_NOT_FOUND", "LOCKER_NOT_FOUND", "LOCK_NOT_FOUND", "INVALID_LOCK_STATUS", "INVALID_LOCK_MODEL", "LOCK_ALREADY_INSTALLED", "LOCK_ALREADY_CONFIGURED", "LOCK_IS_NOT_AUTOLOCK", "LOCK_ID_UNREGISTERED", "UNSUPPORTED_LOCK", "DEVICE_NOT_FOUND", "INVALID_DEVICE_MODEL", "INVALID_DEVICE_STATUS", "INVALID_STATE", "DEVICE_ALREADY_CONFIGURED", "CHIP_UUID_ALREADY_PAIRED", "CODES_NOT_FOUND", "REOPEN_MAX_TRIES_EXCEEDED", "RETRY_MAX_TRIES_EXCEEDED", "INCORRECT_CONTROL_INFO", "INCIDENT_SERVICE_ERROR", "LOCATION_OCCUPATION_RESERVED", "PHONE_ALREADY_REGISTERED", "PHONE_UNREGISTERED", "INVALID_COMPANY", "INVALID_PHONE", "USER_AUTOCREATION_FORBIDDEN", "INVALID_CODE", "INVALID_LABEL_CODE", "CODES_REQUEST_EXCEEDED", "BOX_NOT_AVAILABLE", "TRANSACTION_NOT_AVAILABLE", "DUPLICATED_TRACKINGS", "LOCATION_NOT_AVAILABLE", "WRONG_LOCATION_ID", "WRONG_LABEL_CODE", "BAD_LOCATION_PARAMS", "PARCEL_NOT_FOUND", "PARCEL_NOT_AVAILABLE", "INVALID_PARAMS", "LOCATION_NOT_FOUND", "INVALID_LOCKER_FOR_TRANSACTION_LOCATION", "CARRIER_DELIVERY_ONLY_INTEGRATION", "DEVICE_NOT_AVAILABLE", "INVALID_SYNC_DATA", "OPEN_DOOR_MAX_TRIES_EXCEEDED", "OPEN_DOOR_MAX_DAILY_TRIES_EXCEEDED", "INVALID_MODULE_SERIAL_NUMBER", "RETURN_DOES_NOT_EXIT", "RETURN_IS_ALREADY_CLAIMED_BY_OTHER_USER", "RETURN_HAS_ALREADY_EXPIRED", "UNKNOWN", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum APIErrorCode {
    INVALID_DATA("invalid_data"),
    UNEXPECTED_ERROR("unexpected_error"),
    PERMISSION_DENIED("permission_denied"),
    NOT_FOUND("not_found"),
    NOT_AVAILABLE_FOR_USER("not_available_for_user"),
    USER_BLOCKED("user_blocked"),
    USER_NOT_FOUND("user_not_found"),
    COURIER_BLOCKED("courier_blocked"),
    CARRIER_BLOCKED("carrier_blocked"),
    INVALID_CREDENTIALS("invalid_credentials"),
    INVALID_REFRESH_TOKEN("invalid_refresh_token"),
    NOT_AUTHENTICATED("not_authenticated"),
    UNAUTHORIZED("unauthorized"),
    INVALID_USER_TYPE("invalid_user_type"),
    UNAUTHORIZED_USER("unauthorized_user"),
    USER_ALREADY_REGISTERED("user_already_registered"),
    USER_ALREADY_REGISTERED_WITH_DIFFERENT_USER_TYPE("user_already_registered_with_different_user_type"),
    EMAIL_ALREADY_IN_USE("email_already_in_use"),
    PHONE_CODE_NOT_FOUND("phone_code_not_found"),
    INVALID_PIN("invalid_pin"),
    TASK_NOT_EXISTS("task_not_exists"),
    TASK_NOT_FOUND("task_not_found"),
    LOCKER_NOT_FOUND("locker_not_found"),
    LOCK_NOT_FOUND("lock_not_found"),
    INVALID_LOCK_STATUS("invalid_lock_status"),
    INVALID_LOCK_MODEL("invalid_lock_model"),
    LOCK_ALREADY_INSTALLED("lock_already_installed"),
    LOCK_ALREADY_CONFIGURED("lock_already_configured"),
    LOCK_IS_NOT_AUTOLOCK("lock_is_not_autolock"),
    LOCK_ID_UNREGISTERED("lock_id_unregistered"),
    UNSUPPORTED_LOCK("unsupported_lock"),
    DEVICE_NOT_FOUND("device_not_found"),
    INVALID_DEVICE_MODEL("invalid_device_model"),
    INVALID_DEVICE_STATUS("invalid_device_status"),
    INVALID_STATE("invalid_state"),
    DEVICE_ALREADY_CONFIGURED("device_already_configured"),
    CHIP_UUID_ALREADY_PAIRED("chip_uuid_already_paired"),
    CODES_NOT_FOUND("codes_not_found"),
    REOPEN_MAX_TRIES_EXCEEDED("reopen_max_tries_exceeded"),
    RETRY_MAX_TRIES_EXCEEDED("retry_max_tries_exceeded"),
    INCORRECT_CONTROL_INFO("incorrect_control_info"),
    INCIDENT_SERVICE_ERROR("incident_service_error"),
    LOCATION_OCCUPATION_RESERVED("location_occupation_reserved"),
    PHONE_ALREADY_REGISTERED("phone_already_registered"),
    PHONE_UNREGISTERED("phone_unregistered"),
    INVALID_COMPANY("invalid_company"),
    INVALID_PHONE("invalid_phone"),
    USER_AUTOCREATION_FORBIDDEN("user_autocreation_forbidden"),
    INVALID_CODE("invalid_code"),
    INVALID_LABEL_CODE("invalid_label_code"),
    CODES_REQUEST_EXCEEDED("codes_request_exceeded"),
    BOX_NOT_AVAILABLE("box_not_available"),
    TRANSACTION_NOT_AVAILABLE("transaction_not_available"),
    DUPLICATED_TRACKINGS("duplicated_trackings"),
    LOCATION_NOT_AVAILABLE("location_not_available"),
    WRONG_LOCATION_ID("wrong_location_id"),
    WRONG_LABEL_CODE("wrong_label_code"),
    BAD_LOCATION_PARAMS("bad_location_params"),
    PARCEL_NOT_FOUND("parcel_not_found"),
    PARCEL_NOT_AVAILABLE("parcel_not_available"),
    INVALID_PARAMS("invalid_params"),
    LOCATION_NOT_FOUND("location_not_found"),
    INVALID_LOCKER_FOR_TRANSACTION_LOCATION("invalid_locker_for_transaction_location"),
    CARRIER_DELIVERY_ONLY_INTEGRATION("carrier_delivery_only_integration"),
    DEVICE_NOT_AVAILABLE("device_not_available"),
    INVALID_SYNC_DATA("invalid_sync_data"),
    OPEN_DOOR_MAX_TRIES_EXCEEDED("open_door_max_tries_exceeded"),
    OPEN_DOOR_MAX_DAILY_TRIES_EXCEEDED("open_door_max_daily_tries_exceeded"),
    INVALID_MODULE_SERIAL_NUMBER("invalid_module_serial_number"),
    RETURN_DOES_NOT_EXIT("return_does_not_exit"),
    RETURN_IS_ALREADY_CLAIMED_BY_OTHER_USER("return_is_already_claimed_by_other_user"),
    RETURN_HAS_ALREADY_EXPIRED("return_has_already_expired"),
    UNKNOWN("unknown");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    APIErrorCode(String str) {
        this.value = str;
    }

    public static EnumEntries<APIErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
