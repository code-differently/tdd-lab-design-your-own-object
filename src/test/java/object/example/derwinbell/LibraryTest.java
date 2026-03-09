package object.example.derwinbell;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {
    @Test
    void constructorWorks(){
        Library book = new Library("Java", "Smith", 300, false, 14);

        assertEquals("Java", book.getTitle());
        assertEquals("Smith", book.getAuthor());
    }


    @Test
    void checkOutWorks(){

        Library book = new Library("Java", "Smith", 300, false, 14);

        book.checkOut();

        assertTrue(book.isCheckedOut());
    }

    @Test
    void invalidPagesThrows(){

        assertThrows(IllegalArgumentException.class, () -> {
            new Library("Java", "Smith", -1, false, 14);
        });
    }

    @Test
    void findPagesAndDueDates(){
        Library book = new Library("Java", "Smith", 300, false, 14);

        assertEquals(14, book.getDueDays());
        assertEquals(300, book.getPages());
    }

}
