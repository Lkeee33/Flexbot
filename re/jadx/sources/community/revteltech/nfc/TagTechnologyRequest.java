package community.revteltech.nfc;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.nfc.tech.MifareClassic;
import android.nfc.tech.MifareUltralight;
import android.nfc.tech.Ndef;
import android.nfc.tech.NdefFormatable;
import android.nfc.tech.NfcA;
import android.nfc.tech.NfcB;
import android.nfc.tech.NfcF;
import android.nfc.tech.NfcV;
import android.nfc.tech.TagTechnology;
import com.facebook.react.bridge.Callback;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes19.dex */
public final class TagTechnologyRequest {
    static String LOG_TAG = "NfcManager-tech";
    public Callback mJsCallback;
    public Tag mTag;
    public TagTechnology mTech;
    public String mTechType;
    public final ArrayList<Object> mTechTypes;

    public TagTechnologyRequest(ArrayList<Object> arrayList, Callback callback) {
        this.mTechTypes = arrayList;
        this.mJsCallback = callback;
    }

    public final boolean connect(Tag tag) {
        if (tag == null) {
            return false;
        }
        this.mTag = tag;
        int i2 = 0;
        while (true) {
            ArrayList<Object> arrayList = this.mTechTypes;
            if (i2 >= arrayList.size()) {
                this.mTech = null;
                this.mTechType = null;
                return false;
            }
            String str = (String) arrayList.get(i2);
            str.getClass();
            switch (str) {
                case "IsoDep":
                    this.mTech = IsoDep.get(tag);
                    break;
                case "NdefFormatable":
                    this.mTech = NdefFormatable.get(tag);
                    break;
                case "Ndef":
                    this.mTech = Ndef.get(tag);
                    break;
                case "NfcA":
                    this.mTech = NfcA.get(tag);
                    break;
                case "NfcB":
                    this.mTech = NfcB.get(tag);
                    break;
                case "NfcF":
                    this.mTech = NfcF.get(tag);
                    break;
                case "NfcV":
                    this.mTech = NfcV.get(tag);
                    break;
                case "MifareUltralight":
                    this.mTech = MifareUltralight.get(tag);
                    break;
                case "MifareClassic":
                    this.mTech = MifareClassic.get(tag);
                    break;
            }
            if (this.mTech != null) {
                try {
                    this.mTech.connect();
                    this.mTechType = str;
                    return true;
                } catch (Exception unused) {
                    continue;
                }
            }
            i2++;
        }
    }

    public final void invokePendingCallback(String str) {
        Callback callback = this.mJsCallback;
        if (callback != null) {
            callback.invoke(null, str);
            this.mJsCallback = null;
        }
    }
}
