package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:hs.class */
final class hs implements Runnable {
    private aco a;

    hs(aco acoVar) {
        this.a = acoVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v50, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v53, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v74, types: [bi] */
    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int unsignedShort;
        while (this.a.b()) {
            try {
                aco.k++;
                byte bA = this.a.a.readByte();
                if (this.a.g) {
                    bA = aco.a(this.a, bA);
                }
                if (!this.a.g) {
                    unsignedShort = this.a.a.readUnsignedShort();
                } else if (bA == -128) {
                    bA = aco.a(this.a, this.a.a.readByte());
                    byte[] bArr = {this.a.a.readByte(), this.a.a.readByte(), this.a.a.readByte(), this.a.a.readByte()};
                    unsignedShort = (aco.a(this.a, bArr[3]) & 255) | ((aco.a(this.a, bArr[2]) & 255) << 8) | ((aco.a(this.a, bArr[1]) & 255) << 16) | ((aco.a(this.a, bArr[0]) & 255) << 24);
                } else {
                    unsignedShort = ((aco.a(this.a, this.a.a.readByte()) & 255) << 8) | (aco.a(this.a, this.a.a.readByte()) & 255);
                }
                byte[] bArr2 = new byte[unsignedShort];
                int i = 0;
                int i2 = 0;
                while (i != -1 && i2 < unsignedShort) {
                    int i3 = this.a.a.read(bArr2, i2, unsignedShort - i2);
                    i = i3;
                    if (i3 > 0) {
                        i2 += i;
                        this.a.f += i2 + 5;
                    }
                }
                if (this.a.g) {
                    for (int i4 = 0; i4 < bArr2.length; i4++) {
                        bArr2[i4] = aco.a(this.a, bArr2[i4]);
                    }
                }
                Object absVar = new abs(bA, bArr2);
                try {
                    absVar = absVar.a;
                    if (absVar == -40) {
                        int i5 = absVar.b().readByte();
                        this.a.h = new byte[i5];
                        for (int i6 = 0; i6 < i5; i6++) {
                            this.a.h[i6] = absVar.b().readByte();
                        }
                        for (int i7 = 0; i7 < this.a.h.length - 1; i7++) {
                            byte[] bArr3 = this.a.h;
                            int i8 = i7 + 1;
                            bArr3[i8] = (byte) (bArr3[i8] ^ this.a.h[i7]);
                        }
                        this.a.g = true;
                    } else {
                        this.a.b.a(absVar);
                    }
                } catch (Exception e) {
                    absVar.printStackTrace();
                }
            } catch (Exception unused) {
            }
        }
        if (this.a.c) {
            if (this.a.b != null) {
                if (System.currentTimeMillis() - this.a.i > 500) {
                    bi biVar = this.a.b;
                    acv.s.n();
                } else {
                    bi biVar2 = this.a.b;
                    acv.s.m();
                }
            }
            if (aco.a(this.a) != null) {
                aco.c(this.a);
            }
        }
    }
}
