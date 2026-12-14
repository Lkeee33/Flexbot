package org.ejbca.cvc;

import java.util.Collection;
import java.util.Iterator;
import org.ejbca.cvc.exception.ConstructionException;

/* JADX INFO: loaded from: classes21.dex */
public class CVCertificateExtensions extends AbstractArray {
    private static final long serialVersionUID = 1;

    public CVCertificateExtensions() {
        super(CVCTagEnum.CERTIFICATE_EXTENSIONS);
    }

    public CVCertificateExtensions(Collection<CVCDiscretionaryDataTemplate> collection) throws ConstructionException {
        this();
        Iterator<CVCDiscretionaryDataTemplate> it = collection.iterator();
        while (it.hasNext()) {
            addSubfield(it.next());
        }
    }
}
