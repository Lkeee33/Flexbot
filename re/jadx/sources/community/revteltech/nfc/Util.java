package community.revteltech.nfc;

import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes19.dex */
public class Util {
    static final String TAG = "NfcPlugin";
    protected static final char[] hexArray = "0123456789ABCDEF".toCharArray();

    public static JSONArray byteArrayToJSON(byte[] bArr) {
        JSONArray jSONArray = new JSONArray();
        for (byte b2 : bArr) {
            jSONArray.put(b2 & 255);
        }
        return jSONArray;
    }

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b2 = bArr[i2];
            int i3 = i2 * 2;
            char[] cArr2 = hexArray;
            cArr[i3] = cArr2[(b2 & 255) >>> 4];
            cArr[i3 + 1] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public static JSONArray messageToJSON(NdefMessage ndefMessage) {
        if (ndefMessage == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (NdefRecord ndefRecord : ndefMessage.getRecords()) {
            arrayList.add(recordToJSON(ndefRecord));
        }
        return new JSONArray((Collection<?>) arrayList);
    }

    public static JSONObject ndefToJSON(Ndef ndef) {
        JSONObject jSONObject = new JSONObject();
        if (ndef != null) {
            try {
                Tag tag = ndef.getTag();
                if (tag != null) {
                    jSONObject.put("id", bytesToHex(tag.getId()));
                    jSONObject.put("techTypes", new JSONArray((Collection<?>) Arrays.asList(tag.getTechList())));
                }
                jSONObject.put("type", translateType(ndef.getType()));
                jSONObject.put("maxSize", ndef.getMaxSize());
                jSONObject.put("isWritable", ndef.isWritable());
                jSONObject.put("ndefMessage", messageToJSON(ndef.getCachedNdefMessage()));
                try {
                    try {
                        jSONObject.put("canMakeReadOnly", ndef.canMakeReadOnly());
                    } catch (SecurityException e2) {
                        Log.e(TAG, "Failed due to out of date tag", e2);
                        jSONObject.put("canMakeReadOnly", JSONObject.NULL);
                    }
                } catch (NullPointerException unused) {
                    jSONObject.put("canMakeReadOnly", JSONObject.NULL);
                }
            } catch (JSONException e3) {
                Log.e(TAG, "Failed to convert ndef into json: " + ndef, e3);
            }
        }
        return jSONObject;
    }

    public static JSONObject recordToJSON(NdefRecord ndefRecord) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tnf", (int) ndefRecord.getTnf());
            jSONObject.put("type", byteArrayToJSON(ndefRecord.getType()));
            jSONObject.put("id", bytesToHex(ndefRecord.getId()));
            jSONObject.put("payload", byteArrayToJSON(ndefRecord.getPayload()));
            return jSONObject;
        } catch (JSONException e2) {
            Log.e(TAG, "Failed to convert ndef record into json: " + ndefRecord, e2);
            return jSONObject;
        }
    }

    public static JSONObject tagToJSON(Tag tag) {
        JSONObject jSONObject = new JSONObject();
        if (tag != null) {
            try {
                jSONObject.put("id", bytesToHex(tag.getId()));
                jSONObject.put("techTypes", new JSONArray((Collection<?>) Arrays.asList(tag.getTechList())));
                return jSONObject;
            } catch (JSONException e2) {
                Log.e(TAG, "Failed to convert tag into json: " + tag, e2);
            }
        }
        return jSONObject;
    }

    public static String translateType(String str) {
        str.getClass();
        switch (str) {
            case "org.nfcforum.ndef.type1":
                return "NFC Forum Type 1";
            case "org.nfcforum.ndef.type2":
                return "NFC Forum Type 2";
            case "org.nfcforum.ndef.type3":
                return "NFC Forum Type 3";
            case "org.nfcforum.ndef.type4":
                return "NFC Forum Type 4";
            default:
                return str;
        }
    }
}
