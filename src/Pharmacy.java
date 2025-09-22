import java.util.HashMap;

public class Pharmacy {
        private HashMap<String, Integer> medicines = new HashMap<>();

    // إضافة دواء جديد
    public void addMedicine(String name, int quantity) {
        medicines.put(name, medicines.getOrDefault(name, 0) + quantity);
    }

    // البحث عن دواء
    public boolean searchMedicine(String name) {
        return medicines.containsKey(name) && medicines.get(name) > 0;
    }

    // طلب شراء من المستودع (محاكاة – ما عنا مستودع حقيقي، فرح نرجع نص)
    public String requestFromSupplier(String name, int quantity) {
        return "Requested " + quantity + " units of " + name + " from supplier.";
    }
}
