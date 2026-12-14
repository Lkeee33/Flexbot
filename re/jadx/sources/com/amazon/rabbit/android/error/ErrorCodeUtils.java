package com.amazon.rabbit.android.error;

/* JADX INFO: loaded from: classes4.dex */
public final class ErrorCodeUtils {
    private static final String BUSEY = "busey";
    private static final String EES = "ees";
    private static final String FIPS = "fips";
    private static final String FRAT = "frat";
    private static final String ITAS = "itas";
    private static final String MADS = "mads";
    private static final String MAP = "map";
    private static final String ODCS = "odcs";
    private static final String OTHER = "other";
    private static final String PTRAS = "ptras";
    private static final String PTRS = "ptrs";
    private static final String TAS = "tas";
    private static final String TCS = "tcs";
    private static final String TSMS = "tsms";

    private ErrorCodeUtils() {
    }

    public static String getErrorCodeServiceType(int i2) {
        if (i2 == 230 || i2 == 231) {
            return TAS;
        }
        if (i2 == 283 || i2 == 284) {
            return BUSEY;
        }
        switch (i2) {
            case 201:
            case 510:
                return PTRAS;
            case ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS /* 214 */:
            case ErrorCode.TE_INSTANT_OFFER_EXPIRED /* 272 */:
            case ErrorCode.TE_GET_INSTANT_OFFER_GENERICERROR /* 273 */:
            case 274:
            case 275:
            case 276:
            case ErrorCode.TE_ACCEPT_INSTANTOFFER_NOT_AVAILABLE /* 277 */:
            case ErrorCode.TE_REJECT_INSTANTOFFER_GENERICERROR /* 278 */:
            case ErrorCode.TE_REJECT_INSTANTOFFER_EXPIRED /* 279 */:
            case ErrorCode.TE_REJECT_INSTANTOFFER_NOT_AVAILABLE /* 280 */:
            case ErrorCode.TE_REJECT_INSTANTOFFER_SCHEDULING_LIMIT_EXCEEDED /* 281 */:
                return BUSEY;
            case ErrorCode.TE_UPDATE_TRANSPORTATION_MODE /* 220 */:
            case ErrorCode.TE_UPLOAD_PHONE_NUMBER /* 222 */:
            case 257:
            case 531:
            case ErrorCode.GET_CDA_DISCRIMINATORS /* 532 */:
            case 701:
                return TAS;
            case ErrorCode.TE_RECORD_ITINERARY_ERROR /* 286 */:
                return FIPS;
            case 504:
                return ODCS;
            case ErrorCode.GET_TRANSPORTER_SESSION /* 533 */:
            case 600:
            case 601:
                return TSMS;
            case ErrorCode.AUTHENTICATION_FAILURE /* 800 */:
            case ErrorCode.AUTHENTICATION_LOGOUT_FAILURE /* 801 */:
                return "map";
            default:
                switch (i2) {
                    case 207:
                    case 208:
                    case ErrorCode.TE_GET_AVAILABLE_REGIONS /* 210 */:
                    case 211:
                        return BUSEY;
                    case ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS /* 209 */:
                        return TAS;
                    default:
                        switch (i2) {
                            case ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_EXPIRED /* 235 */:
                            case 236:
                            case ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR /* 237 */:
                            case 238:
                            case ErrorCode.TE_FORFEIT_SCHEDULINGOFFER /* 239 */:
                            case 240:
                            case 241:
                            case ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED /* 242 */:
                            case ErrorCode.TE_REJECT_SCHEDULINGOFFER_NOT_AVAILABLE /* 243 */:
                                return BUSEY;
                            default:
                                switch (i2) {
                                    case 250:
                                    case 251:
                                    case ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC /* 252 */:
                                    case ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY /* 253 */:
                                    case 254:
                                    case 255:
                                        return ITAS;
                                    default:
                                        switch (i2) {
                                            case ErrorCode.TE_TSMS_GET_SESSION_GATEWAY /* 259 */:
                                                return TSMS;
                                            case ErrorCode.TE_PTRAS_BEGIN_TR_EXECUTION_GATEWAY /* 260 */:
                                                return PTRAS;
                                            case ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION /* 261 */:
                                            case ErrorCode.TE_TCS_VERIFY_OTP /* 262 */:
                                                return TCS;
                                            case ErrorCode.TE_FRAT_GET_SURVEY_QUESTIONS /* 263 */:
                                            case ErrorCode.TE_FRAT_SUBMIT_SURVEY_FEEDBACK /* 264 */:
                                                return FRAT;
                                            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_400 /* 265 */:
                                            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_5XX /* 266 */:
                                                return TAS;
                                            default:
                                                switch (i2) {
                                                    case 500:
                                                        return TSMS;
                                                    case 501:
                                                    case 502:
                                                        return TAS;
                                                    default:
                                                        switch (i2) {
                                                            case ErrorCode.SYNC_FETCH_SERVICE_AREA_INFO /* 515 */:
                                                            case ErrorCode.SYNC_FETCH_REGION_INFO /* 516 */:
                                                            case 517:
                                                            case ErrorCode.SYNC_PUSH_AVAILABILITY /* 518 */:
                                                            case ErrorCode.SYNC_SCHEDULE /* 519 */:
                                                                return BUSEY;
                                                            default:
                                                                switch (i2) {
                                                                    case ErrorCode.SYNC_FETCH_ELIGIBLE_SERVICE_AREAS /* 524 */:
                                                                    case ErrorCode.SYNC_INSTANT_OFFERS /* 529 */:
                                                                        return BUSEY;
                                                                    case ErrorCode.SYNC_ITINERARY /* 525 */:
                                                                        return PTRS;
                                                                    case ErrorCode.SYNC_NEW_OFFERS_AVAILABLE /* 526 */:
                                                                        return PTRAS;
                                                                    case ErrorCode.SYNC_EES /* 527 */:
                                                                        return EES;
                                                                    case ErrorCode.SYNC_CONFIG /* 528 */:
                                                                        return MADS;
                                                                    default:
                                                                        return OTHER;
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }
}
