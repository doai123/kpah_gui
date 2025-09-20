package defpackage;

import game.GameMidlet;
import java.io.IOException;

/* loaded from: KPAH_225.jar:cz.class */
final class cz implements Runnable {
    private final String a;
    private final String b;

    cz(xw xwVar, String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        try {
            Thread.sleep(500L);
        } catch (InterruptedException unused) {
        }
        acv.b();
        go.a().e();
        go.a().a(this.a, this.b, GameMidlet.b);
        abj.aA = false;
    }
}
