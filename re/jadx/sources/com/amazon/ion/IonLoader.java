package com.amazon.ion;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes24.dex */
public interface IonLoader {
    IonCatalog getCatalog();

    IonSystem getSystem();

    IonDatagram load(IonReader ionReader) throws IonException;

    IonDatagram load(File file) throws IOException, IonException;

    @Deprecated
    IonDatagram load(InputStream inputStream) throws IOException, IonException;

    IonDatagram load(Reader reader) throws IOException, IonException;

    IonDatagram load(String str) throws IonException;

    IonDatagram load(byte[] bArr) throws IonException;
}
