package com.amazon.identity.auth.device;

import com.amazon.identity.kcpsdk.common.FIRSErrorType;
import java.util.HashMap;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap f2251a;

    static {
        HashMap map = new HashMap();
        f2251a = map;
        map.put("403", "BlockListedDevice");
    }

    public static p5 a(Document document) {
        Element elementA;
        String strA;
        Element documentElement = document.getDocumentElement();
        String str = null;
        if (documentElement == null || !documentElement.getTagName().equals("error")) {
            return null;
        }
        FIRSErrorType fIRSErrorType = FIRSErrorType.FIRSErrorTypeCustomerNotFound;
        if (ae.c(documentElement, fIRSErrorType.getErrorCode())) {
            Element documentElement2 = document.getDocumentElement();
            if (documentElement2 != null && documentElement2.getTagName().equals("error") && ae.c(documentElement2, fIRSErrorType.getErrorCode()) && (elementA = ae.a(documentElement2, "error_code")) != null && (strA = ae.a(elementA)) != null) {
                str = (String) f2251a.get(strA);
            }
        } else {
            fIRSErrorType = FIRSErrorType.FIRSErrorTypeDeviceAlreadyRegistered;
            if (!ae.c(documentElement, fIRSErrorType.getErrorCode())) {
                fIRSErrorType = FIRSErrorType.FIRSErrorTypeDuplicateAccountName;
                if (!ae.c(documentElement, fIRSErrorType.getErrorCode())) {
                    fIRSErrorType = FIRSErrorType.FIRSErrorTypeInternalError;
                    if (!ae.c(documentElement, fIRSErrorType.getErrorCode())) {
                        fIRSErrorType = FIRSErrorType.FIRSErrorTypeInvalidAccountFound;
                        if (!ae.c(documentElement, fIRSErrorType.getErrorCode())) {
                            fIRSErrorType = FIRSErrorType.FIRSErrorTypeUnrecognized;
                        }
                    }
                }
            }
        }
        o7.d("FIRSErrorParser", "FIRSError type=" + fIRSErrorType + " errorReason = " + str);
        return new p5(fIRSErrorType, str);
    }
}
