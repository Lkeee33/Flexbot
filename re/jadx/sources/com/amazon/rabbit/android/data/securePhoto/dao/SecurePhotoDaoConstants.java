package com.amazon.rabbit.android.data.securePhoto.dao;

/* JADX INFO: loaded from: classes3.dex */
public class SecurePhotoDaoConstants {
    protected static final String CREATE_TABLE_SECURE_PHOTO = "CREATE TABLE IF NOT EXISTS t_secure_photo(t_secure_photo TEXT PRIMARY KEY, secure_photo_image_id TEXT NOT NULL, secure_photo_tracking_id TEXT NOT NULL, secure_photo_transporter_id TEXT NOT NULL, secure_photo_type TEXT NOT NULL, secure_photo_timestamp TEXT NOT NULL, secure_photo_image_base_64 TEXT NOT NULL, secure_photo_image_latitude TEXT NOT NULL, secure_photo_image_longitude TEXT NOT NULL, secure_photo_image_altitude TEXT NOT NULL, secure_photo_image_location_provider TEXT NOT NULL, secure_photo_image_accuracy TEXT NOT NULL, secure_photo_image_location_time TEXT NOT NULL, secure_photo_image_location_trids TEXT NOT NULL, secure_photo_image_date_of_birth TEXT NOT NULL, secure_photo_recipient_name TEXT NOT NULL, secure_photo_id_number TEXT NOT NULL, secure_photo_id_type TEXT NOT NULL, secure_photo_reason_code TEXT NOT NULL, secure_photo_program_type TEXT NOT NULL, secure_photo_address_id TEXT NOT NULL, secure_photo_place_id TEXT NOT NULL, secure_age_verification_type TEXT, secure_instacheck_enabled TEXT NOT NULL, secure_instacheck_address_id TEXT, secure_instacheck_confidence_score TEXT, secure_instacheck_inference_time TEXT, secure_instacheck_threshold TEXT, secure_instacheck_model_decision TEXT, secure_instacheck_retake_photo_count TEXT, secure_instacheck_model_version TEXT, secure_instacheck_driver_feedback TEXT, secure_photo_country_code TEXT, secure_photo_program_sub_type TEXT, secure_photo_is_roar_image TEXT,  UNIQUE( secure_photo_image_id ) ON CONFLICT REPLACE) ";
    protected static final String DROP_TABLE_SECURE_PHOTO = "DROP TABLE IF EXISTS t_secure_photo";
    protected static final String SECURE_AGE_VERIFICATION_TYPE = "secure_age_verification_type";
    protected static final String SECURE_INSTACHECK_ADDRESS_ID = "secure_instacheck_address_id";
    protected static final String SECURE_INSTACHECK_CONFIDENCE_SCORE = "secure_instacheck_confidence_score";
    protected static final String SECURE_INSTACHECK_DRIVER_FEEDBACK = "secure_instacheck_driver_feedback";
    protected static final String SECURE_INSTACHECK_ENABLED = "secure_instacheck_enabled";
    protected static final String SECURE_INSTACHECK_INFERENCE_TIME = "secure_instacheck_inference_time";
    protected static final String SECURE_INSTACHECK_MODEL_DECISION = "secure_instacheck_model_decision";
    protected static final String SECURE_INSTACHECK_MODEL_VERSION = "secure_instacheck_model_version";
    protected static final String SECURE_INSTACHECK_RETAKE_PHOTO_COUNT = "secure_instacheck_retake_photo_count";
    protected static final String SECURE_INSTACHECK_THRESHOLD = "secure_instacheck_threshold";
    protected static final String SECURE_PHOTO_ACCURACY = "secure_photo_image_accuracy";
    protected static final String SECURE_PHOTO_ADDRESS_ID = "secure_photo_address_id";
    protected static final String SECURE_PHOTO_ALTITUDE = "secure_photo_image_altitude";
    protected static final String SECURE_PHOTO_COUNTRY_CODE = "secure_photo_country_code";
    protected static final String SECURE_PHOTO_DATE_OF_BIRTH = "secure_photo_image_date_of_birth";
    protected static final String SECURE_PHOTO_ID_NUMBER = "secure_photo_id_number";
    protected static final String SECURE_PHOTO_ID_TYPE = "secure_photo_id_type";
    protected static final String SECURE_PHOTO_IMAGE_BASE_64 = "secure_photo_image_base_64";
    protected static final String SECURE_PHOTO_IMAGE_ID = "secure_photo_image_id";
    protected static final String SECURE_PHOTO_IS_ROAR_IMAGE = "secure_photo_is_roar_image";
    protected static final String SECURE_PHOTO_LATITUDE = "secure_photo_image_latitude";
    protected static final String SECURE_PHOTO_LOCATION_PROVIDER = "secure_photo_image_location_provider";
    protected static final String SECURE_PHOTO_LOCATION_TIME = "secure_photo_image_location_time";
    protected static final String SECURE_PHOTO_LONGITUDE = "secure_photo_image_longitude";
    protected static final String SECURE_PHOTO_PLACE_ID = "secure_photo_place_id";
    protected static final String SECURE_PHOTO_PROGRAM_SUB_TYPE = "secure_photo_program_sub_type";
    protected static final String SECURE_PHOTO_PROGRAM_TYPE = "secure_photo_program_type";
    protected static final String SECURE_PHOTO_REASON_CODE = "secure_photo_reason_code";
    protected static final String SECURE_PHOTO_RECIPIENT_NAME = "secure_photo_recipient_name";
    protected static final String SECURE_PHOTO_TIMESTAMP = "secure_photo_timestamp";
    protected static final String SECURE_PHOTO_TRACKING_ID = "secure_photo_tracking_id";
    protected static final String SECURE_PHOTO_TRANSPORTER_ID = "secure_photo_transporter_id";
    protected static final String SECURE_PHOTO_TRIDS = "secure_photo_image_location_trids";
    protected static final String SECURE_PHOTO_TYPE = "secure_photo_type";
    protected static final String TABLE_SECURE_PHOTO = "t_secure_photo";
}
