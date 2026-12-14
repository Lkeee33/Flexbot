package org.ejbca.cvc;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import java.math.BigInteger;
import org.ejbca.cvc.util.StringConverter;

/* JADX INFO: loaded from: classes21.dex */
public final class ByteField extends AbstractDataField {
    private static final long serialVersionUID = 1;
    public final byte[] data;
    public boolean showBitLength;

    public ByteField(CVCTagEnum cVCTagEnum, byte[] bArr, boolean z2) {
        super(cVCTagEnum);
        this.data = bArr;
        this.showBitLength = z2;
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public final byte[] getEncoded() {
        return this.data;
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public final String valueAsText() {
        String strM;
        boolean z2 = this.showBitLength;
        byte[] bArr = this.data;
        if (z2) {
            strM = Transition$$ExternalSyntheticLambda2.m(bArr != null ? new BigInteger(1, bArr).bitLength() : 0, "[", "]  ");
        } else {
            strM = "";
        }
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(strM);
        sbM.append(StringConverter.byteToHex(bArr));
        return sbM.toString();
    }
}
