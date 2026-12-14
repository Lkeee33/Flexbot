package com.honeywell.aidc;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.honeywell.Message;
import java.util.EventObject;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes15.dex */
public class DcsJsonRpcHelper {
    private static AtomicInteger sId = new AtomicInteger();

    public static Message build(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", sId.incrementAndGet());
            jSONObject.put("jsonrpc", "2.0");
            jSONObject.put("method", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        Message message = new Message(jSONObject.toString());
        message.extras = new HashMap();
        return message;
    }

    public static Message build(String str, String str2, Object obj) {
        HashMap map = new HashMap();
        map.put(str2, obj);
        return build(str, map);
    }

    public static Message build(String str, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", sId.incrementAndGet());
            jSONObject.put("jsonrpc", "2.0");
            jSONObject.put("method", str);
            jSONObject.put("params", JsonUtil.mapToJson(map));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        Message message = new Message(jSONObject.toString());
        message.extras = new HashMap();
        return message;
    }

    public static BarcodeReaderInfo buildBarcodeReaderInfo(JSONObject jSONObject) {
        if (jSONObject.has("IMG_SCANNER_NAME")) {
            jSONObject.optString("IMG_SCANNER_NAME", "dcs.scanner.imager");
        } else if (jSONObject.has("scanner")) {
            jSONObject.optString("scanner", "dcs.scanner.imager");
        }
        jSONObject.optString("IMG_FRIENDLY_SCANNER_NAME", "Internal Scanner");
        jSONObject.optString("IMG_SCAN_ENGINE", null);
        jSONObject.optString("DEC_REVISION_FULL_DECODER", null);
        jSONObject.optString("DEC_REVISION_FAST_DECODER", null);
        jSONObject.optString("DEC_REVISION_CONTROL_LOGIC", null);
        jSONObject.optString("IMG_SCAN_ENGINE_VERSION", null);
        jSONObject.optInt("IMG_FRAME_HEIGHT");
        jSONObject.optInt("IMG_FRAME_WIDTH");
        return new BarcodeReaderInfo();
    }

    public static void checkRuntimeError(Message message) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject(message.action);
            if (jSONObject.has("error")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("error");
                if (jSONObject2.getInt(EzetapConstants.CODE) == -32602) {
                    throw new IllegalArgumentException("Invalid parameter(s) provided.");
                }
                string = jSONObject2.getString("message");
            } else {
                string = null;
            }
            if (string != null) {
                throw new RuntimeException(string);
            }
        } catch (JSONException e2) {
            throw new RuntimeException("An error occurred while communicating with the scanner service.", e2);
        }
    }

    public static void checkScannerNotClaimedException(Message message) throws ScannerNotClaimedException {
        try {
            JSONObject jSONObject = new JSONObject(message.action);
            if ((jSONObject.has("error") ? jSONObject.getJSONObject("error").getInt(EzetapConstants.CODE) : 0) == -30000) {
                throw new ScannerNotClaimedException("Scanner is not claimed.");
            }
        } catch (JSONException e2) {
            throw new RuntimeException("An error occurred while communicating with the scanner service.", e2);
        }
    }

    public static void checkScannerUnavailable(Message message) throws ScannerUnavailableException {
        try {
            JSONObject jSONObject = new JSONObject(message.action);
            if ((jSONObject.has("error") ? jSONObject.getJSONObject("error").getInt(EzetapConstants.CODE) : 0) == -30001) {
                throw new ScannerUnavailableException("Specified scanner is unavailable.");
            }
        } catch (JSONException e2) {
            throw new RuntimeException("An error occurred while communicating with the scanner service.", e2);
        }
    }

    public static EventObject getEvent(Object obj, Message message) {
        try {
            JSONObject jSONObject = new JSONObject(message.action);
            String string = jSONObject.getString("method");
            if (string.equals("scanner.barcodeEvent")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params").getJSONObject(OptionalModuleUtils.BARCODE);
                return new BarcodeReadEvent(obj, jSONObject2.getString("data"), jSONObject2.getString("charset"), jSONObject2.getString("honeywellId"), jSONObject2.getString("aimId"), jSONObject2.getString(KirchhoffDaoConstants.COLUMN_TIMESTAMP), jSONObject2.has("bounds") ? jSONObject2.getString("bounds") : null);
            }
            if (string.equals("scanner.failureEvent")) {
                String string2 = jSONObject.getJSONObject("params").getString(KirchhoffDaoConstants.COLUMN_TIMESTAMP);
                BarcodeFailureEvent barcodeFailureEvent = new BarcodeFailureEvent(obj);
                DebugLog.d("Enter constructor");
                DebugLog.d("timestamp = " + string2);
                DebugLog.d("Exit constructor");
                return barcodeFailureEvent;
            }
            if (string.equals("scanner.triggerEvent")) {
                boolean z2 = jSONObject.getJSONObject("params").getBoolean("state");
                TriggerStateChangeEvent triggerStateChangeEvent = new TriggerStateChangeEvent(string);
                DebugLog.d("Enter constructor");
                DebugLog.d("state = ".concat(z2 ? "pressed" : "released"));
                DebugLog.d("Exit constructor");
                return triggerStateChangeEvent;
            }
            if (!string.equals("internal.scannerDeviceEvent")) {
                return null;
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("params").getJSONObject("info");
            buildBarcodeReaderInfo(jSONObject3);
            jSONObject3.optInt("IMG_CONNECTION_STATUS", 0);
            return new BarcodeDeviceConnectionEvent(string);
        } catch (JSONException e2) {
            throw new RuntimeException("An error occurred while communicating with the scanner service.", e2);
        }
    }
}
