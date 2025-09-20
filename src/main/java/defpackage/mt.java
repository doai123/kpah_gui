package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:mt.class */
final class mt implements Runnable {
    private final Vector a = new Vector();
    private aco b;

    public mt(aco acoVar) {
        this.b = acoVar;
    }

    public final void a(abs absVar) {
        this.a.addElement(absVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:3|(5:5|(2:7|(1:6)(0))|9|23|22)(0)|17|9|23|22) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.InterruptedException {
        /*
            r3 = this;
            goto L40
        L3:
            r0 = r3
            aco r0 = r0.b     // Catch: java.io.IOException -> L4b
            boolean r0 = r0.g     // Catch: java.io.IOException -> L4b
            if (r0 == 0) goto L36
            goto L2c
        L10:
            r0 = r3
            java.util.Vector r0 = r0.a     // Catch: java.io.IOException -> L4b
            r1 = 0
            java.lang.Object r0 = r0.elementAt(r1)     // Catch: java.io.IOException -> L4b
            abs r0 = (defpackage.abs) r0     // Catch: java.io.IOException -> L4b
            r4 = r0
            r0 = r3
            java.util.Vector r0 = r0.a     // Catch: java.io.IOException -> L4b
            r1 = 0
            r0.removeElementAt(r1)     // Catch: java.io.IOException -> L4b
            r0 = r3
            aco r0 = r0.b     // Catch: java.io.IOException -> L4b
            r1 = r4
            defpackage.aco.a(r0, r1)     // Catch: java.io.IOException -> L4b
        L2c:
            r0 = r3
            java.util.Vector r0 = r0.a     // Catch: java.io.IOException -> L4b
            int r0 = r0.size()     // Catch: java.io.IOException -> L4b
            if (r0 > 0) goto L10
        L36:
            r0 = 10
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L3f java.io.IOException -> L4b
            goto L40
        L3f:
            r4 = move-exception
        L40:
            r0 = r3
            aco r0 = r0.b     // Catch: java.io.IOException -> L4b
            boolean r0 = r0.c     // Catch: java.io.IOException -> L4b
            if (r0 != 0) goto L3
            return
        L4b:
            r1 = move-exception
            r4 = r1
            r0.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt.run():void");
    }
}
