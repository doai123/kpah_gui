package defpackage;

/* loaded from: KPAH_225.jar:kn.class */
final class kn implements Runnable {
    private gq a;

    kn(gq gqVar) {
        this.a = gqVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        try {
            Thread.sleep(20000L);
        } catch (InterruptedException unused) {
        }
        if (this.a.a.d) {
            try {
                aco.a(this.a.a).close();
            } catch (Exception unused2) {
            }
            aco.j = true;
            this.a.a.d = false;
            this.a.a.c = false;
            bi biVar = this.a.a.b;
            acv.s.m();
        }
    }
}
