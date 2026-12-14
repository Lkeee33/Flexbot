package com.amazon.identity.auth.device;

import android.text.TextUtils;
import com.amazon.identity.kcpsdk.auth.ParseErrorException;
import com.amazon.identity.kcpsdk.auth.RegisterDeviceErrorType;
import com.amazon.identity.kcpsdk.common.FIRSErrorType;
import com.amazon.identity.kcpsdk.common.KindleWebserviceErrorType;
import com.amazon.identity.kcpsdk.common.ParseError;
import com.amazon.identity.kcpsdk.common.WebResponseParser;
import com.amazonaws.services.s3.internal.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class ua extends WebResponseParser<sa> implements j1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zd f2844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v3 f2845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private sa f2846h;

    /* JADX INFO: compiled from: DCP */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2848b;

        static {
            int[] iArr = new int[KindleWebserviceErrorType.values().length];
            f2848b = iArr;
            try {
                iArr[KindleWebserviceErrorType.KindleWebserviceErrorTypeDeviceAlreadyRegistered.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2848b[KindleWebserviceErrorType.KindleWebserviceErrorTypeDuplicateDeviceName.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2848b[KindleWebserviceErrorType.KindleWebserviceErrorTypeInternalError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[FIRSErrorType.values().length];
            f2847a = iArr2;
            try {
                iArr2[FIRSErrorType.FIRSErrorTypeCustomerNotFound.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2847a[FIRSErrorType.FIRSErrorTypeDeviceAlreadyRegistered.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2847a[FIRSErrorType.FIRSErrorTypeDuplicateAccountName.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2847a[FIRSErrorType.FIRSErrorTypeInternalError.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2847a[FIRSErrorType.FIRSErrorTypeInvalidAccountFound.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public ua() {
        super("com.amazon.identity.kcpsdk.auth.RegisterDeviceResponseParser");
        this.f2844f = new zd();
        this.f2845g = new v3();
        this.f2846h = null;
    }

    private static void a(Document document) {
        try {
            DOMSource dOMSource = new DOMSource(document);
            StringWriter stringWriter = new StringWriter();
            TransformerFactory.newInstance().newTransformer().transform(dOMSource, new StreamResult(stringWriter));
            String string = stringWriter.toString();
            o7.b("RegisterDeviceResponseParser");
            o7.a(string, new Object[0]);
        } catch (TransformerException unused) {
            o7.a("RegisterDeviceResponseParser", "Cannot parse XML.");
        } catch (Exception unused2) {
            o7.a("RegisterDeviceResponseParser", "Cannot parse XML.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x02f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x010d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0119  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124 A[LOOP:0: B:27:0x0113->B:31:0x0124, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x012e A[EDGE_INSN: B:33:0x012e->B:34:0x012f BREAK  A[LOOP:0: B:27:0x0113->B:31:0x0124]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0146  */
    /* JADX WARN: Code duplicated, block: B:51:0x0171  */
    /* JADX WARN: Code duplicated, block: B:52:0x0177  */
    /* JADX WARN: Code duplicated, block: B:55:0x0183  */
    /* JADX WARN: Code duplicated, block: B:57:0x0190  */
    /* JADX WARN: Code duplicated, block: B:59:0x0198  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01df  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x0229 A[LOOP:4: B:79:0x0223->B:81:0x0229, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x0266  */
    /* JADX WARN: Code duplicated, block: B:86:0x026f  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x02fe  */
    private sa b(Document document) {
        sa saVar;
        o6 o6Var;
        String strA;
        KindleWebserviceErrorType kindleWebserviceErrorType;
        HashMap map;
        Element element;
        Element element2;
        Element element3;
        String strA2;
        String strA3;
        String strA4;
        String strA5;
        String strA6;
        String strA7;
        String nodeValue;
        String str;
        Element elementA;
        HashMap map2;
        LinkedList<p2> linkedList;
        NodeList childNodes;
        int i2;
        Element element4;
        Element element5;
        Node nodeItem;
        Element element6;
        String attribute;
        Map map3;
        NodeList childNodes2;
        int i3;
        Node nodeItem2;
        Element element7;
        String strA8;
        ArrayList arrayList;
        NodeList childNodes3;
        int i4;
        Node nodeItem3;
        j9 j9VarA;
        NodeList childNodes4;
        int i5;
        Node nodeItem4;
        Element documentElement = document.getDocumentElement();
        if (documentElement == null || !documentElement.getTagName().equals("response")) {
            saVar = null;
        } else {
            String strA9 = ae.a(ae.b(documentElement, "serverTime"));
            if (strA9 != null) {
                saVar = new sa(strA9);
            } else {
                Element elementB = ae.b(documentElement, "adp_token");
                Element elementB2 = ae.b(documentElement, "device_private_key");
                Element elementA2 = ae.a(documentElement, "name");
                Element elementA3 = ae.a(documentElement, "given_name");
                Element elementA4 = ae.a(documentElement, "user_device_name");
                Element elementA5 = ae.a(documentElement, "alias");
                Element elementA6 = ae.a(documentElement, "kindle_email_address");
                Element elementA7 = ae.a(documentElement, "cookies");
                Element elementB3 = ae.b(documentElement, "store_authentication_cookie");
                Element elementA8 = ae.a(documentElement, "user_directed_id");
                Element elementA9 = ae.a(documentElement, "account_pool");
                Element elementA10 = ae.a(documentElement, "home_region");
                Element elementA11 = ae.a(documentElement, "country_of_residence");
                Element elementA12 = ae.a(elementA11, "source_of_cor");
                Element elementA13 = ae.a(documentElement, "preferred_marketplace");
                Element elementA14 = ae.a(documentElement, "identityTokenResponse");
                Element elementA15 = ae.a(documentElement, "device_info");
                if (elementA15 == null) {
                    element = elementA10;
                    element2 = elementA11;
                    element3 = elementB;
                } else {
                    map = new HashMap();
                    element = elementA10;
                    NodeList childNodes5 = elementA15.getChildNodes();
                    element2 = elementA11;
                    element3 = elementB;
                    int i6 = 0;
                    while (i6 < childNodes5.getLength()) {
                        Element element8 = (Element) childNodes5.item(i6);
                        NodeList nodeList = childNodes5;
                        if (element8 != null) {
                            map.put(element8.getTagName(), ae.a(element8));
                        }
                        i6++;
                        childNodes5 = nodeList;
                    }
                    if (map.isEmpty()) {
                    }
                    strA2 = ae.a(element3);
                    strA3 = ae.a(elementB2);
                    strA4 = ae.a(elementA2);
                    String strA10 = ae.a(elementA3);
                    strA5 = ae.a(elementA4);
                    strA6 = ae.a(elementA5);
                    strA7 = ae.a(elementA6);
                    String strA11 = ae.a(elementA8);
                    String strA12 = ae.a(elementA9);
                    String strA13 = ae.a(element);
                    if (element2 == null) {
                        nodeValue = null;
                        break;
                    }
                    childNodes4 = element2.getChildNodes();
                    i5 = 0;
                    while (true) {
                        if (i5 < childNodes4.getLength()) {
                            nodeValue = null;
                            break;
                        }
                        nodeItem4 = childNodes4.item(i5);
                        if (nodeItem4.getNodeType() != 3) {
                            nodeValue = ((Text) nodeItem4).getNodeValue();
                            break;
                        }
                        i5++;
                    }
                    String strA14 = ae.a(elementA12);
                    String strA15 = ae.a(elementA13);
                    if (strA7 == null && !strA7.equals("")) {
                        str = strA7;
                    } else if (strA6 != null || strA6.equals("")) {
                        str = null;
                    } else {
                        strA7 = strA6.concat("@kindle.com");
                        str = strA7;
                    }
                    if (strA3 != null && strA4 == null && strA5 == null && strA2 == null) {
                        saVar = null;
                    } else {
                        elementA = ae.a(documentElement, "deviceCredentials");
                        map2 = new HashMap();
                        linkedList = new LinkedList();
                        if (elementA == null) {
                            element4 = elementA7;
                            element5 = elementB3;
                        } else {
                            childNodes = elementA.getChildNodes();
                            i2 = 0;
                            while (i2 < childNodes.getLength()) {
                                nodeItem = childNodes.item(i2);
                                NodeList nodeList2 = childNodes;
                                if (nodeItem.getNodeType() != 1) {
                                    element6 = (Element) nodeItem;
                                    if (!element6.hasAttribute("deviceType")) {
                                        attribute = element6.getAttribute("deviceType");
                                        if (map2.containsKey(attribute)) {
                                            map3 = (Map) map2.get(attribute);
                                        } else {
                                            map3 = new HashMap();
                                            map2.put(attribute, map3);
                                        }
                                        childNodes2 = nodeItem.getChildNodes();
                                        i3 = 0;
                                        while (i3 < childNodes2.getLength()) {
                                            nodeItem2 = childNodes2.item(i3);
                                            int i7 = i3;
                                            if (nodeItem2.getNodeType() != 1) {
                                                element7 = (Element) nodeItem2;
                                                if (element7.hasAttribute("refDeviceType")) {
                                                    linkedList.add(new p2(attribute, nodeItem2.getNodeName(), element7.getAttribute("refDeviceType")));
                                                } else {
                                                    map3.put(nodeItem2.getNodeName(), ae.a(element7));
                                                }
                                            }
                                            i3 = i7 + 1;
                                            elementB3 = elementB3;
                                        }
                                    }
                                }
                                i2++;
                                childNodes = nodeList2;
                                elementA7 = elementA7;
                                elementB3 = elementB3;
                            }
                            element4 = elementA7;
                            element5 = elementB3;
                            for (p2 p2Var : linkedList) {
                                ((Map) map2.get(p2Var.b())).put(p2Var.a(), (String) ((Map) map2.get(p2Var.c())).get(p2Var.a()));
                            }
                        }
                        saVar = new sa(strA2, strA5, strA3, strA4, strA10, str);
                        strA8 = ae.a(elementA14);
                        if (!TextUtils.isEmpty(strA8)) {
                            o7.b("RegisterDeviceResponseParser");
                            j9VarA = j9.a(strA8);
                            if (j9VarA != null) {
                                saVar.a(j9VarA.c());
                                saVar.a(j9VarA.a());
                                saVar.i(j9VarA.d());
                                saVar.a(j9VarA.b());
                            }
                        }
                        saVar.k(ae.a(element5));
                        saVar.f(strA11);
                        saVar.b(strA12);
                        saVar.d(strA13);
                        saVar.c(nodeValue);
                        saVar.j(strA14);
                        saVar.h(strA15);
                        saVar.b(map);
                        this.f2845g.getClass();
                        arrayList = new ArrayList();
                        if (element4 != null) {
                            childNodes3 = element4.getChildNodes();
                            for (i4 = 0; i4 < childNodes3.getLength(); i4++) {
                                nodeItem3 = childNodes3.item(i4);
                                if (nodeItem3.getNodeType() != 1) {
                                    Element element9 = (Element) nodeItem3;
                                    Element elementA16 = ae.a(element9, Constants.URL_ENCODING);
                                    Element elementA17 = ae.a(element9, "value");
                                    String strA16 = ae.a(elementA16);
                                    String strA17 = ae.a(elementA17);
                                    r3 r3Var = new r3();
                                    r3Var.a(strA16);
                                    r3Var.b(strA17);
                                    arrayList.add(r3Var);
                                }
                            }
                        }
                        saVar.a(arrayList);
                        saVar.a(map2);
                    }
                }
                map = null;
                strA2 = ae.a(element3);
                strA3 = ae.a(elementB2);
                strA4 = ae.a(elementA2);
                String strA18 = ae.a(elementA3);
                strA5 = ae.a(elementA4);
                strA6 = ae.a(elementA5);
                strA7 = ae.a(elementA6);
                String strA19 = ae.a(elementA8);
                String strA110 = ae.a(elementA9);
                String strA111 = ae.a(element);
                if (element2 == null) {
                    nodeValue = null;
                    break;
                }
                childNodes4 = element2.getChildNodes();
                i5 = 0;
                while (true) {
                    if (i5 < childNodes4.getLength()) {
                        nodeValue = null;
                        break;
                    }
                    nodeItem4 = childNodes4.item(i5);
                    if (nodeItem4.getNodeType() != 3) {
                        nodeValue = ((Text) nodeItem4).getNodeValue();
                        break;
                    }
                    i5++;
                }
                String strA112 = ae.a(elementA12);
                String strA113 = ae.a(elementA13);
                if (strA7 == null) {
                    if (strA6 != null) {
                    }
                    str = null;
                } else {
                    if (strA6 != null) {
                    }
                    str = null;
                }
                if (strA3 != null) {
                }
                elementA = ae.a(documentElement, "deviceCredentials");
                map2 = new HashMap();
                linkedList = new LinkedList();
                if (elementA == null) {
                    element4 = elementA7;
                    element5 = elementB3;
                } else {
                    childNodes = elementA.getChildNodes();
                    i2 = 0;
                    while (i2 < childNodes.getLength()) {
                        nodeItem = childNodes.item(i2);
                        NodeList nodeList3 = childNodes;
                        if (nodeItem.getNodeType() != 1) {
                            element6 = (Element) nodeItem;
                            if (!element6.hasAttribute("deviceType")) {
                                attribute = element6.getAttribute("deviceType");
                                if (map2.containsKey(attribute)) {
                                    map3 = new HashMap();
                                    map2.put(attribute, map3);
                                } else {
                                    map3 = (Map) map2.get(attribute);
                                }
                                childNodes2 = nodeItem.getChildNodes();
                                i3 = 0;
                                while (i3 < childNodes2.getLength()) {
                                    nodeItem2 = childNodes2.item(i3);
                                    int i8 = i3;
                                    if (nodeItem2.getNodeType() != 1) {
                                        element7 = (Element) nodeItem2;
                                        if (element7.hasAttribute("refDeviceType")) {
                                            linkedList.add(new p2(attribute, nodeItem2.getNodeName(), element7.getAttribute("refDeviceType")));
                                        } else {
                                            map3.put(nodeItem2.getNodeName(), ae.a(element7));
                                        }
                                    }
                                    i3 = i8 + 1;
                                    elementB3 = elementB3;
                                }
                            }
                        }
                        i2++;
                        childNodes = nodeList3;
                        elementA7 = elementA7;
                        elementB3 = elementB3;
                    }
                    element4 = elementA7;
                    element5 = elementB3;
                    while (r0.hasNext()) {
                        ((Map) map2.get(p2Var.b())).put(p2Var.a(), (String) ((Map) map2.get(p2Var.c())).get(p2Var.a()));
                    }
                }
                saVar = new sa(strA2, strA5, strA3, strA4, strA18, str);
                strA8 = ae.a(elementA14);
                if (!TextUtils.isEmpty(strA8)) {
                    o7.b("RegisterDeviceResponseParser");
                    j9VarA = j9.a(strA8);
                    if (j9VarA != null) {
                        saVar.a(j9VarA.c());
                        saVar.a(j9VarA.a());
                        saVar.i(j9VarA.d());
                        saVar.a(j9VarA.b());
                    }
                }
                saVar.k(ae.a(element5));
                saVar.f(strA19);
                saVar.b(strA110);
                saVar.d(strA111);
                saVar.c(nodeValue);
                saVar.j(strA112);
                saVar.h(strA113);
                saVar.b(map);
                this.f2845g.getClass();
                arrayList = new ArrayList();
                if (element4 != null) {
                    childNodes3 = element4.getChildNodes();
                    while (i4 < childNodes3.getLength()) {
                        nodeItem3 = childNodes3.item(i4);
                        if (nodeItem3.getNodeType() != 1) {
                            Element element10 = (Element) nodeItem3;
                            Element elementA18 = ae.a(element10, Constants.URL_ENCODING);
                            Element elementA19 = ae.a(element10, "value");
                            String strA114 = ae.a(elementA18);
                            String strA115 = ae.a(elementA19);
                            r3 r3Var2 = new r3();
                            r3Var2.a(strA114);
                            r3Var2.b(strA115);
                            arrayList.add(r3Var2);
                        }
                    }
                }
                saVar.a(arrayList);
                saVar.a(map2);
            }
        }
        if (saVar != null) {
            return saVar;
        }
        RegisterDeviceErrorType registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeUnrecognized;
        p5 p5VarA = q5.a(document);
        Element documentElement2 = document.getDocumentElement();
        if (documentElement2 == null || !documentElement2.getTagName().equals("KindleWebServicesError")) {
            o6Var = null;
        } else {
            if (ae.c(documentElement2, "FileNotFoundError")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeFileNotFound;
            } else if (ae.c(documentElement2, "DeviceAlreadyRegistered")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeDeviceAlreadyRegistered;
            } else if (ae.c(documentElement2, "CredentialsRequired")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeCredentialsRequired;
            } else if (ae.c(documentElement2, "InvalidAsin")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeInvalidAsin;
            } else if (ae.c(documentElement2, "InvalidOrder")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeInvalidOrder;
            } else if (ae.c(documentElement2, "InsufficientFunds")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeInsufficientFunds;
            } else if (ae.c(documentElement2, "UnknownError")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeUnknownError;
            } else if (ae.c(documentElement2, "UnBuyError")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeUnbuyError;
            } else if (ae.c(documentElement2, "DuplicateDeviceName")) {
                kindleWebserviceErrorType = KindleWebserviceErrorType.KindleWebserviceErrorTypeDuplicateDeviceName;
            } else {
                kindleWebserviceErrorType = ae.c(documentElement2, "InternalError") ? KindleWebserviceErrorType.KindleWebserviceErrorTypeInternalError : KindleWebserviceErrorType.KindleWebserviceErrorTypeUnrecognized;
            }
            o7.d("KindleWebserviceErrorParser", "KindleWebserviceError type=" + kindleWebserviceErrorType);
            o6Var = new o6(kindleWebserviceErrorType);
        }
        if (p5VarA != null) {
            int i9 = a.f2847a[p5VarA.b().ordinal()];
            if (i9 == 1) {
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeCustomerNotFound;
            } else if (i9 == 2) {
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeDeviceAlreadyRegistered;
            } else if (i9 == 3) {
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeDuplicateDeviceName;
            } else if (i9 == 4) {
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeInternal;
            } else if (i9 != 5) {
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeUnrecognizedFirs;
            } else {
                t7.a("PrimaryAccountDeregisteredWhenRegisterSecondary");
                registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypePrimaryAccountDeregisteredWhenRegisterSecondary;
            }
            strA = p5VarA.a();
        } else {
            if (o6Var != null) {
                int i10 = a.f2848b[o6Var.a().ordinal()];
                if (i10 == 1) {
                    registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeDeviceAlreadyRegistered;
                } else if (i10 != 2) {
                    registerDeviceErrorType = i10 != 3 ? RegisterDeviceErrorType.RegisterDeviceErrorTypeUnrecognizedKindle : RegisterDeviceErrorType.RegisterDeviceErrorTypeInternal;
                } else {
                    registerDeviceErrorType = RegisterDeviceErrorType.RegisterDeviceErrorTypeDuplicateDeviceName;
                }
            }
            strA = null;
        }
        o7.b("RegisterDeviceResponseParser", "RegisterDeviceResponseParser: response received a %s error.", registerDeviceErrorType.getErrorString());
        xd.a((Node) document);
        h4.f();
        return new sa(new ra(registerDeviceErrorType, strA));
    }

    @Override // com.amazon.identity.auth.device.j1
    public final Object a(jd jdVar, byte[] bArr) throws ParseErrorException, IOException {
        long jB = jdVar.b();
        if (jB != 412 && (jB < 200 || jB >= 300)) {
            o7.a("RegisterDeviceResponseParser", "%s: HTTP Error: %d", "com.amazon.identity.kcpsdk.auth.RegisterDeviceResponseParser", Long.valueOf(jB));
            ParseError parseError = ParseError.ParseErrorHttpError;
            o7.a("RegisterDeviceResponseParser", "Seeing parse error  %s:%s!", d(), parseError.name());
            throw new ParseErrorException(parseError);
        }
        if (bArr != null) {
            this.f2844f.a(bArr, bArr.length);
        }
        o7.b("RegisterDeviceResponseParser", "Request complete");
        Document documentA = this.f2844f.a();
        a(documentA);
        if (documentA != null) {
            sa saVarB = b(documentA);
            this.f2846h = saVarB;
            return saVarB;
        }
        ParseError parseError2 = ParseError.ParseErrorMalformedBody;
        o7.a("RegisterDeviceResponseParser", "Seeing parse error  %s:%s!", d(), parseError2.name());
        throw new ParseErrorException(parseError2);
    }

    @Override // com.amazon.identity.auth.device.j1
    public final String a(mb mbVar) {
        InputStream errorStream;
        try {
            errorStream = mbVar.getInputStream();
        } catch (IOException unused) {
            errorStream = mbVar.getErrorStream();
        }
        try {
            byte[] bArrA = fc.a(errorStream);
            if (bArrA == null) {
                return "CannotGetError";
            }
            zd zdVar = new zd();
            zdVar.a(bArrA, bArrA.length);
            Document documentA = zdVar.a();
            if (documentA == null) {
                return "CannotGetError";
            }
            p5 p5VarA = q5.a(documentA);
            if (p5VarA == null) {
                return null;
            }
            return p5VarA.b().getErrorCode();
        } catch (IOException unused2) {
            return "CannotGetError";
        }
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final void a(byte[] bArr, long j2) {
        this.f2844f.a(bArr, j2);
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final sa c() {
        return this.f2846h;
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final void e() {
        Document documentA = this.f2844f.a();
        if (documentA == null) {
            a(ParseError.ParseErrorMalformedBody);
        } else {
            this.f2846h = b(documentA);
        }
    }

    public final sa g() {
        return this.f2846h;
    }
}
