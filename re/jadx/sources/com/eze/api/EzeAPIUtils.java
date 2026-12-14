package com.eze.api;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.ezetap.sdk.EzeConstants$CommunicationChannel;
import com.ezetap.sdk.EzeConstants$LoginAuthMode;
import com.ezetap.sdk.EzetapApiConfig;
import java.util.Hashtable;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes27.dex */
public class EzeAPIUtils {
    public static Hashtable<String, Object> addProductDetails(JSONObject jSONObject, Hashtable<String, Object> hashtable) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_PRODUCT_DETAILS)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(EzeAPIConstants.KEY_PRODUCT_DETAILS);
                    if (jSONObject3.has("brand")) {
                        hashtable.put("productBrand", jSONObject3.getString("brand"));
                    }
                    if (jSONObject3.has(EzeAPIConstants.KEY_PRODUCT_SKU_CODE)) {
                        hashtable.put("productSKUCode", jSONObject3.getString(EzeAPIConstants.KEY_PRODUCT_SKU_CODE));
                    }
                    if (jSONObject3.has(EzeAPIConstants.KEY_PRODUCT_SERIAL)) {
                        hashtable.put(EzeAPIConstants.KEY_PRODUCT_SERIAL_NO, jSONObject3.getString(EzeAPIConstants.KEY_PRODUCT_SERIAL));
                    }
                }
            }
        } catch (Exception unused) {
        }
        return hashtable;
    }

    public static String[] getAdditionalReferences(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("references")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("references").toString());
                    if (jSONObject3.has("additionalReferences")) {
                        JSONArray jSONArray = jSONObject3.getJSONArray("additionalReferences");
                        String[] strArr = new String[jSONArray.length()];
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            strArr[i2] = jSONArray.get(i2).toString();
                        }
                        return strArr;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Hashtable<String, Object> getAddlData(JSONObject jSONObject) {
        Hashtable<String, Object> hashtable = new Hashtable<>();
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_ADDL_DATA)) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get(EzeAPIConstants.KEY_ADDL_DATA).toString());
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        hashtable.put(next, jSONObject3.get(next));
                    }
                }
            }
            if (EzetapUserConfig.getDeviceSerial() != null) {
                hashtable.put("communicationDeviceId", EzetapUserConfig.getDeviceSerial());
                hashtable.put("preferredCommunication", EzeConstants$CommunicationChannel.BT);
            }
        } catch (Exception unused) {
        }
        return hashtable;
    }

    public static Double getAmount(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has("amount")) {
            return null;
        }
        double d2 = Double.parseDouble(jSONObject.get("amount").toString());
        Double dValueOf = Double.valueOf(d2);
        if (d2 <= 0.0d) {
            return null;
        }
        return dValueOf;
    }

    public static Double getAmountCashBack(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("amountCashback")) {
                    double d2 = Double.parseDouble(jSONObject2.get("amountCashback").toString());
                    Double dValueOf = Double.valueOf(d2);
                    if (d2 <= 0.0d) {
                        return null;
                    }
                    return dValueOf;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Hashtable<String, Object> getAppData(JSONObject jSONObject) {
        Hashtable<String, Object> hashtable = new Hashtable<>();
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_PAYTO_ACCNT)) {
                    String string = jSONObject2.get(EzeAPIConstants.KEY_PAYTO_ACCNT).toString();
                    if (!"".equals(string)) {
                        hashtable.put(EzeAPIConstants.KEY_ACCOUNT_LABEL, string);
                    }
                }
                if (jSONObject2.has(EzeAPIConstants.KEY_APP_DATA)) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get(EzeAPIConstants.KEY_APP_DATA).toString());
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        hashtable.put(next, jSONObject3.get(next));
                    }
                }
            }
        } catch (Exception unused) {
        }
        return hashtable;
    }

    public static int getAttachSignFlow(JSONObject jSONObject) {
        if (!jSONObject.has("image")) {
            return 9;
        }
        try {
            if (new JSONObject(jSONObject.get("image").toString()).has(EzeAPIConstants.KEY_IMAGE_DATA)) {
                return jSONObject.has(EzeAPIConstants.KEY_EMI_ID) ? 11 : 10;
            }
        } catch (Exception unused) {
        }
        return 12;
    }

    public static String getBankAccNumber(JSONObject jSONObject) {
        try {
            if (jSONObject.has(EzeAPIConstants.KEY_CHEQUE)) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get(EzeAPIConstants.KEY_CHEQUE).toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_BANK_ACCOUNT_NUMBER)) {
                    String string = jSONObject2.get(EzeAPIConstants.KEY_BANK_ACCOUNT_NUMBER).toString();
                    return "".equalsIgnoreCase(string) ? "" : string;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static String getBankCode(JSONObject jSONObject) {
        try {
            if (jSONObject.has(EzeAPIConstants.KEY_CHEQUE)) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get(EzeAPIConstants.KEY_CHEQUE).toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_BANK_CODE)) {
                    String string = jSONObject2.get(EzeAPIConstants.KEY_BANK_CODE).toString();
                    return "".equalsIgnoreCase(string) ? "" : string;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static String getBankName(JSONObject jSONObject) {
        try {
            if (jSONObject.has(EzeAPIConstants.KEY_CHEQUE)) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get(EzeAPIConstants.KEY_CHEQUE).toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_BANK_NAME)) {
                    String string = jSONObject2.get(EzeAPIConstants.KEY_BANK_NAME).toString();
                    return "".equalsIgnoreCase(string) ? "" : string;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static String getCardLastFourDigits(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has(EzeAPIConstants.KEY_CARD_LAST_4_DIGITS)) {
            return null;
        }
        String string = jSONObject.get(EzeAPIConstants.KEY_CARD_LAST_4_DIGITS).toString();
        if ("".equalsIgnoreCase(string)) {
            return null;
        }
        return string;
    }

    public static Double getCashBack(JSONObject jSONObject) throws Exception {
        Double dValueOf = Double.valueOf(0.0d);
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_AMOUNT_CASH_BACK)) {
                    double d2 = Double.parseDouble(jSONObject2.get(EzeAPIConstants.KEY_AMOUNT_CASH_BACK).toString());
                    return d2 <= 0.0d ? dValueOf : Double.valueOf(d2);
                }
            }
        } catch (Exception unused) {
        }
        return dValueOf;
    }

    public static String getChequeDate(JSONObject jSONObject) {
        try {
            if (jSONObject.has(EzeAPIConstants.KEY_CHEQUE)) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get(EzeAPIConstants.KEY_CHEQUE).toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_CHEQUE_DATE)) {
                    String string = jSONObject2.get(EzeAPIConstants.KEY_CHEQUE_DATE).toString();
                    return "".equalsIgnoreCase(string) ? "" : string;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static String getChequeNumber(JSONObject jSONObject) {
        try {
            if (jSONObject.has(EzeAPIConstants.KEY_CHEQUE)) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get(EzeAPIConstants.KEY_CHEQUE).toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_CHEQUE_NUMBER)) {
                    String string = jSONObject2.get(EzeAPIConstants.KEY_CHEQUE_NUMBER).toString();
                    return "".equalsIgnoreCase(string) ? "" : string;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static EzeConstants$CommunicationChannel getCommunicationChannel(String str) {
        if (str.equalsIgnoreCase("")) {
            return null;
        }
        EzeConstants$CommunicationChannel ezeConstants$CommunicationChannel = EzeConstants$CommunicationChannel.MOCK;
        if (str.equalsIgnoreCase(ezeConstants$CommunicationChannel.toString())) {
            return ezeConstants$CommunicationChannel;
        }
        EzeConstants$CommunicationChannel ezeConstants$CommunicationChannel2 = EzeConstants$CommunicationChannel.NONE;
        if (str.equalsIgnoreCase(ezeConstants$CommunicationChannel2.toString())) {
            return ezeConstants$CommunicationChannel2;
        }
        EzeConstants$CommunicationChannel ezeConstants$CommunicationChannel3 = EzeConstants$CommunicationChannel.USBA;
        if (str.equalsIgnoreCase(ezeConstants$CommunicationChannel3.toString())) {
            return ezeConstants$CommunicationChannel3;
        }
        return null;
    }

    public static String getCustomerName(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("customer")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("customer").toString());
                    if (jSONObject3.has("name")) {
                        String string = jSONObject3.get("name").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getData(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            try {
                String string = jSONObject.getString(str);
                if (!"".equalsIgnoreCase(string) && string != null) {
                    return string;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static Hashtable<String, Object> getDeviceSerial() {
        Hashtable<String, Object> hashtable = new Hashtable<>();
        if (EzetapUserConfig.getDeviceSerial() != null) {
            hashtable.put("communicationDeviceId", EzetapUserConfig.getDeviceSerial());
            hashtable.put("preferredCommunication", EzeConstants$CommunicationChannel.BT);
        }
        return hashtable;
    }

    public static String getEmailID(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("customer")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("customer").toString());
                    if (jSONObject3.has("email")) {
                        String string = jSONObject3.get("email").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getEmiID(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has(EzeAPIConstants.KEY_EMI_ID) || jSONObject.get(EzeAPIConstants.KEY_EMI_ID).toString().equalsIgnoreCase("")) {
            return null;
        }
        return jSONObject.get(EzeAPIConstants.KEY_EMI_ID).toString();
    }

    public static String getEmiType(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("emiType")) {
                    return jSONObject2.getString("emiType");
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getEndDateForTransHistory(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has("endDate")) {
            return null;
        }
        String string = jSONObject.get("endDate").toString();
        if ("".equalsIgnoreCase(string)) {
            return null;
        }
        return string;
    }

    public static String getExternalReference2(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("references")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("references").toString());
                    if (jSONObject3.has("reference2")) {
                        String string = jSONObject3.get("reference2").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getExternalReference3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("references")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("references").toString());
                    if (jSONObject3.has("reference3")) {
                        String string = jSONObject3.get("reference3").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getExternalReference4(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("references")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("references").toString());
                    if (jSONObject3.has("reference4")) {
                        String string = jSONObject3.get("reference4").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getExternalReference5(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("references")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("references").toString());
                    if (jSONObject3.has("reference5")) {
                        String string = jSONObject3.get("reference5").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getExternalReference6(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("references")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("references").toString());
                    if (jSONObject3.has("reference6")) {
                        String string = jSONObject3.get("reference6").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getExternalReference7(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("references")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("references").toString());
                    if (jSONObject3.has("reference7")) {
                        String string = jSONObject3.get("reference7").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Double getGST_NumericValues(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return Double.valueOf(Double.parseDouble(jSONObject.getString(str)));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getGST_Values(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.getString(str);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Bitmap getImageBitmap(JSONObject jSONObject) throws Exception {
        JSONObject jSONObject2 = new JSONObject(jSONObject.get("image").toString());
        if (!jSONObject2.has(EzeAPIConstants.KEY_IMAGE_DATA)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(jSONObject2.get(EzeAPIConstants.KEY_IMAGE_DATA).toString(), 0);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    public static Bitmap.CompressFormat getImageFormat(JSONObject jSONObject) throws Exception {
        JSONObject jSONObject2 = new JSONObject(jSONObject.get("image").toString());
        if (!jSONObject2.has("imageType") || jSONObject2.get("imageType").toString().equalsIgnoreCase("")) {
            return null;
        }
        if (jSONObject2.get("imageType").toString().equalsIgnoreCase("jpeg")) {
            return Bitmap.CompressFormat.JPEG;
        }
        if (jSONObject2.get("imageType").toString().equalsIgnoreCase("png")) {
            return Bitmap.CompressFormat.PNG;
        }
        if (jSONObject2.get("imageType").toString().equalsIgnoreCase("webp")) {
            return Bitmap.CompressFormat.WEBP;
        }
        return null;
    }

    public static JSONArray getJSONArrayFromObject(JSONObject jSONObject, String str) throws Exception {
        return jSONObject.has(str) ? jSONObject.getJSONArray(str) : new JSONArray();
    }

    public static String[] getLabels() {
        return new String[]{"WALLET_USER_" + EzetapUserConfig.getUserName()};
    }

    public static String[] getLabels(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_LABELS)) {
                    JSONArray jSONArray = jSONObject2.getJSONArray(EzeAPIConstants.KEY_LABELS);
                    String[] strArr = new String[jSONArray.length()];
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        strArr[i2] = jSONArray.get(i2).toString();
                    }
                    return strArr;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static EzeConstants$LoginAuthMode getLoginAuthCode(String str) {
        if ("USERID".equalsIgnoreCase(str)) {
            return EzeConstants$LoginAuthMode.EZETAP_LOGIN_CUSTOM;
        }
        return "APPKEY".equalsIgnoreCase(str) ? EzeConstants$LoginAuthMode.EZETAP_LOGIN_BYPASS : EzeConstants$LoginAuthMode.EZETAP_LOGIN_BYPASS;
    }

    public static String getMobileNumber(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("customer")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("customer").toString());
                    if (jSONObject3.has("mobileNo")) {
                        String string = jSONObject3.get("mobileNo").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getMode(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has(ConfigurationConstants.AttrKeys.mode)) {
            return null;
        }
        String string = jSONObject.get(ConfigurationConstants.AttrKeys.mode).toString();
        if ("".equalsIgnoreCase(string)) {
            return null;
        }
        return string;
    }

    public static String getOrderNumber(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("references")) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.get("references").toString());
                    if (jSONObject3.has("reference1")) {
                        String string = jSONObject3.get("reference1").toString();
                        if ("".equalsIgnoreCase(string)) {
                            return null;
                        }
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static EzetapApiConfig getPayToAccAppKey(JSONObject jSONObject) {
        EzetapApiConfig ezeUserConfig = EzetapUserConfig.getEzeUserConfig();
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_PAYTO_ACCNT)) {
                    String string = jSONObject2.get(EzeAPIConstants.KEY_PAYTO_ACCNT).toString();
                    if (!"".equals(string) && string != null) {
                        ezeUserConfig.appKey = string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return ezeUserConfig;
    }

    public static String getPayerVPA(JSONObject jSONObject) {
        try {
            if (jSONObject.has(EzeAPIConstants.KEY_UPI)) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get(EzeAPIConstants.KEY_UPI).toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_PAYER_VPA)) {
                    String string = jSONObject2.get(EzeAPIConstants.KEY_PAYER_VPA).toString();
                    return "".equalsIgnoreCase(string) ? "" : string;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static String getPaymentBy(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("options")) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
            if (jSONObject2.has("paymentBy")) {
                return jSONObject2.getString("paymentBy");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getPaymentMode(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_PAYMENT_MODE)) {
                    return jSONObject2.getString(EzeAPIConstants.KEY_PAYMENT_MODE);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String getProviderName(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has("providerName")) {
                    return jSONObject2.getString("providerName");
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static double getServiceFeeAmount(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("options")) {
                return -1.0d;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
            if (jSONObject2.has("serviceFee")) {
                return jSONObject2.getDouble("serviceFee");
            }
            return -1.0d;
        } catch (Exception unused) {
            return -1.0d;
        }
    }

    public static String getStartDateForTransHistory(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has("startDate")) {
            return null;
        }
        String string = jSONObject.get("startDate").toString();
        if ("".equalsIgnoreCase(string)) {
            return null;
        }
        return string;
    }

    public static double getTip(JSONObject jSONObject) {
        try {
            if (jSONObject.has("options")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("options").toString());
                if (jSONObject2.has(EzeAPIConstants.KEY_AMOUNT_TIP)) {
                    double d2 = Double.parseDouble(jSONObject2.get(EzeAPIConstants.KEY_AMOUNT_TIP).toString());
                    if (d2 <= 0.0d) {
                        return 0.0d;
                    }
                    return d2;
                }
            }
        } catch (Exception unused) {
        }
        return 0.0d;
    }

    public static String getTransactionID(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has(EzeAPIConstants.KEY_TRANSACTION_ID)) {
            return null;
        }
        String string = jSONObject.get(EzeAPIConstants.KEY_TRANSACTION_ID).toString();
        if ("".equalsIgnoreCase(string)) {
            return null;
        }
        return string;
    }

    public static double getTxnAmount(JSONObject jSONObject) {
        if (jSONObject == null) {
            return 0.0d;
        }
        try {
            if (jSONObject.has("amount")) {
                return jSONObject.getDouble("amount");
            }
            return 0.0d;
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static String getTxnId(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        try {
            return jSONObject.has(EzeAPIConstants.KEY_TRANSACTION_ID) ? jSONObject.getString(EzeAPIConstants.KEY_TRANSACTION_ID) : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getUserNameForTransHistory(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has(EzetapConstants.AGENT_NAME)) {
            return null;
        }
        String string = jSONObject.get(EzetapConstants.AGENT_NAME).toString();
        if ("".equalsIgnoreCase(string)) {
            return null;
        }
        return string;
    }

    public static String getValueForKey(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.get(str).toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static boolean isAmountInvalid(Double d2, Double d3, String str) {
        if (EzeAPIConstants.KEY_PAYMENT_MODE_SALE.equalsIgnoreCase(str)) {
            return d2 == null;
        }
        if (EzeAPIConstants.KEY_PAYMENT_MODE_CASHBACK.equalsIgnoreCase(str)) {
            return d2 == null && d3 == null;
        }
        return !EzeAPIConstants.KEY_PAYMENT_MODE_CASH_AT_POS.equalsIgnoreCase(str) || d3 == null;
    }

    public static boolean isEmailValid(String str) {
        if (str.length() > 0) {
            return str.trim().matches("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        }
        return false;
    }

    public static boolean isTransactionAuthorized(Intent intent) {
        if (intent == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(intent.getStringExtra("responseData"));
            String string = jSONObject.has(EzeAPIConstants.KEY_TRANSACTION_ID) ? jSONObject.get(EzeAPIConstants.KEY_TRANSACTION_ID).toString() : "";
            return ("".equals(string) || string == null || !"AUTHORIZED".equalsIgnoreCase(jSONObject.has("status") ? jSONObject.get("status").toString() : "")) ? false : true;
        } catch (Exception unused) {
        }
    }

    public static JSONObject returnBQRObject(String str) throws Exception {
        new JSONObject(str);
        return new JSONObject();
    }

    public static JSONObject returnBusinessOffersObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(EzeAPIConstants.KEY_BO_OFFER_CODE, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_OFFER_CODE));
        jSONObject2.put(EzeAPIConstants.KEY_BO_TXN_ID, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_TXN_ID));
        jSONObject2.put(EzeAPIConstants.KEY_BO_BASE_AMOUNT, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_BASE_AMOUNT));
        jSONObject2.put(EzeAPIConstants.KEY_BO_DISCOUNT, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_DISCOUNT));
        jSONObject2.put(EzeAPIConstants.KEY_BO_TYPE, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_TYPE));
        jSONObject2.put(EzeAPIConstants.KEY_BO_PRODUCT_NAME, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_PRODUCT_NAME));
        jSONObject2.put(EzeAPIConstants.KEY_BO_BRAND_NAME, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_BRAND_NAME));
        jSONObject2.put(EzeAPIConstants.KEY_BO_PRODUCT_CATEGORY, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_PRODUCT_CATEGORY));
        jSONObject2.put(EzeAPIConstants.KEY_BO_PRODUCT_SERIAL, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_PRODUCT_SERIAL));
        jSONObject2.put(EzeAPIConstants.KEY_BO_PARTIAL_DISCOUNT, getValueForKey(jSONObject, EzeAPIConstants.KEY_BO_PARTIAL_DISCOUNT));
        return jSONObject2;
    }

    public static JSONObject returnCNPObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(EzeAPIConstants.KEY_WALLET, returnWalletObject(str));
        jSONObject.put(EzeAPIConstants.KEY_CARD, returnCardObject(str));
        jSONObject.put(EzeAPIConstants.KEY_UPI, returnUPIObject(str));
        return jSONObject;
    }

    public static JSONObject returnCardObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(EzeAPIConstants.KEY_MASKED_CARD_NO, getValueForKey(jSONObject, EzeAPIConstants.KEY_FORMATTED_PAN));
        jSONObject2.put(EzeAPIConstants.KEY_CARD_BRAND, getValueForKey(jSONObject, EzeAPIConstants.KEY_PAYMENT_CARD_BRAND));
        jSONObject2.put(EzeAPIConstants.KEY_CARD_TYPE, getValueForKey(jSONObject, EzeAPIConstants.KEY_PAYMENT_CARD_TYPE));
        jSONObject2.put(EzeAPIConstants.KEY_CARD_ISSUER, getValueForKey(jSONObject, EzeAPIConstants.KEY_ISSUER_CODE));
        jSONObject2.put(EzeAPIConstants.KEY_NAME_ON_CARD, getValueForKey(jSONObject, EzeAPIConstants.KEY_NAME_ON_CARD));
        return jSONObject2;
    }

    public static JSONObject returnChequeObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(EzeAPIConstants.KEY_BANK_CODE, getValueForKey(jSONObject, EzeAPIConstants.KEY_BANK_CODE));
        jSONObject2.put(EzeAPIConstants.KEY_CHEQUE_NUMBER, getValueForKey(jSONObject, EzeAPIConstants.KEY_CHEQUE_NUMBER));
        jSONObject2.put(EzeAPIConstants.KEY_CHEQUE_DATE, getValueForKey(jSONObject, EzeAPIConstants.KEY_CHEQUE_DATE));
        jSONObject2.put(EzeAPIConstants.KEY_BANK_NAME, getValueForKey(jSONObject, EzeAPIConstants.KEY_BANK_NAME));
        jSONObject2.put(EzeAPIConstants.KEY_BANK_ACCOUNT_NUMBER, getValueForKey(jSONObject, EzeAPIConstants.KEY_BANK_ACCOUNT_NUMBER));
        return jSONObject2;
    }

    public static JSONObject returnCustomerObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("email", getValueForKey(jSONObject, EzeAPIConstants.KEY_CUSTOMER_EMAIL));
        jSONObject2.put("mobileNo", getValueForKey(jSONObject, EzeAPIConstants.KEY_CUSTOMER_MOBILE));
        jSONObject2.put("name", getValueForKey(jSONObject, EzeAPIConstants.KEY_CUSTOMER_NAME));
        return jSONObject2;
    }

    public static JSONObject returnMerchantObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("merchantName", getValueForKey(jSONObject, "merchantName"));
        jSONObject2.put(EzeAPIConstants.KEY_MERCHANT_CODE, getValueForKey(jSONObject, EzeAPIConstants.KEY_MERCHANT_CODE));
        return jSONObject2;
    }

    public static JSONObject returnReceiptObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(EzeAPIConstants.KEY_RECEIPT_DATE, getValueForKey(jSONObject, EzeAPIConstants.KEY_CHARGE_SLIP_DATE));
        jSONObject2.put(EzeAPIConstants.KEY_RCPT_URL, getValueForKey(jSONObject, EzeAPIConstants.KEY_CUST_RCPT_URL));
        return jSONObject2;
    }

    public static JSONObject returnReferencesObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has(EzeAPIConstants.KEY_EXT_REF1)) {
            jSONObject2.put("reference1", getValueForKey(jSONObject, EzeAPIConstants.KEY_EXT_REF1));
        }
        if (jSONObject.has(EzeAPIConstants.KEY_EXT_REF2)) {
            jSONObject2.put("reference2", getValueForKey(jSONObject, EzeAPIConstants.KEY_EXT_REF2));
        }
        if (jSONObject.has(EzeAPIConstants.KEY_EXT_REF3)) {
            jSONObject2.put("reference3", getValueForKey(jSONObject, EzeAPIConstants.KEY_EXT_REF3));
        }
        if (jSONObject.has(EzeAPIConstants.KEY_EXT_REF4)) {
            jSONObject2.put("reference4", getValueForKey(jSONObject, EzeAPIConstants.KEY_EXT_REF4));
        }
        if (jSONObject.has(EzeAPIConstants.KEY_EXT_REF5)) {
            jSONObject2.put("reference5", getValueForKey(jSONObject, EzeAPIConstants.KEY_EXT_REF5));
        }
        if (jSONObject.has(EzeAPIConstants.KEY_EXT_REF6)) {
            jSONObject2.put("reference6", getValueForKey(jSONObject, EzeAPIConstants.KEY_EXT_REF6));
        }
        if (jSONObject.has(EzeAPIConstants.KEY_EXT_REF7)) {
            jSONObject2.put("reference7", getValueForKey(jSONObject, EzeAPIConstants.KEY_EXT_REF7));
        }
        if (jSONObject.has("externalRefNumbers")) {
            jSONObject2.put("additionalReferences", getJSONArrayFromObject(jSONObject, "externalRefNumbers"));
        }
        return jSONObject2;
    }

    public static JSONObject returnTransactionObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(EzeAPIConstants.KEY_TRANSACTION_ID, getValueForKey(jSONObject, EzeAPIConstants.KEY_TRANSACTION_ID));
        jSONObject2.put(EzeAPIConstants.KEY_CARD_LAST_4_DIGITS, getValueForKey(jSONObject, EzeAPIConstants.KEY_CARD_LAST_4_DIGITS));
        jSONObject2.put(EzeAPIConstants.KEY_CARD_TXN_TYPE_DESC, getValueForKey(jSONObject, EzeAPIConstants.KEY_CARD_TXN_TYPE_DESC));
        jSONObject2.put(EzeAPIConstants.KEY_TRANSACTION_VOID, getValueForKey(jSONObject, EzeAPIConstants.KEY_TRANSACTION_VOID));
        jSONObject2.put(EzeAPIConstants.KEY_TRANSACTION_REFUNDABLE, getValueForKey(jSONObject, EzeAPIConstants.KEY_TRANSACTION_REFUNDABLE));
        jSONObject2.put(EzeAPIConstants.KEY_ONLINE_REFUNDABLE, getValueForKey(jSONObject, EzeAPIConstants.KEY_ONLINE_REFUNDABLE));
        jSONObject2.put(EzeAPIConstants.KEY_TXN_DATE, getValueForKey(jSONObject, EzeAPIConstants.KEY_POSTING_DATE));
        jSONObject2.put("amount", getValueForKey(jSONObject, "amount"));
        jSONObject2.put(EzeAPIConstants.KEY_AMOUNT_ORIGINAL, getValueForKey(jSONObject, EzeAPIConstants.KEY_AMOUNT_ORIGINAL));
        jSONObject2.put(EzeAPIConstants.KEY_AMOUNT_CASH_BACK, getValueForKey(jSONObject, EzeAPIConstants.KEY_AMOUNT_CASH_BACK));
        jSONObject2.put(EzeAPIConstants.KEY_AMOUNT_ADDITIONAL, getValueForKey(jSONObject, EzeAPIConstants.KEY_AMOUNT_ADDITIONAL));
        jSONObject2.put("currencyCode", getValueForKey(jSONObject, "currencyCode"));
        jSONObject2.put(EzeAPIConstants.KEY_PAYMENT_MODE, getValueForKey(jSONObject, EzeAPIConstants.KEY_PAYMENT_MODE));
        jSONObject2.put(EzeAPIConstants.KEY_AUTH_CODE, getValueForKey(jSONObject, EzeAPIConstants.KEY_AUTH_CODE));
        jSONObject2.put(EzeAPIConstants.KEY_MID, getValueForKey(jSONObject, EzeAPIConstants.KEY_MID));
        jSONObject2.put(EzeAPIConstants.KEY_TID, getValueForKey(jSONObject, EzeAPIConstants.KEY_TID));
        jSONObject2.put(EzeAPIConstants.KEY_EMI_ID, getValueForKey(jSONObject, EzeAPIConstants.KEY_EMI_ID));
        jSONObject2.put(EzeAPIConstants.KEY_SIGN_REQD, getValueForKey(jSONObject, EzeAPIConstants.KEY_SIGN_REQD));
        jSONObject2.put("status", getValueForKey(jSONObject, "status"));
        jSONObject2.put(EzeAPIConstants.KEY_TXN_TYPE, getValueForKey(jSONObject, EzeAPIConstants.KEY_TXN_TYPE));
        jSONObject2.put(EzeAPIConstants.KEY_PROCESS_CODE, getValueForKey(jSONObject, EzeAPIConstants.KEY_PROCESS_CODE));
        jSONObject2.put(EzeAPIConstants.KEY_ADDITIONAL_AMOUNT, getValueForKey(jSONObject, EzeAPIConstants.KEY_ADDITIONAL_AMOUNT));
        jSONObject2.put(EzeAPIConstants.KEY_ACQUIRER_CODE, getValueForKey(jSONObject, EzeAPIConstants.KEY_ACQUIRER_CODE));
        jSONObject2.put(EzeAPIConstants.KEY_DEVICE_SERIAL, getValueForKey(jSONObject, EzeAPIConstants.KEY_DEVICE_SERIAL));
        jSONObject2.put(EzeAPIConstants.KEY_DEVICE_BATTERY_VOLTAGE, getValueForKey(jSONObject, EzeAPIConstants.KEY_DEVICE_BATTERY_VOLTAGE));
        jSONObject2.put("deviceType", getValueForKey(jSONObject, "deviceType"));
        jSONObject2.put(EzeAPIConstants.KEY_ACCOUNT_LABEL, getValueForKey(jSONObject, EzeAPIConstants.KEY_ACCOUNT_LABEL));
        jSONObject2.put(EzeAPIConstants.KEY_BUSINESS_OFFERS, returnBusinessOffersObject(str));
        jSONObject2.put(EzeAPIConstants.KEY_EMI_DETAILS, getValueForKey(jSONObject, EzeAPIConstants.KEY_EMI_DETAILS));
        jSONObject2.put(EzeAPIConstants.KEY_ISSUER_CODE, getValueForKey(jSONObject, EzeAPIConstants.KEY_ISSUER_CODE));
        jSONObject2.put(EzeAPIConstants.KEY_EMI_INTEREST_RATE, getValueForKey(jSONObject, EzeAPIConstants.KEY_EMI_INTEREST_RATE));
        jSONObject2.put(EzeAPIConstants.KEY_EMI_STATUS, getValueForKey(jSONObject, EzeAPIConstants.KEY_EMI_STATUS));
        jSONObject2.put(EzeAPIConstants.KEY_EMI_TERM, getValueForKey(jSONObject, EzeAPIConstants.KEY_EMI_TERM));
        jSONObject2.put(EzeAPIConstants.KEY_TOTAL_PAYBACK, getValueForKey(jSONObject, EzeAPIConstants.KEY_TOTAL_PAYBACK));
        jSONObject2.put(EzeAPIConstants.KEY_TOTAL_CASHBACK, getValueForKey(jSONObject, EzeAPIConstants.KEY_TOTAL_CASHBACK));
        jSONObject2.put(EzeAPIConstants.KEY_SERVICE_FEE_AMOUNT, getValueForKey(jSONObject, EzeAPIConstants.KEY_SERVICE_FEE_AMOUNT));
        jSONObject2.put(EzeAPIConstants.KEY_SERVICE_FEE_AMOUNT, getValueForKey(jSONObject, EzeAPIConstants.KEY_SERVICE_FEE_AMOUNT));
        if (jSONObject2.has(EzeAPIConstants.KEY_SUBVENTION_DETAILS)) {
            jSONObject2.put(EzeAPIConstants.KEY_SUBVENTION_ENTITY, getValueForKey(jSONObject, EzeAPIConstants.KEY_SUBVENTION_ENTITY));
            jSONObject2.put(EzeAPIConstants.KEY_SUBVENTION_TYPE, getValueForKey(jSONObject, EzeAPIConstants.KEY_SUBVENTION_TYPE));
            jSONObject2.put(EzeAPIConstants.KEY_SUBVENTION_AMOUNT, getValueForKey(jSONObject, EzeAPIConstants.KEY_SUBVENTION_AMOUNT));
            jSONObject2.put(EzeAPIConstants.KEY_SUBVENTION_RATE, getValueForKey(jSONObject, EzeAPIConstants.KEY_SUBVENTION_RATE));
            jSONObject2.put(EzeAPIConstants.KEY_SUBVENTION_FIXED, getValueForKey(jSONObject, EzeAPIConstants.KEY_SUBVENTION_FIXED));
        }
        jSONObject2.put(EzeAPIConstants.KEY_SETTLEMENT_STATUS, getValueForKey(jSONObject, EzeAPIConstants.KEY_SETTLEMENT_STATUS));
        jSONObject2.put(EzeAPIConstants.KEY_POSTING_DATE, getValueForKey(jSONObject, EzeAPIConstants.KEY_POSTING_DATE));
        jSONObject2.put(EzeAPIConstants.KEY_RR_NUMBER, getValueForKey(jSONObject, EzeAPIConstants.KEY_RR_NUMBER));
        jSONObject2.put(EzeAPIConstants.KEY_INVOICE_NUMBER, getValueForKey(jSONObject, EzeAPIConstants.KEY_INVOICE_NUMBER));
        jSONObject2.put(EzeAPIConstants.KEY_PG_INVOICE_NUMBER, getValueForKey(jSONObject, EzeAPIConstants.KEY_PG_INVOICE_NUMBER));
        jSONObject2.put(EzeAPIConstants.KEY_BATCH_NUMBER, getValueForKey(jSONObject, EzeAPIConstants.KEY_BATCH_NUMBER));
        return jSONObject2;
    }

    public static JSONObject returnTxnOfflineObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(EzeAPIConstants.KEY_FILE_ID, getValueForKey(jSONObject, EzeAPIConstants.KEY_FILE_ID));
        jSONObject2.put("uri", getValueForKey(jSONObject, "uri"));
        return jSONObject2;
    }

    public static JSONObject returnUPIObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has(EzeAPIConstants.KEY_PAYER_NAME)) {
            jSONObject2.put(EzeAPIConstants.KEY_PAYER_VPA, getValueForKey(jSONObject, EzeAPIConstants.KEY_CUSTOMER_NAME));
        }
        return jSONObject2;
    }

    public static JSONObject returnWalletObject(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(EzeAPIConstants.KEY_WALLET_PROVIDER, getValueForKey(jSONObject, EzeAPIConstants.KEY_WALLET_PROVIDER));
        jSONObject2.put(EzeAPIConstants.KEY_WALLET_CUSTOMER_AUTH_ID, getValueForKey(jSONObject, EzeAPIConstants.KEY_WALLET_CUSTOMER_AUTH_ID));
        jSONObject2.put(EzeAPIConstants.KEY_WALLET_CHANNEL_ID, getValueForKey(jSONObject, EzeAPIConstants.KEY_WALLET_CHANNEL_ID));
        jSONObject2.put(EzeAPIConstants.KEY_WALLET_MID, getValueForKey(jSONObject, EzeAPIConstants.KEY_WALLET_MID));
        jSONObject2.put(EzeAPIConstants.KEY_WALLET_ACQUIRER, getValueForKey(jSONObject, EzeAPIConstants.KEY_WALLET_ACQUIRER));
        jSONObject2.put(EzeAPIConstants.KEY_WALLET_REF_TXN_ID, getValueForKey(jSONObject, EzeAPIConstants.KEY_WALLET_REF_TXN_ID));
        return jSONObject2;
    }

    public static boolean shouldSaveLocally(JSONObject jSONObject) throws Exception {
        if (jSONObject.has("saveLocally")) {
            return jSONObject.getBoolean("saveLocally");
        }
        return false;
    }
}
