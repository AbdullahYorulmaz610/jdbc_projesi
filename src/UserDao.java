public interface UserDao {
    // add: əlavə edib, yaranan ID-ni geri qaytarsın
    Long add(User user);

    // getById: tapılmasa null qaytarsın (istəsəniz Optional<User> də edə bilərsiniz)
    User getById(long id);

    // delete: silinib-silinmədiyini boolean ilə bildirsin
    boolean delete(long id);
}