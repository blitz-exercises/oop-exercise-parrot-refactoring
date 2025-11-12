package nl.blitz.parrotrefactoring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParrotTest {

    @Test
    void getSpeedOfEuropeanParrot() {
        EuropeanParrot parrot = new EuropeanParrot(0, 0, false);
        assertEquals(12.0, parrot.getSpeed(), 0.0);
    }
    @Test
    void getSpeedOfAfricanParrot_With_One_Coconut() {
        AfricanParrot parrot = new AfricanParrot( 1, 0, false);
        assertEquals(3.0, parrot.getSpeed(), 0.0);
    }

    @Test
    void getSpeedOfAfricanParrot_With_Two_Coconuts() {
        AfricanParrot parrot = new AfricanParrot( 2, 0, false);
        assertEquals(0.0, parrot.getSpeed(), 0.0);
    }

    @Test
    void getSpeedOfAfricanParrot_With_No_Coconuts() {
        AfricanParrot parrot = new AfricanParrot( 0, 0, false);
        assertEquals(12.0, parrot.getSpeed(), 0.0);
    }

    @Test
    void getSpeedNorwegianBlueParrot_nailed() {
        NorwegianBlueParrot parrot = new NorwegianBlueParrot(0, 1.5, true);
        assertEquals(0.0, parrot.getSpeed(), 0.0);
    }

    @Test
    void getSpeedNorwegianBlueParrot_not_nailed() {
        NorwegianBlueParrot parrot = new NorwegianBlueParrot(0, 1.5, false);
        assertEquals(18.0, parrot.getSpeed(), 0.0);
    }

    @Test
    void getSpeedNorwegianBlueParrot_not_nailed_high_voltage() {
        NorwegianBlueParrot parrot = new NorwegianBlueParrot(0, 4, false);
        assertEquals(24.0, parrot.getSpeed(), 0.0);
    }

    @Test
    void getCryOfEuropeanParrot() {
        EuropeanParrot parrot = new EuropeanParrot(0, 0, false);
        assertEquals("Sqoork!", parrot.getCry());
    }

    @Test
    void getCryOfAfricanParrot() {
        AfricanParrot parrot = new AfricanParrot(1, 0, false);
        assertEquals("Sqaark!", parrot.getCry());
    }
    @Test
    void getCryOfNorwegianBlueHighVoltage() {
        NorwegianBlueParrot parrot = new NorwegianBlueParrot(0, 4, false);
        assertEquals("Bzzzzzz", parrot.getCry());
    }

    @Test
    void getCryOfNorwegianBlueNoVoltage() {
        NorwegianBlueParrot parrot = new NorwegianBlueParrot( 0, 0, false);
        assertEquals("...", parrot.getCry());
    }
}

