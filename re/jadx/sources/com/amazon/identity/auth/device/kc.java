package com.amazon.identity.auth.device;

import android.content.res.XmlResourceParser;
import com.amazon.identity.auth.accounts.InvalidSubAuthenticatorDefinitionException;
import com.amazon.identity.auth.device.utils.AccountConstants;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class kc {

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private XmlResourceParser f2047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f2048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2049c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2050d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f2051e;

        private a() {
            this.f2048b = new ArrayList();
        }

        public /* synthetic */ a(int i2) {
            this();
        }

        private void a() throws XmlPullParserException, IOException, InvalidSubAuthenticatorDefinitionException {
            a(0);
            a(2);
            if (!this.f2047a.getName().equals(AccountConstants.SUB_AUTHENTICATOR_ATTRIBUTES_NAME)) {
                throw new InvalidSubAuthenticatorDefinitionException();
            }
            if (!this.f2047a.getAttributeValue(null, AccountConstants.SUB_AUTHENTICATOR_ACCOUNT_TYPE_ATTRIBUTE).equals(AccountConstants.AMAZON_ACCOUNT_TYPE)) {
                throw new InvalidSubAuthenticatorDefinitionException();
            }
            String attributeValue = this.f2047a.getAttributeValue(null, "type");
            if (attributeValue == null || !attributeValue.equals("DMS")) {
                a(2);
                if (!this.f2047a.getName().equals(AccountConstants.SUB_AUTHENTICATOR_TOKEN_TYPES_NAME)) {
                    throw new InvalidSubAuthenticatorDefinitionException();
                }
                while (this.f2047a.nextTag() != 3) {
                    if (!this.f2047a.getName().equals(AccountConstants.SUB_AUTHENTICATOR_TOKEN_TYPE_NAME)) {
                        throw new InvalidSubAuthenticatorDefinitionException();
                    }
                    String attributeValue2 = this.f2047a.getAttributeValue(null, "name");
                    a(3);
                    this.f2048b.add(attributeValue2);
                }
                if (!this.f2047a.getName().equals(AccountConstants.SUB_AUTHENTICATOR_TOKEN_TYPES_NAME)) {
                    throw new InvalidSubAuthenticatorDefinitionException();
                }
            } else {
                this.f2049c = true;
                while (this.f2047a.next() != 3) {
                    String name = this.f2047a.getName();
                    a(4);
                    if (name.equals(AccountConstants.SUB_AUTHENTICATOR_DEVICE_TYPE_NAME)) {
                        this.f2051e = this.f2047a.getText();
                    } else {
                        if (!name.equals(AccountConstants.SUB_AUTHENTICATOR_MULTIPLE_ACCOUNT_AWARE)) {
                            throw new InvalidSubAuthenticatorDefinitionException();
                        }
                        String text = this.f2047a.getText();
                        this.f2050d = "true".equalsIgnoreCase(text) || "yes".equalsIgnoreCase(text) || "1".equalsIgnoreCase(text);
                    }
                    a(3);
                }
            }
            if (!this.f2047a.getName().equals(AccountConstants.SUB_AUTHENTICATOR_ATTRIBUTES_NAME)) {
                a(3);
            }
            a(1);
        }

        private void a(int i2) throws XmlPullParserException, IOException, InvalidSubAuthenticatorDefinitionException {
            if (((i2 == 2 || i2 == 3) ? this.f2047a.nextTag() : this.f2047a.next()) != i2) {
                throw new InvalidSubAuthenticatorDefinitionException();
            }
        }

        public final jc a(String str, String str2, XmlResourceParser xmlResourceParser) throws InvalidSubAuthenticatorDefinitionException {
            this.f2047a = xmlResourceParser;
            try {
                a();
                return this.f2049c ? jc.a(str, str2, this.f2051e, this.f2050d) : jc.a(str, str2, this.f2048b);
            } catch (IOException e2) {
                throw new InvalidSubAuthenticatorDefinitionException(e2);
            } catch (XmlPullParserException e3) {
                throw new InvalidSubAuthenticatorDefinitionException(e3);
            }
        }
    }
}
