package com.amazon.ion.impl;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.ion.SymbolToken;
import com.amazon.ion.UnknownSymbolException;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes24.dex */
public final class SymbolTokenImpl implements _Private_SymbolToken {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final int mySid;
    private final String myText;

    public SymbolTokenImpl(int i2) {
        this.myText = null;
        this.mySid = i2;
    }

    public SymbolTokenImpl(String str, int i2) {
        this.myText = str;
        this.mySid = i2;
    }

    @Override // com.amazon.ion.SymbolToken
    public String assumeText() {
        String str = this.myText;
        if (str != null) {
            return str;
        }
        throw new UnknownSymbolException(this.mySid);
    }

    @Override // com.amazon.ion.impl._Private_SymbolToken
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof SymbolToken)) {
            SymbolToken symbolToken = (SymbolToken) obj;
            if (getText() != null && symbolToken.getText() != null) {
                return getText().equals(symbolToken.getText());
            }
            if (getText() == symbolToken.getText()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amazon.ion.SymbolToken
    public int getSid() {
        return this.mySid;
    }

    @Override // com.amazon.ion.SymbolToken
    public String getText() {
        return this.myText;
    }

    @Override // com.amazon.ion.impl._Private_SymbolToken
    public int hashCode() {
        if (getText() != null) {
            return getText().hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SymbolToken::{text:");
        sb.append(this.myText);
        sb.append(",id:");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.mySid, sb);
    }
}
