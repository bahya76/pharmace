import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PharmacyTest {
    
    @Test
    void testAddMedicineAndSearch() {
        Pharmacy pharmacy = new Pharmacy();
        pharmacy.addMedicine("Paracetamol", 10);

        assertTrue(pharmacy.searchMedicine("Paracetamol"),
                "Medicine should be found after adding it.");
    }

    @Test
    void testSearchMedicineNotAvailable() {
        Pharmacy pharmacy = new Pharmacy();

        assertFalse(pharmacy.searchMedicine("Aspirin"),
                "Medicine should not be found if it was never added.");
    }

    @Test
    void testRequestFromSupplier() {
        Pharmacy pharmacy = new Pharmacy();
        String result = pharmacy.requestFromSupplier("Insulin", 5);

        assertEquals("Requested 5 units of Insulin from supplier.", result,
                "Supplier request message should match expected output.");
    }
    @Test
void testAllPharmacyFunctions() {
    Pharmacy pharmacy = new Pharmacy();

    // 1️⃣ إضافة دواء والبحث عنه
    pharmacy.addMedicine("Paracetamol", 10);
    assertTrue(pharmacy.searchMedicine("Paracetamol"),
               "Medicine should be found after adding it.");

    // 2️⃣ البحث عن دواء غير موجود
    assertFalse(pharmacy.searchMedicine("Aspirin"),
                "Medicine should not be found if it was never added.");

    // 3️⃣ طلب شراء من المورد
    String result = pharmacy.requestFromSupplier("Insulin", 5);
    assertEquals("Requested 5 units of Insulin from supplier.", result,
                 "Supplier request message should match expected output.");
}

}
