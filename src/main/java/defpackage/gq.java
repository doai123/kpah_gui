package defpackage;

import javax.microedition.io.Connector;

/* loaded from: KPAH_225.jar:gq.class */
final class gq implements Runnable {
    private final String b;
    final aco a;

    gq(aco acoVar, String str) {
        this.a = acoVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        aco.j = false;
        new Thread(new kn(this)).start();
        this.a.d = true;
        this.a.c = true;
        try {
            aco.a(this.a, Connector.open(this.b));
            aco.a(this.a, aco.a(this.a).openDataOutputStream());
            this.a.a = aco.a(this.a).openDataInputStream();
            new Thread(aco.b(this.a)).start();
            this.a.e = new Thread(new hs(this.a));
            this.a.e.start();
            this.a.i = System.currentTimeMillis();
            aco.a(this.a, new abs((byte) -40));
            this.a.d = false;
            bi biVar = this.a.b;
            abj.l();
        } catch (Exception unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            if (aco.j || this.a.b == null) {
                return;
            }
            this.a.c();
            bi biVar2 = this.a.b;
            acv.s.m();
        }
    }
}
