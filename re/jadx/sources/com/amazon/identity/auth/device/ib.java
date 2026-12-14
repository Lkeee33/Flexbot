package com.amazon.identity.auth.device;

import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.identity.kcpsdk.common.ParseError;
import com.amazon.identity.kcpsdk.common.WebResponseParser;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ib extends WebResponseParser<hb> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zd f1925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private hb f1926g;

    public ib() {
        super("com.amazon.identity.kcpsdk.auth.RenameDeviceResponseParser");
        this.f1925f = new zd();
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final void a(byte[] bArr, long j2) {
        this.f1925f.a(bArr, j2);
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final hb c() {
        return this.f1926g;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final void e() {
        hb hbVar;
        int iIntValue;
        MAPError mAPError;
        String errorMessage;
        Document documentA = this.f1925f.a();
        if (documentA == null) {
            a(ParseError.ParseErrorMalformedBody);
            return;
        }
        Element documentElement = documentA.getDocumentElement();
        if (documentElement == null || !documentElement.getTagName().equals("response")) {
            hbVar = null;
        } else {
            Element elementA = ae.a(documentElement, "error_code");
            Element elementA2 = ae.a(documentElement, "text");
            String strA = ae.a(elementA);
            String strA2 = ae.a(elementA2);
            if (strA == null) {
                hbVar = null;
            } else {
                Integer numA = gc.a(strA);
                if (numA == null) {
                    hbVar = new hb(MAPError.CommonError.INVALID_RESPONSE, "Received a null response from the server", 7, "No response code found.");
                } else {
                    int iIntValue2 = numA.intValue();
                    if (iIntValue2 == 0) {
                        iIntValue = numA.intValue();
                        mAPError = null;
                        errorMessage = null;
                    } else if (iIntValue2 == 2) {
                        mAPError = MAPError.CommonError.BAD_REQUEST;
                        errorMessage = mAPError.getErrorMessage();
                        iIntValue = 3;
                    } else if (iIntValue2 != 4) {
                        mAPError = MAPError.CommonError.INVALID_RESPONSE;
                        errorMessage = mAPError.getErrorMessage();
                        iIntValue = 7;
                    } else {
                        mAPError = MAPError.AccountError.DUPLICATE_DEVICE_NAME;
                        errorMessage = mAPError.getErrorMessage();
                        iIntValue = 5;
                    }
                    hbVar = new hb(mAPError, errorMessage, iIntValue, strA2);
                }
            }
        }
        if (hbVar == null) {
            hbVar = new hb(MAPError.CommonError.INVALID_RESPONSE, "Received a null response from the server", 7, null);
        }
        this.f1926g = hbVar;
    }
}
