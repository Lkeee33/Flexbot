package com.amazon.identity.auth.device;

import java.io.StringWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class xd extends yd {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final DocumentBuilderFactory f2997d = DocumentBuilderFactory.newInstance();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList f3000c;

    public xd(String str, String str2, ud... udVarArr) {
        this(str, str2, (yd[]) udVarArr);
    }

    private xd(String str, String str2, yd... ydVarArr) {
        this.f2998a = str;
        this.f2999b = str2;
        LinkedList linkedList = new LinkedList();
        this.f3000c = linkedList;
        linkedList.addAll(Arrays.asList(ydVarArr));
    }

    public xd(String str, yd... ydVarArr) {
        this(str, (String) null, ydVarArr);
    }

    public static String a(Node node) {
        try {
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty("omit-xml-declaration", node instanceof Document ? "no" : "yes");
            StringWriter stringWriter = new StringWriter();
            transformerNewTransformer.transform(new DOMSource(node), new StreamResult(stringWriter));
            return stringWriter.getBuffer().toString();
        } catch (TransformerConfigurationException e2) {
            o7.a("XMLElement", "convertDocumentToString: Unable to convert XML Document to text since the transformer could not be constructed. Error: " + e2.getMessage());
            return null;
        } catch (TransformerException e3) {
            o7.a("XMLElement", "convertDocumentToString: Unable to convert XML Document to text. Error: " + e3.getMessage());
            return null;
        }
    }

    private Element a(Document document) {
        Element elementCreateElement = document.createElement(this.f2998a);
        String str = this.f2999b;
        if (str != null) {
            elementCreateElement.setTextContent(str);
        }
        Iterator it = this.f3000c.iterator();
        while (it.hasNext()) {
            ((yd) it.next()).a(elementCreateElement);
        }
        return elementCreateElement;
    }

    public final String a() {
        try {
            Document documentNewDocument = f2997d.newDocumentBuilder().newDocument();
            documentNewDocument.appendChild(a(documentNewDocument));
            return a((Node) documentNewDocument);
        } catch (ParserConfigurationException e2) {
            o7.a("XMLElement", "convertToString: Unable to construct an XML Document since the document factory could not be constructed. Error: " + e2.getMessage());
            return null;
        }
    }

    public final void a(yd ydVar) {
        this.f3000c.add(ydVar);
    }

    public final void a(String str, String str2) {
        this.f3000c.add(new xd(str, str2, (yd[]) new ud[0]));
    }

    @Override // com.amazon.identity.auth.device.yd
    public final void a(Element element) {
        element.appendChild(a(element.getOwnerDocument()));
    }
}
