package defpackage;

import game.GameMidlet;
import java.io.IOException;

/* loaded from: KPAH_225.jar:jl.class */
public final class jl implements Runnable {
    private gj j;
    private int g = -1;
    private int h = -1;
    int a = -1;
    int b = -1;
    int c = -1;
    int d = -1;
    private int i = -1;
    int e = -1;
    public boolean f = false;
    private byte[] k = null;

    public final void a(int i, gj gjVar, byte[] bArr) {
        this.i = i;
        this.j = gjVar;
        this.k = bArr;
        ls.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19, types: [jl] */
    /* JADX WARN: Type inference failed for: r0v43 */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        Object r0;
        while (true) {
            try {
                r0 = 500;
                Thread.sleep(500L);
            } catch (InterruptedException e) {
                r0.printStackTrace();
            }
            if (this.g != -1 && this.h != -1) {
                yi.b(this.g, this.h);
                this.g = -1;
                this.h = -1;
            }
            if (this.a != -1 && this.b != -1) {
                yi.c(this.a, this.b, this.c);
                this.a = -1;
                this.b = -1;
            }
            if (this.d != -1) {
                try {
                    yi.g(this.d);
                } catch (IOException e2) {
                }
                this.d = -1;
            }
            if (this.i != -1) {
                int i = this.i;
                this.i = -1;
                ls.a(i, this.k);
                this.j.a();
                this.k = null;
            }
            if (this.e != -1) {
                yi.e(this.e);
                this.e = -1;
            }
            r0 = this.f;
            if (r0 != 0) {
                GameMidlet.a.a();
                r0 = this;
                r0.f = false;
            }
        }
    }
}
