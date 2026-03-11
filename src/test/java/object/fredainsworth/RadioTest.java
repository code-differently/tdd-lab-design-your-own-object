package object.fredainsworth;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RadioTest {

@Test
public void constructorShouldCreateRadioWithValidData() {
    Radio radio= new Radio(215302,911.0,"Dispatch!", true,false);
    assertEquals(215302, radio.getSerialNum());
    assertEquals(911.0, radio.getFrequency());
    assertEquals("Dispatch!", radio.getActivationPhrase());
    assertTrue(radio.isPoweredOn());
    assertFalse(radio.isListening());
}
@Test
public void doesActiveListeningWork(){
    Radio radio= new Radio(215302,911.0,"Dispatch!", true,false);
    radio.activelyListen("Dispatch!");
    assertTrue(radio.isListening());
}
@Test
public void doesSettingNewActivationPhraseWork(){
    Radio radio= new Radio(215302,911.0,"Dispatch!", true,false);
    radio.setCustomPhrase("Officer down!");
    assertEquals("Officer down!",radio.getActivationPhrase());

}
@Test
    public void serialNumber0ThrowsException(){
    Radio radio= new Radio(215302,911.0,"Dispatch!", true,false);
    assertThrows(
            IllegalArgumentException.class,
            () -> radio.setSerialNum(0));
}

}
