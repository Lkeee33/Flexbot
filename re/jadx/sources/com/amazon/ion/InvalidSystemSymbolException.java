package com.amazon.ion;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes24.dex */
public class InvalidSystemSymbolException extends IonException {
    private static final long serialVersionUID = 2206499395645594047L;
    private String myBadSymbol;

    public InvalidSystemSymbolException(String str) {
        super(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Invalid system symbol '", str, "'"));
        this.myBadSymbol = str;
    }

    public String getBadSymbol() {
        return this.myBadSymbol;
    }
}
