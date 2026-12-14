package com.honeywell.aidc;

import android.graphics.Point;
import java.util.ArrayList;
import java.util.EventObject;

/* JADX INFO: loaded from: classes15.dex */
public final class BarcodeReadEvent extends EventObject {
    private static final int NUM_CORNERS = 4;
    private static final long serialVersionUID = 1;
    public final String mData;

    public BarcodeReadEvent(Object obj, String str, String str2, String str3, String str4, String str5, String str6) {
        super(obj);
        DebugLog.d("Enter constructor");
        DebugLog.d("data = " + str);
        DebugLog.d("charset = " + str2);
        DebugLog.d("codeid = " + str3);
        DebugLog.d("aimid = " + str4);
        DebugLog.d("timestamp = " + str5);
        this.mData = str;
        if (str6 != null) {
            String[] strArrSplit = str6.split(";");
            if (strArrSplit.length == 4) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < 4; i2++) {
                    String[] strArrSplit2 = strArrSplit[i2].split(",");
                    if (strArrSplit2.length == 2) {
                        try {
                            arrayList.add(new Point(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1])));
                        } catch (NumberFormatException unused) {
                            DebugLog.d("Could Not Parse Barcode Bounds " + strArrSplit2[0] + "," + strArrSplit2[1]);
                        }
                    }
                }
                arrayList.size();
            }
        }
        DebugLog.d("Exit constructor");
    }
}
