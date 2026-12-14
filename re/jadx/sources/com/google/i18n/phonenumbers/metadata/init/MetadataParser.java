package com.google.i18n.phonenumbers.metadata.init;

import com.google.i18n.phonenumbers.Phonemetadata$PhoneMetadataCollection;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes15.dex */
public final class MetadataParser {
    private static final Logger logger = Logger.getLogger(MetadataParser.class.getName());
    public final boolean strictMode;

    public MetadataParser(boolean z2) {
        this.strictMode = z2;
    }

    public static MetadataParser newLenientParser() {
        return new MetadataParser(false);
    }

    public static MetadataParser newStrictParser() {
        return new MetadataParser(true);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final List parse(InputStream inputStream) throws Throwable {
        Throwable th;
        IOException e2;
        if (inputStream == null) {
            if (this.strictMode) {
                throw new IllegalArgumentException("Source cannot be null");
            }
            return Collections.EMPTY_LIST;
        }
        InputStream inputStream2 = null;
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);
                try {
                    Phonemetadata$PhoneMetadataCollection phonemetadata$PhoneMetadataCollection = new Phonemetadata$PhoneMetadataCollection();
                    phonemetadata$PhoneMetadataCollection.readExternal(objectInputStream);
                    if (phonemetadata$PhoneMetadataCollection.metadata_.isEmpty()) {
                        throw new IllegalStateException("Empty metadata");
                    }
                    ArrayList arrayList = phonemetadata$PhoneMetadataCollection.metadata_;
                    try {
                        objectInputStream.close();
                        return arrayList;
                    } catch (IOException e3) {
                        logger.log(Level.WARNING, "Error closing input stream (ignored)", (Throwable) e3);
                        return arrayList;
                    }
                } catch (IOException e4) {
                    e2 = e4;
                    throw new IllegalStateException("Unable to parse metadata file", e2);
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        inputStream2.close();
                    } catch (IOException e5) {
                        logger.log(Level.WARNING, "Error closing input stream (ignored)", (Throwable) e5);
                    }
                } else {
                    try {
                        inputStream.close();
                    } catch (IOException e6) {
                        logger.log(Level.WARNING, "Error closing input stream (ignored)", (Throwable) e6);
                    }
                }
                throw th;
            }
        } catch (IOException e7) {
            e2 = e7;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                inputStream2.close();
            } else {
                inputStream.close();
            }
            throw th;
        }
    }
}
