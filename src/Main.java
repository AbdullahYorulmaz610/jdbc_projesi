public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        // System.out.printf("Hello and welcome!");

        // 1) Verilənlər bazasını init et (table yaradılacaq)
        Database.init();

        // 2) DAO nümunəsi
        UserDao userDao = new UserDaoJdbc();

        // 3) Yeni user əlavə et
        User u = new User("Aysel", "aysel@example.com");
        Long newId = userDao.add(u);
        System.out.println("Inserted user id = " + newId);

        // 4) ID ilə gətir
        User loaded = userDao.getById(newId);
        System.out.println("Loaded: " + loaded);

        // 5) Sil
        boolean deleted = userDao.delete(newId);
        System.out.println("Deleted? " + deleted);

        // ... existing code ...

    }
}