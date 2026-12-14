package com.amazon.identity.auth.device;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class zd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f3063a = new ByteArrayOutputStream();

    public final Document a() {
        try {
            return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(this.f3063a.toByteArray()));
        } catch (IOException e2) {
            o7.a("XMLParser", "Could not parse xml because of an IOException: " + e2.getMessage());
            return null;
        } catch (ParserConfigurationException e3) {
            o7.a("XMLParser", "Could not parse xml because of parser configuration issue: " + e3.getMessage());
            return null;
        } catch (SAXException e4) {
            String message = e4.getMessage();
            o7.a("XMLParser", "Could not parse xml because it was invalid: " + message, "RegistrationError:SAXException");
            if (!message.contains("Unexpected end of document")) {
                return null;
            }
            t7.a("RegistrationError:SAXException:UnexpectedEndOfDocument");
            return null;
        }
    }

    public final void a(byte[] bArr, long j2) {
        this.f3063a.write(bArr, 0, (int) j2);
    }
}
