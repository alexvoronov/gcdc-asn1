package net.gcdc.asn1.uper;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import net.gcdc.asn1.uper.UperDecoderExceptionTest.PduWithIntegers;
import net.gcdc.asn1.uper.UperEncoder.DecodeRes;

public class UperEncoderTest {

    @Test public void testBin() {
        String binString = "00010101";  // Length multiple of 8.
        assertEquals(binString, UperEncoder.binaryStringFromBytes(UperEncoder.bytesFromBinaryString(binString)));
    }

    @Test public void testHex() {
        String hexString = "AABB00FF";  // Length multiple of 2.
        assertEquals(hexString, UperEncoder.hexStringFromBytes(UperEncoder.bytesFromHexString((hexString))));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOddLength() {
        String hexString = "AAB";
        UperEncoder.bytesFromHexString(hexString);
        fail("Expected exception.");
    }

    @Test
    public void testRemainingBits() {
        byte[] data = new byte[] {0x05, 0x05, 0x00};
        DecodeRes<PduWithIntegers> res = UperEncoder.decodeNonStrict(data, PduWithIntegers.class);
        assertEquals(6, res.numBitsRemaining);
    }
}
